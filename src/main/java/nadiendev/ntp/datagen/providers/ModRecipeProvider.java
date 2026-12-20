package nadiendev.ntp.datagen.providers;

import net.allthemods.allthemodium.core.registry.ATMItems;
import net.allthemods.allthemodium.core.registry.ATMTags;
import nadiendev.ntp.NoNetheriteTemplate;
import nadiendev.ntp.compat.forbidden.ModifierRecipe;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    private final HolderGetter<Item> items;

    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
        this.items = registries.lookupOrThrow(Registries.ITEM);
    }

    @Override
    protected void buildRecipes() {

        // base → recetas normales sin advancements
        // atm/vib/uno → solo cargan si allthemodium está instalado
        RecipeOutput base = noAdvancement(output);
        RecipeOutput atm  = noAdvancement(output.withConditions(new ModLoadedCondition("allthemodium")));
        RecipeOutput vib  = noAdvancement(output.withConditions(new ModLoadedCondition("allthemodium")));
        RecipeOutput uno  = noAdvancement(output.withConditions(new ModLoadedCondition("allthemodium")));

        // ==========================================
        // NETHERITE
        // ==========================================

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 1)
            .pattern("aba").pattern("aca").pattern("aaa")
            .define('a', Items.OBSIDIAN).define('b', Items.DIAMOND).define('c', Items.EMERALD)
            .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
            .save(base, rk("netherite_upgrade_smithing_template"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.NETHERITE_HELMET, 1)
            .pattern("asa").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_HELMET)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_helmet"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.NETHERITE_CHESTPLATE, 1)
            .pattern("a a").pattern("asa").pattern("aaa")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_CHESTPLATE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_chestplate"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.NETHERITE_LEGGINGS, 1)
            .pattern("asa").pattern("a a").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_LEGGINGS)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_leggings"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.NETHERITE_BOOTS, 1)
            .pattern("asa").pattern("a a")
            .define('a', Items.NETHERITE_INGOT)
            .define('s', Items.DIAMOND_BOOTS)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_boots"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.NETHERITE_PICKAXE, 1)
            .pattern("asa").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_PICKAXE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_pickaxe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
            .pattern("as").pattern("ab").pattern(" b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_AXE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_axe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.NETHERITE_AXE, 1)
            .pattern(" as").pattern(" ba").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_AXE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_axe_alt"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.NETHERITE_SHOVEL, 1)
            .pattern("a").pattern("s").pattern("b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_SHOVEL)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_shovel"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
            .pattern("as").pattern(" b").pattern(" b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_HOE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_hoe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.NETHERITE_HOE, 1)
            .pattern(" as").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_HOE)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_hoe_alt"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.NETHERITE_SWORD, 1)
            .pattern("a").pattern("s").pattern("b")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK).define('s', Items.DIAMOND_SWORD)
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(base, rk("netherite_sword"));

        // ==========================================
        // ALLTHEMODIUM 
        // ==========================================

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.ALLTHEMODIUM_PICKAXE.get(), 1)
            .pattern("asa").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_ALLTHEMODIUM).define('r', ATMTags.Items.RODS_ALLTHEMODIUM).define('s', Items.NETHERITE_PICKAXE)
            .unlockedBy("has_allthemodium_plate", has(ATMTags.Items.PLATES_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_pickaxe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.ALLTHEMODIUM_AXE.get(), 1)
            .pattern("as").pattern("ar").pattern(" r")
            .define('a', ATMTags.Items.PLATES_ALLTHEMODIUM).define('r', ATMTags.Items.RODS_ALLTHEMODIUM).define('s', Items.NETHERITE_AXE)
            .unlockedBy("has_allthemodium_plate", has(ATMTags.Items.PLATES_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_axe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.ALLTHEMODIUM_SHOVEL.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_ALLTHEMODIUM).define('r', ATMTags.Items.RODS_ALLTHEMODIUM).define('s', Items.NETHERITE_SHOVEL)
            .unlockedBy("has_allthemodium_plate", has(ATMTags.Items.PLATES_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_shovel"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.ALLTHEMODIUM_HOE.get(), 1)
            .pattern("as ").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_ALLTHEMODIUM).define('r', ATMTags.Items.RODS_ALLTHEMODIUM).define('s', Items.NETHERITE_HOE)
            .unlockedBy("has_allthemodium_plate", has(ATMTags.Items.PLATES_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_hoe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.ALLTHEMODIUM_SWORD.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_ALLTHEMODIUM).define('r', ATMTags.Items.RODS_ALLTHEMODIUM).define('s', Items.NETHERITE_SWORD)
            .unlockedBy("has_allthemodium_plate", has(ATMTags.Items.PLATES_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_sword"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.ALLTHEMODIUM_HELMET.get(), 1)
            .pattern("aaa").pattern("ana")
            .define('a', ATMTags.Items.INGOTS_ALLTHEMODIUM).define('n', Items.NETHERITE_HELMET)
            .unlockedBy("has_allthemodium_ingot", has(ATMTags.Items.INGOTS_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_helmet"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.ALLTHEMODIUM_CHESTPLATE.get(), 1)
            .pattern("a a").pattern("ana").pattern("aaa")
            .define('a', ATMTags.Items.INGOTS_ALLTHEMODIUM).define('n', Items.NETHERITE_CHESTPLATE)
            .unlockedBy("has_allthemodium_ingot", has(ATMTags.Items.INGOTS_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_chestplate"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.ALLTHEMODIUM_LEGGINGS.get(), 1)
            .pattern("aaa").pattern("ana").pattern("a a")
            .define('a', ATMTags.Items.INGOTS_ALLTHEMODIUM).define('n', Items.NETHERITE_LEGGINGS)
            .unlockedBy("has_allthemodium_ingot", has(ATMTags.Items.INGOTS_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_leggings"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.ALLTHEMODIUM_BOOTS.get(), 1)
            .pattern("a a").pattern("ana")
            .define('a', ATMTags.Items.INGOTS_ALLTHEMODIUM).define('n', Items.NETHERITE_BOOTS)
            .unlockedBy("has_allthemodium_ingot", has(ATMTags.Items.INGOTS_ALLTHEMODIUM))
            .save(atm, rk("allthemodium_boots"));

        // ==========================================
        // VIBRANIUM
        // ==========================================

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.VIBRANIUM_PICKAXE.get(), 1)
            .pattern("asa").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_VIBRANIUM).define('r', ATMTags.Items.RODS_VIBRANIUM).define('s', ATMItems.ALLTHEMODIUM_PICKAXE.get())
            .unlockedBy("has_vibranium_plate", has(ATMTags.Items.PLATES_VIBRANIUM))
            .save(vib, rk("vibranium_pickaxe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.VIBRANIUM_AXE.get(), 1)
            .pattern("as").pattern("ar").pattern(" r")
            .define('a', ATMTags.Items.PLATES_VIBRANIUM).define('r', ATMTags.Items.RODS_VIBRANIUM).define('s', ATMItems.ALLTHEMODIUM_AXE.get())
            .unlockedBy("has_vibranium_plate", has(ATMTags.Items.PLATES_VIBRANIUM))
            .save(vib, rk("vibranium_axe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.VIBRANIUM_SHOVEL.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_VIBRANIUM).define('r', ATMTags.Items.RODS_VIBRANIUM).define('s', ATMItems.ALLTHEMODIUM_SHOVEL.get())
            .unlockedBy("has_vibranium_plate", has(ATMTags.Items.PLATES_VIBRANIUM))
            .save(vib, rk("vibranium_shovel"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.VIBRANIUM_HOE.get(), 1)
            .pattern("as ").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_VIBRANIUM).define('r', ATMTags.Items.RODS_VIBRANIUM).define('s', ATMItems.ALLTHEMODIUM_HOE.get())
            .unlockedBy("has_vibranium_plate", has(ATMTags.Items.PLATES_VIBRANIUM))
            .save(vib, rk("vibranium_hoe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.VIBRANIUM_SWORD.get(), 1)
            .pattern(" a ").pattern(" s ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_VIBRANIUM).define('r', ATMTags.Items.RODS_VIBRANIUM).define('s', ATMItems.ALLTHEMODIUM_SWORD.get())
            .unlockedBy("has_vibranium_plate", has(ATMTags.Items.PLATES_VIBRANIUM))
            .save(vib, rk("vibranium_sword"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.VIBRANIUM_HELMET.get(), 1)
            .pattern("ana").pattern("aaa")
            .define('a', ATMTags.Items.INGOTS_VIBRANIUM).define('n', ATMItems.ALLTHEMODIUM_HELMET.get())
            .unlockedBy("has_vibranium_ingot", has(ATMTags.Items.INGOTS_VIBRANIUM))
            .save(vib, rk("vibranium_helmet"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.VIBRANIUM_CHESTPLATE.get(), 1)
            .pattern("a a").pattern("ana").pattern("aaa")
            .define('a', ATMTags.Items.INGOTS_VIBRANIUM).define('n', ATMItems.ALLTHEMODIUM_CHESTPLATE.get())
            .unlockedBy("has_vibranium_ingot", has(ATMTags.Items.INGOTS_VIBRANIUM))
            .save(vib, rk("vibranium_chestplate"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.VIBRANIUM_LEGGINGS.get(), 1)
            .pattern("aaa").pattern("ana").pattern("a a")
            .define('a', ATMTags.Items.INGOTS_VIBRANIUM).define('n', ATMItems.ALLTHEMODIUM_LEGGINGS.get())
            .unlockedBy("has_vibranium_ingot", has(ATMTags.Items.INGOTS_VIBRANIUM))
            .save(vib, rk("vibranium_leggings"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.VIBRANIUM_BOOTS.get(), 1)
            .pattern("a a").pattern("ana")
            .define('a', ATMTags.Items.INGOTS_VIBRANIUM).define('n', ATMItems.ALLTHEMODIUM_BOOTS.get())
            .unlockedBy("has_vibranium_ingot", has(ATMTags.Items.INGOTS_VIBRANIUM))
            .save(vib, rk("vibranium_boots"));

        // ==========================================
        // UNOBTAINIUM 
        // ==========================================

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.UNOBTAINIUM_PICKAXE.get(), 1)
            .pattern("ara").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_UNOBTAINIUM).define('r', ATMTags.Items.RODS_UNOBTAINIUM)
            .unlockedBy("has_unobtainium_plate", has(ATMTags.Items.PLATES_UNOBTAINIUM))
            .save(uno, rk("unobtainium_pickaxe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.UNOBTAINIUM_AXE.get(), 1)
            .pattern("aa").pattern("ar").pattern(" r")
            .define('a', ATMTags.Items.PLATES_UNOBTAINIUM).define('r', ATMTags.Items.RODS_UNOBTAINIUM)
            .unlockedBy("has_unobtainium_plate", has(ATMTags.Items.PLATES_UNOBTAINIUM))
            .save(uno, rk("unobtainium_axe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.UNOBTAINIUM_SHOVEL.get(), 1)
            .pattern(" a ").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_UNOBTAINIUM).define('r', ATMTags.Items.RODS_UNOBTAINIUM)
            .unlockedBy("has_unobtainium_plate", has(ATMTags.Items.PLATES_UNOBTAINIUM))
            .save(uno, rk("unobtainium_shovel"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, ATMItems.UNOBTAINIUM_HOE.get(), 1)
            .pattern("aa ").pattern(" r ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_UNOBTAINIUM).define('r', ATMTags.Items.RODS_UNOBTAINIUM)
            .unlockedBy("has_unobtainium_plate", has(ATMTags.Items.PLATES_UNOBTAINIUM))
            .save(uno, rk("unobtainium_hoe"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.UNOBTAINIUM_SWORD.get(), 1)
            .pattern(" a ").pattern(" a ").pattern(" r ")
            .define('a', ATMTags.Items.PLATES_UNOBTAINIUM).define('r', ATMTags.Items.RODS_UNOBTAINIUM)
            .unlockedBy("has_unobtainium_plate", has(ATMTags.Items.PLATES_UNOBTAINIUM))
            .save(uno, rk("unobtainium_sword"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.UNOBTAINIUM_HELMET.get(), 1)
            .pattern("aaa").pattern("ana")
            .define('a', ATMTags.Items.INGOTS_UNOBTAINIUM).define('n', Items.NETHERITE_INGOT)
            .unlockedBy("has_unobtainium_ingot", has(ATMTags.Items.INGOTS_UNOBTAINIUM))
            .save(uno, rk("unobtainium_helmet"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.UNOBTAINIUM_CHESTPLATE.get(), 1)
            .pattern("a a").pattern("ana").pattern("aaa")
            .define('a', ATMTags.Items.INGOTS_UNOBTAINIUM).define('n', Items.NETHERITE_INGOT)
            .unlockedBy("has_unobtainium_ingot", has(ATMTags.Items.INGOTS_UNOBTAINIUM))
            .save(uno, rk("unobtainium_chestplate"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.UNOBTAINIUM_LEGGINGS.get(), 1)
            .pattern("aaa").pattern("ana").pattern("a a")
            .define('a', ATMTags.Items.INGOTS_UNOBTAINIUM).define('n', Items.NETHERITE_INGOT)
            .unlockedBy("has_unobtainium_ingot", has(ATMTags.Items.INGOTS_UNOBTAINIUM))
            .save(uno, rk("unobtainium_leggings"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, ATMItems.UNOBTAINIUM_BOOTS.get(), 1)
            .pattern("a a").pattern("ana")
            .define('a', ATMTags.Items.INGOTS_UNOBTAINIUM).define('n', Items.NETHERITE_INGOT)
            .unlockedBy("has_unobtainium_ingot", has(ATMTags.Items.INGOTS_UNOBTAINIUM))
            .save(uno, rk("unobtainium_boots"));

        // ==========================================
        // NETHERITE — lanza (la piden las lanzas de Advanced Netherite)
        // ==========================================

        upgrade(base, "spear", Items.NETHERITE_SPEAR, Items.DIAMOND_SPEAR, Ingredient.of(Items.NETHERITE_INGOT),
                "netherite_spear");

        // ==========================================
        // APPLIED ENERGISTICS 2 — herramientas de fluix sin plantilla
        // ==========================================

        RecipeOutput ae2 = compat("ae2");
        for (String piece : TOOLS) {
            upgrade(ae2, piece, item("ae2", "fluix_" + piece), tag("ae2", "quartz_" + piece),
                    Ingredient.of(item("ae2", "fluix_block")), "ae2/fluix_" + piece);
        }

        // ==========================================
        // ADVANCED NETHERITE — los 4 niveles sin plantilla
        // ==========================================

        RecipeOutput an = compat("advancednetherite");
        for (String tier : new String[]{"iron", "gold", "emerald", "diamond"}) {
            Ingredient ingot = Ingredient.of(items.getOrThrow(tag("advancednetherite", "upgrade_to_netherite_" + tier)));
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

        RecipeOutput exd = compat("exdeorum");
        TagKey<Item> netheriteIngots = tag("c", "ingots/netherite");

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, item("exdeorum", "netherite_hammer"))
            .pattern("asa").pattern(" b ").pattern(" b ")
            .define('a', netheriteIngots).define('b', Items.STICK).define('s', item("exdeorum", "diamond_hammer"))
            .unlockedBy("has_netherite_ingot", has(netheriteIngots))
            .save(exd, rk("exdeorum/netherite_hammer"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, item("exdeorum", "netherite_mesh"))
            .pattern(" a ").pattern("asa").pattern(" a ")
            .define('a', netheriteIngots).define('s', item("exdeorum", "diamond_mesh"))
            .unlockedBy("has_netherite_ingot", has(netheriteIngots))
            .save(exd, rk("exdeorum/netherite_mesh"));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, item("exdeorum", "netherite_watering_can"))
            .pattern("asa").pattern(" a ")
            .define('a', netheriteIngots).define('s', item("exdeorum", "diamond_watering_can"))
            .unlockedBy("has_netherite_ingot", has(netheriteIngots))
            .save(exd, rk("exdeorum/netherite_watering_can"));

        // ==========================================
        // FORBIDDEN AND ARCANUS — martillo de herrero y modificadores
        // ==========================================

        RecipeOutput fa = compat("forbidden_arcanus");

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, item("forbidden_arcanus", "netherite_blacksmith_gavel"))
            .pattern("asa").pattern(" b ").pattern(" b ")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.STICK)
            .define('s', item("forbidden_arcanus", "diamond_blacksmith_gavel"))
            .unlockedBy("has_netherite_ingot", has(Items.NETHERITE_INGOT))
            .save(fa, rk("forbidden_arcanus/netherite_blacksmith_gavel"));

        Ingredient headArmor = Ingredient.of(items.getOrThrow(ItemTags.HEAD_ARMOR));
        Ingredient footArmor = Ingredient.of(items.getOrThrow(ItemTags.FOOT_ARMOR));
        Ingredient tools = Ingredient.of(items.getOrThrow(ItemTags.PICKAXES));
        Ingredient toolsAndArmor = Ingredient.of(items.getOrThrow(tag("forbidden_arcanus", "modifier/soulbound_applicable")));

        modifier(fa, "aquatic", headArmor, "sea_prism");
        modifier(fa, "magnetized", footArmor, "ferrognetic_mixture");
        modifier(fa, "soulbound", toolsAndArmor, "soul_binding_crystal");
        modifier(fa, "demolishing", tools, "terrastomp_prism");
        modifier(fa, "fiery", tools, "smelter_prism");
        modifier(fa, "eternal", toolsAndArmor, "eternal_stella");
    }

    // =============================================
    // HELPERS
    // =============================================

    private static final String[] TOOLS = {"sword", "pickaxe", "axe", "shovel", "hoe"};
    private static final String[] PIECES = {"sword", "pickaxe", "axe", "shovel", "hoe", "spear", "helmet", "chestplate",
            "leggings", "boots"};

    private void upgrade(RecipeOutput out, String piece, Item result, TagKey<Item> base, Ingredient material, String id) {
        ShapedRecipeBuilder builder = shape(piece, result, material);
        builder.define('s', base).unlockedBy("has_base", has(base)).save(out, rk(id));
    }

    private void upgrade(RecipeOutput out, String piece, Item result, Item base, Ingredient material, String id) {
        ShapedRecipeBuilder builder = shape(piece, result, material);
        builder.define('s', base).unlockedBy("has_base", has(base)).save(out, rk(id));
    }

    /** Same shapes as the vanilla netherite recipes of this mod: a = upgrade material, s = item to upgrade, b = stick. */
    private ShapedRecipeBuilder shape(String piece, Item result, Ingredient material) {
        String[] pattern = switch (piece) {
            case "sword", "shovel" -> new String[]{"a", "s", "b"};
            case "spear" -> new String[]{"  a", " s ", "b  "};
            case "pickaxe" -> new String[]{"asa", " b ", " b "};
            case "axe" -> new String[]{"as", "ab", " b"};
            case "hoe" -> new String[]{"as", " b", " b"};
            case "helmet", "boots" -> new String[]{"asa", "a a"};
            case "chestplate" -> new String[]{"a a", "asa", "aaa"};
            case "leggings" -> new String[]{"asa", "a a", "a a"};
            default -> throw new IllegalArgumentException(piece);
        };
        boolean combat = piece.equals("sword") || piece.equals("spear") || piece.equals("helmet")
                || piece.equals("chestplate") || piece.equals("leggings") || piece.equals("boots");
        ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(items,
                combat ? RecipeCategory.COMBAT : RecipeCategory.TOOLS, result);
        for (String row : pattern) builder.pattern(row);
        if (String.join("", pattern).indexOf('b') >= 0) builder.define('b', Items.STICK);
        return builder.define('a', material);
    }

    private void modifier(RecipeOutput out, String name, Ingredient base, String addition) {
        out.accept(rk("forbidden_arcanus/apply_" + name + "_modifier"),
                new ModifierRecipe(base, Ingredient.of(item("forbidden_arcanus", addition)),
                        Identifier.fromNamespaceAndPath("forbidden_arcanus", name)),
                null);
    }

    /** Recipes without advancement that only load when the mod is installed. */
    private RecipeOutput compat(String modid) {
        return noAdvancement(output.withConditions(new ModLoadedCondition(modid)));
    }

    private static Item item(String namespace, String path) {
        Identifier id = Identifier.fromNamespaceAndPath(namespace, path);
        return BuiltInRegistries.ITEM.getOptional(id)
                .orElseThrow(() -> new IllegalStateException("Missing item in datagen: " + id));
    }

    private static TagKey<Item> tag(String namespace, String path) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(namespace, path));
    }

    /** Crea un ResourceKey<Recipe<?>> con el MODID del mod como namespace. */
    private static ResourceKey<Recipe<?>> rk(String path) {
        return ResourceKey.create(Registries.RECIPE,
            Identifier.fromNamespaceAndPath(NoNetheriteTemplate.MODID, path));
    }

    /**
     * Wrapper que descarta advancements para no generar archivos en
     * advancement/recipes/. Adaptado a la firma de 26.1 que usa
     * ResourceKey<Recipe<?>> en lugar de ResourceLocation.
     */
    private static RecipeOutput noAdvancement(RecipeOutput output) {
        return new RecipeOutput() {
            @Override
            public void accept(ResourceKey<Recipe<?>> id, Recipe<?> recipe,
                               AdvancementHolder advancement) {
                output.accept(id, recipe, null);
            }

            @Override
            public Advancement.Builder advancement() {
                return output.advancement();
            }

            @Override
            public void accept(ResourceKey<Recipe<?>> id, Recipe<?> recipe,
                               AdvancementHolder advancement, ICondition... conditions) {
                output.accept(id, recipe, null, conditions);
            }

            @Override
            public void includeRootAdvancement() {}
        };
    }

    // =============================================
    // RUNNER (entry point del datagen)
    // =============================================

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "No Netherite Template Recipes";
        }
    }
}
