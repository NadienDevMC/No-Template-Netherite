package nadiendev.ntp.compat.forbidden;

import com.google.gson.JsonObject;
import com.stal111.forbidden_arcanus.common.item.modifier.ItemModifier;
import com.stal111.forbidden_arcanus.common.item.modifier.ModifierHelper;
import com.stal111.forbidden_arcanus.core.registry.FARegistries;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

/**
 * Applies a Forbidden and Arcanus item modifier in the crafting table (item + addition), without the smithing template.
 * {@code base} is only what recipe viewers show: which items are accepted is decided by the modifier itself.
 */
public record ModifierRecipe(ResourceLocation id, Ingredient base, Ingredient addition, ResourceLocation modifier)
        implements CraftingRecipe {

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack target = findTarget(container);
        ItemModifier itemModifier = itemModifier();
        return !target.isEmpty() && itemModifier != null && itemModifier.canItemContainModifier(target);
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registries) {
        return apply(findTarget(container));
    }

    /** The item that is not the addition, or empty when the grid is not exactly one item plus the addition. */
    private ItemStack findTarget(CraftingContainer container) {
        ItemStack target = ItemStack.EMPTY;
        boolean hasAddition = false;
        int count = 0;
        for (ItemStack stack : container.getItems()) {
            if (stack.isEmpty()) continue;
            count++;
            if (!hasAddition && addition.test(stack)) hasAddition = true;
            else target = stack;
        }
        return hasAddition && count == 2 ? target : ItemStack.EMPTY;
    }

    private ItemStack apply(ItemStack target) {
        ItemModifier itemModifier = itemModifier();
        if (target.isEmpty() || itemModifier == null) return ItemStack.EMPTY;
        ItemStack result = target.copyWithCount(1);
        ModifierHelper.setModifier(result, itemModifier);
        return result;
    }

    private ItemModifier itemModifier() {
        return FARegistries.ITEM_MODIFIER_REGISTRY.get().getValue(modifier);
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registries) {
        ItemStack[] examples = base.getItems();
        return examples.length == 0 ? ItemStack.EMPTY : apply(examples[0]);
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
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ForbiddenCompat.MODIFIER_SERIALIZER.get();
    }

    public static class Serializer implements RecipeSerializer<ModifierRecipe> {
        @Override
        public ModifierRecipe fromJson(ResourceLocation id, JsonObject json) {
            return new ModifierRecipe(id,
                    Ingredient.fromJson(json.get("base")),
                    Ingredient.fromJson(json.get("addition")),
                    new ResourceLocation(GsonHelper.getAsString(json, "modifier")));
        }

        @Override
        public ModifierRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            return new ModifierRecipe(id, Ingredient.fromNetwork(buffer), Ingredient.fromNetwork(buffer),
                    buffer.readResourceLocation());
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, ModifierRecipe recipe) {
            recipe.base().toNetwork(buffer);
            recipe.addition().toNetwork(buffer);
            buffer.writeResourceLocation(recipe.modifier());
        }
    }
}
