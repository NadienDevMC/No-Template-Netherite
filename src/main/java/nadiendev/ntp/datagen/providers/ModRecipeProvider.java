package nadiendev.ntp.datagen.providers;

import com.google.gson.JsonObject;
import com.thevortex.allthemodium.registry.ModRegistry;
import com.thevortex.allthemodium.registry.TagRegistry;
import nadiendev.ntp.NoNetheriteTemplate;
import nadiendev.ntp.compat.forbidden.ForbiddenCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.crafting.CompoundIngredient;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.common.crafting.ConditionalRecipe;
import net.minecraftforge.common.crafting.conditions.ModLoadedCondition;

import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {

          // Wrapper para evitar generar advancements automáticos
        Consumer<FinishedRecipe> recipeConsumer = new Consumer<FinishedRecipe>() {
            @Override
            public void accept(FinishedRecipe recipe) {
                // Crear una versión sin advancement
                FinishedRecipe wrappedRecipe = new FinishedRecipe() {
                    @Override
                    public void serializeRecipeData(JsonObject json) {
                        recipe.serializeRecipeData(json);
                    }

                    @Override
                    public ResourceLocation getId() {
                        return recipe.getId();
                    }

                    @Override
                    public RecipeSerializer<?> getType() {
                        return recipe.getType();
                    }

                    @Override
                    public JsonObject serializeAdvancement() {
                        return null; // NO generar advancement
                    }

                    @Override
                    public ResourceLocation getAdvancementId() {
                        return null; // NO generar advancement
                    }
                };
                consumer.accept(wrappedRecipe);
            }
        };

        // ==========================================
        // NETHERITE — sin condición
        // ==========================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 1)
            .pattern("aba").pattern("aca").pattern("aaa")
            .define('a', Items.OBSIDIAN).define('b', Items.DIAMOND).define('c', Items.ENDER_EYE)
            .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
            .save(recipeConsumer, rl("netherite_upgrade_smithing_template"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_HELMET, 1)
            .pattern("aaa").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_helmet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_CHESTPLATE, 1)
            .pattern("a a").pattern("aaa").pattern("aaa")
            .define('a', Items.NETHERITE_INGOT)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_chestplate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_LEGGINGS, 1)
            .pattern("aaa").pattern("a a").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_leggings"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_BOOTS, 1)
            .pattern("a a").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_boots"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_PICKAXE, 1)
            .pattern("aaa").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_pickaxe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
            .pattern("aa").pattern("ab").pattern(" b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_axe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
            .pattern(" aa").pattern(" ba").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_axe_alt"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_SHOVEL, 1)
            .pattern("a").pattern("b").pattern("b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_shovel"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
            .pattern("aa").pattern(" b").pattern(" b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_hoe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
            .pattern(" aa").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_hoe_alt"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_SWORD, 1)
            .pattern("a").pattern("a").pattern("b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(recipeConsumer, rl("netherite_sword"));

        // ==========================================
        // ALLTHEMODIUM — condición forge:mod_loaded
        // ==========================================

        saveAtm(consumer, "allthemodium_pickaxe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ALLTHEMODIUM_PICKAXE.get(), 1)
                .pattern("ara").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD)
                .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE)));

        saveAtm(consumer, "allthemodium_axe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ALLTHEMODIUM_AXE.get(), 1)
                .pattern("aa").pattern("ar").pattern(" r")
                .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD)
                .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE)));

        saveAtm(consumer, "allthemodium_shovel",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ALLTHEMODIUM_SHOVEL.get(), 1)
                .pattern(" a ").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD)
                .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE)));

        saveAtm(consumer, "allthemodium_hoe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ALLTHEMODIUM_HOE.get(), 1)
                .pattern("aa ").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD)
                .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE)));

        saveAtm(consumer, "allthemodium_sword",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_SWORD.get(), 1)
                .pattern(" a ").pattern(" a ").pattern(" r ")
                .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD)
                .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE)));

        saveAtm(consumer, "allthemodium_helmet",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_HELMET.get(), 1)
                .pattern("aaa").pattern("ana")
                .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT)));

        saveAtm(consumer, "allthemodium_chestplate",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_CHESTPLATE.get(), 1)
                .pattern("a a").pattern("ana").pattern("aaa")
                .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT)));

        saveAtm(consumer, "allthemodium_leggings",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_LEGGINGS.get(), 1)
                .pattern("aaa").pattern("ana").pattern("a a")
                .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT)));

        saveAtm(consumer, "allthemodium_boots",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_BOOTS.get(), 1)
                .pattern("a a").pattern("ana")
                .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT)));

        // ==========================================
        // VIBRANIUM — condición forge:mod_loaded
        // ==========================================

        saveAtm(consumer, "vibranium_pickaxe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIBRANIUM_PICKAXE.get(), 1)
                .pattern("ara").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD)
                .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE)));

        saveAtm(consumer, "vibranium_axe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIBRANIUM_AXE.get(), 1)
                .pattern("aa").pattern("ar").pattern(" r")
                .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD)
                .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE)));

        saveAtm(consumer, "vibranium_shovel",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIBRANIUM_SHOVEL.get(), 1)
                .pattern(" a ").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD)
                .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE)));

        saveAtm(consumer, "vibranium_hoe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIBRANIUM_HOE.get(), 1)
                .pattern("aa ").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD)
                .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE)));

        saveAtm(consumer, "vibranium_sword",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_SWORD.get(), 1)
                .pattern(" a ").pattern(" a ").pattern(" r ")
                .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD)
                .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE)));

        saveAtm(consumer, "vibranium_helmet",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_HELMET.get(), 1)
                .pattern("aaa").pattern("ana")
                .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT)));

        saveAtm(consumer, "vibranium_chestplate",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_CHESTPLATE.get(), 1)
                .pattern("a a").pattern("ana").pattern("aaa")
                .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT)));

        saveAtm(consumer, "vibranium_leggings",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_LEGGINGS.get(), 1)
                .pattern("aaa").pattern("ana").pattern("a a")
                .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT)));

        saveAtm(consumer, "vibranium_boots",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_BOOTS.get(), 1)
                .pattern("a a").pattern("ana")
                .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT)));

        // ==========================================
        // UNOBTAINIUM — condición forge:mod_loaded
        // ==========================================

        saveAtm(consumer, "unobtainium_pickaxe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNOBTAINIUM_PICKAXE.get(), 1)
                .pattern("ara").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD)
                .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE)));

        saveAtm(consumer, "unobtainium_axe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNOBTAINIUM_AXE.get(), 1)
                .pattern("aa").pattern("ar").pattern(" r")
                .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD)
                .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE)));

        saveAtm(consumer, "unobtainium_shovel",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNOBTAINIUM_SHOVEL.get(), 1)
                .pattern(" a ").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD)
                .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE)));

        saveAtm(consumer, "unobtainium_hoe",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNOBTAINIUM_HOE.get(), 1)
                .pattern("aa ").pattern(" r ").pattern(" r ")
                .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD)
                .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE)));

        saveAtm(consumer, "unobtainium_sword",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_SWORD.get(), 1)
                .pattern(" a ").pattern(" a ").pattern(" r ")
                .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD)
                .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE)));

        saveAtm(consumer, "unobtainium_helmet",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_HELMET.get(), 1)
                .pattern("aaa").pattern("ana")
                .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT)));

        saveAtm(consumer, "unobtainium_chestplate",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_CHESTPLATE.get(), 1)
                .pattern("a a").pattern("ana").pattern("aaa")
                .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT)));

        saveAtm(consumer, "unobtainium_leggings",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_LEGGINGS.get(), 1)
                .pattern("aaa").pattern("ana").pattern("a a")
                .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT)));

        saveAtm(consumer, "unobtainium_boots",
            ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_BOOTS.get(), 1)
                .pattern("a a").pattern("ana")
                .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', Items.NETHERITE_INGOT)
                .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT)));

        // ==========================================
        // APPLIED ENERGISTICS 2 — herramientas de fluix sin plantilla
        // ==========================================

        for (String piece : TOOLS) {
            upgrade(recipeConsumer, "ae2", piece, "fluix_" + piece, tag("ae2", "quartz_" + piece),
                    () -> Ingredient.of(item("ae2", "fluix_block")));
        }

        // ==========================================
        // ADVANCED NETHERITE — los 4 niveles sin plantilla
        // ==========================================

        Map<String, String> folders = Map.of("sword", "swords", "pickaxe", "pickaxes", "axe", "axes", "shovel", "shovels",
                "hoe", "hoes", "helmet", "helmets", "chestplate", "chestplates", "leggings", "leggings", "boots", "boots");
        for (String tier : new String[]{"iron", "gold", "emerald", "diamond"}) {
            for (String piece : PIECES) {
                upgrade(recipeConsumer, "advancednetherite", piece, "netherite_" + tier + "_" + piece,
                        tag("advancednetherite", folders.get(piece) + "/upgrade_to_netherite_" + tier),
                        () -> Ingredient.of(tag("advancednetherite", "upgrade_to_netherite_" + tier)));
            }
        }

        // ==========================================
        // EX DEORUM — martillo, malla y regadera de netherita
        // ==========================================

        TagKey<Item> netheriteIngots = tag("forge", "ingots/netherite");

        saveCompat(recipeConsumer, "exdeorum", "exdeorum/netherite_hammer",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("exdeorum", "netherite_hammer"))
                .pattern("asa").pattern(" b ").pattern(" b ")
                .define('a', netheriteIngots).define('b', Items.STICK).define('s', item("exdeorum", "diamond_hammer"))
                .unlockedBy("has_netherite_ingot", has(netheriteIngots)));

        saveCompat(recipeConsumer, "exdeorum", "exdeorum/netherite_mesh",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("exdeorum", "netherite_mesh"))
                .pattern(" a ").pattern("asa").pattern(" a ")
                .define('a', netheriteIngots).define('s', item("exdeorum", "diamond_mesh"))
                .unlockedBy("has_netherite_ingot", has(netheriteIngots)));

        saveCompat(recipeConsumer, "exdeorum", "exdeorum/netherite_watering_can",
            ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("exdeorum", "netherite_watering_can"))
                .pattern("asa").pattern(" a ")
                .define('a', netheriteIngots).define('s', item("exdeorum", "diamond_watering_can"))
                .unlockedBy("has_netherite_ingot", has(netheriteIngots)));

        // ==========================================
        // FORBIDDEN AND ARCANUS — modificadores sin plantilla
        // ==========================================

        Ingredient anyTool = CompoundIngredient.of(Ingredient.of(ItemTags.PICKAXES), Ingredient.of(ItemTags.AXES),
                Ingredient.of(ItemTags.SHOVELS), Ingredient.of(ItemTags.HOES));
        Ingredient toolsAndArmor = CompoundIngredient.of(anyTool, Ingredient.of(ItemTags.SWORDS), Ingredient.of(Tags.Items.ARMORS));

        modifier(recipeConsumer, "aquatic", Ingredient.of(Tags.Items.ARMORS_HELMETS), "sea_prism");
        modifier(recipeConsumer, "magnetized", Ingredient.of(Tags.Items.ARMORS_BOOTS), "ferrognetic_mixture");
        modifier(recipeConsumer, "demolishing", anyTool, "terrastomp_prism");
        modifier(recipeConsumer, "fiery", anyTool, "smelter_prism");
        modifier(recipeConsumer, "eternal", toolsAndArmor, "eternal_stella");
    }

    // =============================================
    // HELPERS
    // =============================================

    private static final String[] TOOLS = {"sword", "pickaxe", "axe", "shovel", "hoe"};
    private static final String[] PIECES = {"sword", "pickaxe", "axe", "shovel", "hoe", "helmet", "chestplate", "leggings", "boots"};

    /** a = upgrade material, s = item to upgrade, b = stick. */
    private void upgrade(Consumer<FinishedRecipe> writer, String modid, String piece, String result, TagKey<Item> base,
                         Supplier<Ingredient> material) {
        String[] pattern = switch (piece) {
            case "sword", "shovel" -> new String[]{"a", "s", "b"};
            case "pickaxe" -> new String[]{"asa", " b ", " b "};
            case "axe" -> new String[]{"as", "ab", " b"};
            case "hoe" -> new String[]{"as", " b", " b"};
            case "helmet", "boots" -> new String[]{"asa", "a a"};
            case "chestplate" -> new String[]{"a a", "asa", "aaa"};
            case "leggings" -> new String[]{"asa", "a a", "a a"};
            default -> throw new IllegalArgumentException(piece);
        };
        boolean combat = piece.equals("sword") || piece.equals("helmet") || piece.equals("chestplate")
                || piece.equals("leggings") || piece.equals("boots");
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(combat ? RecipeCategory.COMBAT : RecipeCategory.TOOLS,
                item(modid, result));
        for (String row : pattern) builder.pattern(row);
        if (String.join("", pattern).indexOf('b') >= 0) builder.define('b', Items.STICK);
        builder.define('a', material.get()).define('s', base).unlockedBy("has_base", has(base));
        saveCompat(writer, modid, modid + "/" + result, builder);
    }

    private void modifier(Consumer<FinishedRecipe> writer, String name, Ingredient base, String addition) {
        ResourceLocation id = rl("forbidden_arcanus/apply_" + name + "_modifier");
        Ingredient additionIngredient = Ingredient.of(item("forbidden_arcanus", addition));

        ConditionalRecipe.builder()
            .addCondition(new ModLoadedCondition("forbidden_arcanus"))
            .addRecipe(w -> w.accept(new FinishedRecipe() {
                @Override
                public void serializeRecipeData(JsonObject json) {
                    json.add("base", base.toJson());
                    json.add("addition", additionIngredient.toJson());
                    json.addProperty("modifier", "forbidden_arcanus:" + name);
                }

                @Override
                public ResourceLocation getId() {
                    return id;
                }

                @Override
                public RecipeSerializer<?> getType() {
                    return ForbiddenCompat.MODIFIER_SERIALIZER.get();
                }

                @Override
                public JsonObject serializeAdvancement() {
                    return null;
                }

                @Override
                public ResourceLocation getAdvancementId() {
                    return null;
                }
            }))
            .build(writer, id);
    }

    private void saveCompat(Consumer<FinishedRecipe> writer, String modid, String name, RecipeBuilder builder) {
        ConditionalRecipe.builder()
            .addCondition(new ModLoadedCondition(modid))
            .addRecipe(w -> builder.save(w, rl(name)))
            .build(writer, rl(name));
    }

    private static Item item(String namespace, String path) {
        ResourceLocation id = new ResourceLocation(namespace, path);
        if (!ForgeRegistries.ITEMS.containsKey(id)) throw new IllegalStateException("Missing item in datagen: " + id);
        return ForgeRegistries.ITEMS.getValue(id);
    }

    private static TagKey<Item> tag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, new ResourceLocation(namespace, path));
    }

    private static ResourceLocation rl(String path) {
        return new ResourceLocation(NoNetheriteTemplate.MODID, path);
    }

    
    private void saveAtm(Consumer<FinishedRecipe> writer, String name, RecipeBuilder builder) {
        ConditionalRecipe.builder()
            .addCondition(new ModLoadedCondition("allthemodium"))
            .addRecipe(w -> builder.save(w, rl(name)))
            .build(writer, rl(name));
    }
}
