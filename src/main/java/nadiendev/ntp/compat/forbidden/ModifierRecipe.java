package nadiendev.ntp.compat.forbidden;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.forbidden_arcanus.common.item.modifier.ItemModifier;
import com.stal111.forbidden_arcanus.common.item.modifier.ModifierHelper;
import com.stal111.forbidden_arcanus.core.registry.FARegistries;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.List;
import java.util.Optional;

/**
 * Applies a Forbidden and Arcanus item modifier in the crafting table (item + addition), without the smithing template.
 * {@code base} is only what recipe viewers show: which items are accepted is decided by the modifier itself.
 */
public record ModifierRecipe(Ingredient base, Ingredient addition, Identifier modifier) implements CraftingRecipe {

    public static final MapCodec<ModifierRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Ingredient.CODEC.fieldOf("base").forGetter(ModifierRecipe::base),
            Ingredient.CODEC.fieldOf("addition").forGetter(ModifierRecipe::addition),
            Identifier.CODEC.fieldOf("modifier").forGetter(ModifierRecipe::modifier)
    ).apply(instance, ModifierRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ModifierRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, ModifierRecipe::base,
            Ingredient.CONTENTS_STREAM_CODEC, ModifierRecipe::addition,
            Identifier.STREAM_CODEC, ModifierRecipe::modifier,
            ModifierRecipe::new);

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack target = findTarget(input);
        if (target.isEmpty() || ModifierHelper.hasModifier(target)) return false;
        Optional<Holder.Reference<ItemModifier>> holder = level.registryAccess()
                .lookup(FARegistries.ITEM_MODIFIER)
                .flatMap(registry -> registry.get(key()));
        return holder.isPresent() && holder.get().value().isValidItem(target);
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        return apply(findTarget(input));
    }

    /** The item that is not the addition, or empty when the grid is not exactly one item plus the addition. */
    private ItemStack findTarget(CraftingInput input) {
        if (input.ingredientCount() != 2) return ItemStack.EMPTY;
        ItemStack target = ItemStack.EMPTY;
        boolean hasAddition = false;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) continue;
            if (!hasAddition && addition.test(stack)) hasAddition = true;
            else target = stack;
        }
        return hasAddition ? target : ItemStack.EMPTY;
    }

    /** Modifiers are datapack entries and {@code assemble} gets no registries, so they are read from the server. */
    private ItemStack apply(ItemStack target) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (target.isEmpty() || server == null) return ItemStack.EMPTY;
        Optional<Holder.Reference<ItemModifier>> holder = server.registryAccess()
                .lookup(FARegistries.ITEM_MODIFIER)
                .flatMap(registry -> registry.get(key()));
        if (holder.isEmpty()) return ItemStack.EMPTY;
        ItemStack result = target.copyWithCount(1);
        ModifierHelper.setModifier(result, holder.get());
        return result;
    }

    private ResourceKey<ItemModifier> key() {
        return ResourceKey.create(FARegistries.ITEM_MODIFIER, modifier);
    }

    @Override
    public List<RecipeDisplay> display() {
        SlotDisplay result = base.items().findFirst()
                .map(item -> apply(new ItemStack(item)))
                .filter(stack -> !stack.isEmpty())
                .<SlotDisplay>map(stack -> new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(stack)))
                .orElseGet(base::display);
        return List.of(new ShapelessCraftingRecipeDisplay(List.of(base.display(), addition.display()), result,
                new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.create(List.of(base, addition));
    }

    @Override
    public CraftingBookCategory category() {
        return CraftingBookCategory.EQUIPMENT;
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public RecipeSerializer<ModifierRecipe> getSerializer() {
        return ForbiddenCompat.MODIFIER_SERIALIZER.get();
    }
}
