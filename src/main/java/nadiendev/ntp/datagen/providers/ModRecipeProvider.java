package nadiendev.ntp.datagen.providers;

import com.thevortex.allthemodium.registry.ModRegistry;
import com.thevortex.allthemodium.registry.TagRegistry;
import nadiendev.ntp.NoNetheriteTemplate;
import nadiendev.ntp.compat.forbidden.ModifierRecipe;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput writer) {

        // base → recetas normales sin advancements
        // atm/vib/uno → solo cargan si allthemodium está instalado
        RecipeOutput base = noAdvancement(writer);
        RecipeOutput atm  = noAdvancement(writer.withConditions(new ModLoadedCondition("allthemodium")));
        RecipeOutput vib  = noAdvancement(writer.withConditions(new ModLoadedCondition("allthemodium")));
        RecipeOutput uno  = noAdvancement(writer.withConditions(new ModLoadedCondition("allthemodium")));

        // ==========================================
        // NETHERITE 
        // ==========================================

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 1)
            .pattern("aba").pattern("aca").pattern("aaa")
            .define('a', Items.OBSIDIAN).define('b', Items.DIAMOND).define('c', Items.EMERALD)
            .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
            .save(base, rl("netherite_upgrade_smithing_template"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_HELMET, 1)
            .pattern("asa").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_HELMET)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_helmet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_CHESTPLATE, 1)
            .pattern("a a").pattern("asa").pattern("aaa")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_CHESTPLATE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_chestplate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_LEGGINGS, 1)
            .pattern("asa").pattern("a a").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_LEGGINGS)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_leggings"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_BOOTS, 1)
            .pattern("asa").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_BOOTS)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_boots"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_PICKAXE, 1)
            .pattern("asa").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_PICKAXE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_pickaxe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
            .pattern("as").pattern("ab").pattern(" b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_AXE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_axe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
            .pattern(" as").pattern(" ba").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_AXE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_axe_alt"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_SHOVEL, 1)
            .pattern("a").pattern("s").pattern("b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_SHOVEL)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_shovel"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
            .pattern("as").pattern(" b").pattern(" b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_HOE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_hoe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
            .pattern(" as").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_HOE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_hoe_alt"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Items.NETHERITE_SWORD, 1)
            .pattern("a").pattern("s").pattern("b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_SWORD)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rl("netherite_sword"));

        // ==========================================
        // ALLTHEMODIUM — plate+rod herramientas, ingot+netherite armaduras
        // ==========================================

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ATM_PICKAXE.get(), 1)
            .pattern("asa").pattern(" r ").pattern(" r ")
            .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD).define('s', Items.NETHERITE_PICKAXE)
            .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE))
            .save(atm, rl("allthemodium_pickaxe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ATM_AXE.get(), 1)
            .pattern("as").pattern("ar").pattern(" r")
            .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD).define('s', Items.NETHERITE_AXE)
            .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE))
            .save(atm, rl("allthemodium_axe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ATM_SHOVEL.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD).define('s', Items.NETHERITE_SHOVEL)
            .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE))
            .save(atm, rl("allthemodium_shovel"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.ATM_HOE.get(), 1)
            .pattern("as ").pattern(" r ").pattern(" r ")
            .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD).define('s', Items.NETHERITE_HOE)
            .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE))
            .save(atm, rl("allthemodium_hoe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ATM_SWORD.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', TagRegistry.ALLTHEMODIUM_PLATE).define('r', TagRegistry.ALLTHEMODIUM_ROD).define('s', Items.NETHERITE_SWORD)
            .unlockedBy("has_allthemodium_plate", has(TagRegistry.ALLTHEMODIUM_PLATE))
            .save(atm, rl("allthemodium_sword"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_HELMET.get(), 1)
            .pattern("ana").pattern("aaa")
            .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_HELMET)
            .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT))
            .save(atm, rl("allthemodium_helmet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_CHESTPLATE.get(), 1)
            .pattern("a a").pattern("ana").pattern("aaa")
            .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_CHESTPLATE)
            .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT))
            .save(atm, rl("allthemodium_chestplate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_LEGGINGS.get(), 1)
            .pattern("aaa").pattern("ana").pattern("a a")
            .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_LEGGINGS)
            .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT))
            .save(atm, rl("allthemodium_leggings"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ALLTHEMODIUM_BOOTS.get(), 1)
            .pattern("a a").pattern("ana")
            .define('a', TagRegistry.ALLTHEMODIUM_INGOT).define('n', Items.NETHERITE_BOOTS)
            .unlockedBy("has_allthemodium_ingot", has(TagRegistry.ALLTHEMODIUM_INGOT))
            .save(atm, rl("allthemodium_boots"));

        // ==========================================
        // VIBRANIUM — misma condición allthemodium
        // ==========================================

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIB_PICKAXE.get(), 1)
            .pattern("asa").pattern(" r ").pattern(" r ")
            .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD).define('s', ModRegistry.ATM_PICKAXE.get())
            .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE))
            .save(vib, rl("vibranium_pickaxe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIB_AXE.get(), 1)
            .pattern("as").pattern("ar").pattern(" r")
            .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD).define('s', ModRegistry.ATM_AXE.get())
            .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE))
            .save(vib, rl("vibranium_axe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIB_SHOVEL.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD).define('s', ModRegistry.ATM_SHOVEL.get())
            .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE))
            .save(vib, rl("vibranium_shovel"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.VIB_HOE.get(), 1)
            .pattern("as ").pattern(" r ").pattern(" r ")
            .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD).define('s', ModRegistry.ATM_HOE.get())
            .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE))
            .save(vib, rl("vibranium_hoe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIB_SWORD.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', TagRegistry.VIBRANIUM_PLATE).define('r', TagRegistry.VIBRANIUM_ROD).define('s', ModRegistry.ATM_SWORD.get())
            .unlockedBy("has_vibranium_plate", has(TagRegistry.VIBRANIUM_PLATE))
            .save(vib, rl("vibranium_sword"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_HELMET.get(), 1)
            .pattern("ana").pattern("aaa")
            .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', ModRegistry.ALLTHEMODIUM_HELMET.get())
            .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT))
            .save(vib, rl("vibranium_helmet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_CHESTPLATE.get(), 1)
            .pattern("a a").pattern("ana").pattern("aaa")
            .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', ModRegistry.ALLTHEMODIUM_CHESTPLATE.get())
            .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT))
            .save(vib, rl("vibranium_chestplate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_LEGGINGS.get(), 1)
            .pattern("aaa").pattern("ana").pattern("a a")
            .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', ModRegistry.ALLTHEMODIUM_LEGGINGS.get())
            .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT))
            .save(vib, rl("vibranium_leggings"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.VIBRANIUM_BOOTS.get(), 1)
            .pattern("a a").pattern("ana")
            .define('a', TagRegistry.VIBRANIUM_INGOT).define('n', ModRegistry.ALLTHEMODIUM_BOOTS.get())
            .unlockedBy("has_vibranium_ingot", has(TagRegistry.VIBRANIUM_INGOT))
            .save(vib, rl("vibranium_boots"));

        // ==========================================
        // UNOBTAINIUM — misma condición allthemodium
        // ==========================================

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNO_PICKAXE.get(), 1)
            .pattern("asa").pattern(" r ").pattern(" r ")
            .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD).define('s', ModRegistry.VIB_PICKAXE.get())
            .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE))
            .save(uno, rl("unobtainium_pickaxe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNO_AXE.get(), 1)
            .pattern("as").pattern("ar").pattern(" r")
            .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD).define('s', ModRegistry.VIB_AXE.get())
            .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE))
            .save(uno, rl("unobtainium_axe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNO_SHOVEL.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD).define('s', ModRegistry.VIB_SHOVEL.get())
            .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE))
            .save(uno, rl("unobtainium_shovel"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModRegistry.UNO_HOE.get(), 1)
            .pattern("as ").pattern(" r ").pattern(" r ")
            .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD).define('s', ModRegistry.VIB_HOE.get())
            .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE))
            .save(uno, rl("unobtainium_hoe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNO_SWORD.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', TagRegistry.UNOBTAINIUM_PLATE).define('r', TagRegistry.UNOBTAINIUM_ROD).define('s', ModRegistry.VIB_SWORD.get())
            .unlockedBy("has_unobtainium_plate", has(TagRegistry.UNOBTAINIUM_PLATE))
            .save(uno, rl("unobtainium_sword"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_HELMET.get(), 1)
            .pattern("ana").pattern("aaa")
            .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', ModRegistry.VIBRANIUM_HELMET.get())
            .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT))
            .save(uno, rl("unobtainium_helmet"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_CHESTPLATE.get(), 1)
            .pattern("a a").pattern("ana").pattern("aaa")
            .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', ModRegistry.VIBRANIUM_CHESTPLATE.get())
            .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT))
            .save(uno, rl("unobtainium_chestplate"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_LEGGINGS.get(), 1)
            .pattern("aaa").pattern("ana").pattern("a a")
            .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', ModRegistry.VIBRANIUM_LEGGINGS.get())
            .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT))
            .save(uno, rl("unobtainium_leggings"));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.UNOBTAINIUM_BOOTS.get(), 1)
            .pattern("a a").pattern("ana")
            .define('a', TagRegistry.UNOBTAINIUM_INGOT).define('n', ModRegistry.VIBRANIUM_BOOTS.get())
            .unlockedBy("has_unobtainium_ingot", has(TagRegistry.UNOBTAINIUM_INGOT))
            .save(uno, rl("unobtainium_boots"));
        // ==========================================
        // APPLIED ENERGISTICS 2 — herramientas de fluix sin plantilla
        // ==========================================

        RecipeOutput ae2 = compat(writer, "ae2");
        for (String piece : TOOLS) {
            upgrade(ae2, piece, item("ae2", "fluix_" + piece), tag("ae2", "quartz_" + piece),
                    Ingredient.of(item("ae2", "fluix_block")), "ae2/fluix_" + piece);
        }

        // ==========================================
        // ADVANCED NETHERITE — los 4 niveles sin plantilla
        // ==========================================

        RecipeOutput an = compat(writer, "advancednetherite");
        for (String tier : new String[]{"iron", "gold", "emerald", "diamond"}) {
            Ingredient ingot = Ingredient.of(tag("advancednetherite", "upgrade_to_netherite_" + tier));
            for (String piece : PIECES) {
                String name = "netherite_" + tier + "_" + piece;
                upgrade(an, piece, item("advancednetherite", name),
                        tag("advancednetherite", piece + "/upgrade_to_netherite_" + tier),
                        ingot, "advancednetherite/" + name);
            }
        }

        // ==========================================
        // EX DEORUM — martillo, malla y regadera de netherita
        // ==========================================

        RecipeOutput exd = compat(writer, "exdeorum");
        TagKey<Item> netheriteIngots = tag("c", "ingots/netherite");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("exdeorum", "netherite_hammer"))
            .pattern("asa").pattern(" b ").pattern(" b ")
            .define('a', netheriteIngots).define('b', Items.STICK).define('s', item("exdeorum", "diamond_hammer"))
            .unlockedBy("has_netherite_ingot", has(netheriteIngots))
            .save(exd, rl("exdeorum/netherite_hammer"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("exdeorum", "netherite_mesh"))
            .pattern(" a ").pattern("asa").pattern(" a ")
            .define('a', netheriteIngots).define('s', item("exdeorum", "diamond_mesh"))
            .unlockedBy("has_netherite_ingot", has(netheriteIngots))
            .save(exd, rl("exdeorum/netherite_mesh"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("exdeorum", "netherite_watering_can"))
            .pattern("asa").pattern(" a ")
            .define('a', netheriteIngots).define('s', item("exdeorum", "diamond_watering_can"))
            .unlockedBy("has_netherite_ingot", has(netheriteIngots))
            .save(exd, rl("exdeorum/netherite_watering_can"));

        // ==========================================
        // FORBIDDEN AND ARCANUS — martillo de herrero y modificadores
        // ==========================================

        RecipeOutput fa = compat(writer, "forbidden_arcanus");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, item("forbidden_arcanus", "netherite_blacksmith_gavel"))
            .pattern("asa").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .define('s', item("forbidden_arcanus", "diamond_blacksmith_gavel"))
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(fa, rl("forbidden_arcanus/netherite_blacksmith_gavel"));

        Ingredient anyTool = CompoundIngredient.of(Ingredient.of(ItemTags.PICKAXES), Ingredient.of(ItemTags.AXES),
                Ingredient.of(ItemTags.SHOVELS), Ingredient.of(ItemTags.HOES));
        Ingredient toolsAndArmor = Ingredient.of(tag("forbidden_arcanus", "modifier/soulbound_applicable"));

        modifier(fa, "aquatic", Ingredient.of(ItemTags.HEAD_ARMOR), "sea_prism");
        modifier(fa, "magnetized", Ingredient.of(ItemTags.FOOT_ARMOR), "ferrognetic_mixture");
        modifier(fa, "soulbound", toolsAndArmor, "soul_binding_crystal");
        modifier(fa, "demolishing", anyTool, "terrastomp_prism");
        modifier(fa, "fiery", anyTool, "smelter_prism");
        modifier(fa, "eternal", toolsAndArmor, "eternal_stella");
    }

    // =============================================
    // HELPERS
    // =============================================

    private static final String[] TOOLS = {"sword", "pickaxe", "axe", "shovel", "hoe"};
    private static final String[] PIECES = {"sword", "pickaxe", "axe", "shovel", "hoe", "helmet", "chestplate", "leggings", "boots"};

    /** Same shapes as the vanilla netherite recipes of this mod: a = upgrade material, s = item to upgrade, b = stick. */
    private void upgrade(RecipeOutput output, String piece, Item result, TagKey<Item> base, Ingredient material, String id) {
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
        boolean armor = piece.equals("helmet") || piece.equals("chestplate") || piece.equals("leggings") || piece.equals("boots");
        var builder = ShapedRecipeBuilder.shaped(armor || piece.equals("sword") ? RecipeCategory.COMBAT : RecipeCategory.TOOLS, result);
        for (String row : pattern) builder.pattern(row);
        if (String.join("", pattern).indexOf('b') >= 0) builder.define('b', Items.STICK);
        builder.define('a', material).define('s', base)
            .unlockedBy("has_base", has(base))
            .save(output, rl(id));
    }

    private void modifier(RecipeOutput output, String name, Ingredient base, String addition) {
        output.accept(rl("forbidden_arcanus/apply_" + name + "_modifier"),
                new ModifierRecipe(base, Ingredient.of(item("forbidden_arcanus", addition)),
                        ResourceLocation.fromNamespaceAndPath("forbidden_arcanus", name)),
                null);
    }

    /** Recipes without advancement that only load when the mod is installed. */
    private static RecipeOutput compat(RecipeOutput writer, String modid) {
        return noAdvancement(writer.withConditions(new ModLoadedCondition(modid)));
    }

    private static Item item(String namespace, String path) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(namespace, path);
        return BuiltInRegistries.ITEM.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Missing item in datagen: " + id));
    }

    private static TagKey<Item> tag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    private static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(NoNetheriteTemplate.MODID, path);
    }


    private static RecipeOutput noAdvancement(RecipeOutput output) {
        return new RecipeOutput() {
            @Override
            public void accept(ResourceLocation id, net.minecraft.world.item.crafting.Recipe<?> recipe,
                             AdvancementHolder advancement) {
                output.accept(id, recipe, null);
            }

            @Override
            public net.minecraft.advancements.Advancement.Builder advancement() {
                return output.advancement();
            }

            @Override
            public void accept(ResourceLocation id, net.minecraft.world.item.crafting.Recipe<?> recipe,
                             AdvancementHolder advancement, ICondition... conditions) {
                output.accept(id, recipe, null, conditions);
            }

        };
    }
}
