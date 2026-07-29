package com.angale9527.newarmor.client.datagen;

import com.angale9527.newarmor.item.ModArmorMaterials;
import com.angale9527.newarmor.item.ModItems;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;

import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;

import org.jspecify.annotations.NonNull;

public class ModModelProvider extends FabricModelProvider {
	public ModModelProvider(FabricDataOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(@NonNull BlockStateModelGenerator blockStateModelGenerator) {
	}

	@Override
	public void generateItemModels(@NonNull ItemModelGenerator itemModelGenerator) {
		itemModelGenerator.registerArmor(
				ModItems.CELESTIUM_HELMET,
				ModArmorMaterials.CELESTIUM_ASSET_KEY,
				ItemModelGenerator.HELMET_TRIM_ID_PREFIX,
				false);
		itemModelGenerator.registerArmor(
				ModItems.CELESTIUM_CHESTPLATE,
				ModArmorMaterials.CELESTIUM_ASSET_KEY,
				ItemModelGenerator.CHESTPLATE_TRIM_ID_PREFIX,
				false);
		itemModelGenerator.registerArmor(
				ModItems.CELESTIUM_LEGGINGS,
				ModArmorMaterials.CELESTIUM_ASSET_KEY,
				ItemModelGenerator.LEGGINGS_TRIM_ID_PREFIX,
				false);
		itemModelGenerator.registerArmor(
				ModItems.CELESTIUM_BOOTS,
				ModArmorMaterials.CELESTIUM_ASSET_KEY,
				ItemModelGenerator.BOOTS_TRIM_ID_PREFIX,
				false);
	}
}
