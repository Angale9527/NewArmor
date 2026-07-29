package com.angale9527.newarmor.item;

import java.util.Map;

import com.angale9527.newarmor.NewArmor;

import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;

public final class ModArmorMaterials {
	public static final int BASE_DURABILITY = 50;

	public static final RegistryKey<EquipmentAsset> CELESTIUM_ASSET_KEY =
			RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, NewArmor.id("celestium"));

	public static final TagKey<Item> REPAIRS_CELESTIUM_ARMOR =
			TagKey.of(RegistryKeys.ITEM, NewArmor.id("repairs_celestium_armor"));

	public static final ArmorMaterial CELESTIUM = new ArmorMaterial(
			BASE_DURABILITY,
			Map.of(
					EquipmentType.HELMET, 5,
					EquipmentType.CHESTPLATE, 11,
					EquipmentType.LEGGINGS, 9,
					EquipmentType.BOOTS, 5
			),
			25,
			SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
			5.0F,
			0.15F,
			REPAIRS_CELESTIUM_ARMOR,
			CELESTIUM_ASSET_KEY
	);

	private ModArmorMaterials() {
	}
}
