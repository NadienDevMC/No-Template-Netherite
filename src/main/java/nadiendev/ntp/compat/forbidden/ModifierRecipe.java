package nadiendev.ntp.compat.forbidden;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.forbidden_arcanus.common.item.modifier.ItemModifier;
import com.stal111.forbidden_arcanus.common.item.modifier.ModifierHelper;
import com.stal111.forbidden_arcanus.core.registry.FARegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.Optional;

/**
 * Applies a Forbidden and Arcanus item modifier in the crafting table (item + addition), without the smithing template.
 * {@code base} is only what recipe viewers show: which items are accepted is decided by the modifier itself.
 */
public record ModifierRecipe(Ingredient base, Ingredient addition, ResourceLocation modifier) implements CraftingRecipe {

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack target = findTarget(input);
        if (target.isEmpty()) return false;
        Optional<Holder.Reference<ItemModifier>> holder = holder(level.registryAccess());
        return holder.isPresent() && !ModifierHelper.hasModifier(target) && holder.get().value().isValidItem(target);
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        return apply(findTarget(input), registries);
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

    private ItemStack apply(ItemStack target, HolderLookup.Provider registries) {
        Optional<Holder.Reference<ItemModifier>> holder = holder(registries);
        if (target.isEmpty() || holder.isEmpty()) return ItemStack.EMPTY;
        ItemStack result = target.copyWithCount(1);
        ModifierHelper.setModifier(result, holder.get());
        return result;
    }

    private Optional<Holder.Reference<ItemModifier>> holder(HolderLookup.Provider registries) {
        return registries.lookup(FARegistries.ITEM_MODIFIER)
                .flatMap(lookup -> lookup.get(ResourceKey.create(FARegistries.ITEM_MODIFIER, modifier)));
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        ItemStack[] examples = base.getItems();
        return examples.length == 0 ? ItemStack.EMPTY : apply(examples[0], registries);
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, base, addition);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public CraftingBookCategory category() {
        return CraftingBookCategory.EQUIPMENT;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ForbiddenCompat.MODIFIER_SERIALIZER.get();
    }

    public static class Serializer implements RecipeSerializer<ModifierRecipe> {
        private static final MapCodec<ModifierRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Ingredient.CODEC_NONEMPTY.fieldOf("base").forGetter(ModifierRecipe::base),
                Ingredient.CODEC_NONEMPTY.fieldOf("addition").forGetter(ModifierRecipe::addition),
                ResourceLocation.CODEC.fieldOf("modifier").forGetter(ModifierRecipe::modifier)
        ).apply(instance, ModifierRecipe::new));

        private static final StreamCodec<RegistryFriendlyByteBuf, ModifierRecipe> STREAM_CODEC = StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, ModifierRecipe::base,
                Ingredient.CONTENTS_STREAM_CODEC, ModifierRecipe::addition,
                ResourceLocation.STREAM_CODEC, ModifierRecipe::modifier,
                ModifierRecipe::new);

        @Override
        public MapCodec<ModifierRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ModifierRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
