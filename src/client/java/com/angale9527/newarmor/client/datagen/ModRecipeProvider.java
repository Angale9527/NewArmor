package com.angale9527.newarmor.client.datagen;

import java.util.concurrent.CompletableFuture;

import com.angale9527.newarmor.item.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;

import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.data.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.recipe.SmithingTransformRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import org.jspecify.annotations.NonNull;

public class ModRecipeProvider extends FabricRecipeProvider {
	public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected @NonNull RecipeGenerator getRecipeGenerator(RegistryWrapper.@NonNull WrapperLookup registryLookup, @NonNull RecipeExporter exporter) {
		return new RecipeGenerator(registryLookup, exporter) {
			@Override
			public void generate() {
				ShapedRecipeJsonBuilder.create(registries.getOrThrow(RegistryKeys.ITEM), RecipeCategory.MISC, ModItems.CELESTIUM_INGOT)
						.pattern("DLL")
						.pattern("LLL")
						.pattern("LLL")
						.input('D', Items.DIAMOND)
						.input('L', Items.LAPIS_LAZULI)
						.criterion("has_diamond", conditionsFromItem(Items.DIAMOND))
						.offerTo(exporter);

				ShapedRecipeJsonBuilder.create(registries.getOrThrow(RegistryKeys.ITEM), RecipeCategory.MISC, ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE)
						.pattern("LDL")
						.pattern("DND")
						.pattern("LDL")
						.input('L', Items.LAPIS_LAZULI)
						.input('D', Items.DIAMOND)
						.input('N', Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)
						.criterion("has_netherite_upgrade", conditionsFromItem(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE))
						.offerTo(exporter);

				// 复制：产出 2 个（对齐原版升级模板复制）
				ShapedRecipeJsonBuilder.create(
								registries.getOrThrow(RegistryKeys.ITEM),
								RecipeCategory.MISC,
								ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE,
								2)
						.pattern("LDL")
						.pattern("LTL")
						.pattern("LLL")
						.input('L', Items.LAPIS_LAZULI)
						.input('D', Items.DIAMOND)
						.input('T', ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE)
						.criterion("has_celestium_upgrade", conditionsFromItem(ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE))
						.offerTo(exporter, "celestium_upgrade_smithing_template_from_celestium_upgrade_smithing_template");

				SmithingTransformRecipeJsonBuilder.create(
								Ingredient.ofItem(ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE),
								Ingredient.ofItem(Items.NETHERITE_HELMET),
								Ingredient.ofItem(ModItems.CELESTIUM_INGOT),
								RecipeCategory.COMBAT,
								ModItems.CELESTIUM_HELMET)
						.criterion("has_celestium_ingot", conditionsFromItem(ModItems.CELESTIUM_INGOT))
						.offerTo(exporter, "celestium_helmet_smithing");

				SmithingTransformRecipeJsonBuilder.create(
								Ingredient.ofItem(ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE),
								Ingredient.ofItem(Items.NETHERITE_CHESTPLATE),
								Ingredient.ofItem(ModItems.CELESTIUM_INGOT),
								RecipeCategory.COMBAT,
								ModItems.CELESTIUM_CHESTPLATE)
						.criterion("has_celestium_ingot", conditionsFromItem(ModItems.CELESTIUM_INGOT))
						.offerTo(exporter, "celestium_chestplate_smithing");

				SmithingTransformRecipeJsonBuilder.create(
								Ingredient.ofItem(ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE),
								Ingredient.ofItem(Items.NETHERITE_LEGGINGS),
								Ingredient.ofItem(ModItems.CELESTIUM_INGOT),
								RecipeCategory.COMBAT,
								ModItems.CELESTIUM_LEGGINGS)
						.criterion("has_celestium_ingot", conditionsFromItem(ModItems.CELESTIUM_INGOT))
						.offerTo(exporter, "celestium_leggings_smithing");

				SmithingTransformRecipeJsonBuilder.create(
								Ingredient.ofItem(ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE),
								Ingredient.ofItem(Items.NETHERITE_BOOTS),
								Ingredient.ofItem(ModItems.CELESTIUM_INGOT),
								RecipeCategory.COMBAT,
								ModItems.CELESTIUM_BOOTS)
						.criterion("has_celestium_ingot", conditionsFromItem(ModItems.CELESTIUM_INGOT))
						.offerTo(exporter, "celestium_boots_smithing");
			}
		};
	}

	@Override
	public String getName() {
		return "NewArmorRecipes";
	}
}
