package com.angale9527.newarmor.item;

import java.util.List;
import java.util.function.Function;

import com.angale9527.newarmor.NewArmor;

import net.minecraft.item.Item;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public final class ModItems {
	public static final Item CELESTIUM_INGOT = register(
			"celestium_ingot",
			Item::new,
			new Item.Settings().fireproof()
	);

	public static final Item CELESTIUM_UPGRADE_SMITHING_TEMPLATE = register(
			"celestium_upgrade_smithing_template",
			settings -> new SmithingTemplateItem(
					Text.translatable("item.newarmor.smithing_template.celestium_upgrade.applies_to")
							.formatted(Formatting.BLUE),
					Text.translatable("item.newarmor.smithing_template.celestium_upgrade.ingredients")
							.formatted(Formatting.BLUE),
					Text.translatable("item.newarmor.smithing_template.celestium_upgrade.base_slot_description"),
					Text.translatable("item.newarmor.smithing_template.celestium_upgrade.additions_slot_description"),
					// 空槽 GUI sprite：container/slot/*；本轮仅盔甲（工具配方就绪后再加回）
					List.of(
							Identifier.ofVanilla("container/slot/helmet"),
							Identifier.ofVanilla("container/slot/chestplate"),
							Identifier.ofVanilla("container/slot/leggings"),
							Identifier.ofVanilla("container/slot/boots")
					),
					List.of(Identifier.ofVanilla("container/slot/ingot")),
					settings
			),
			new Item.Settings()
	);

	public static final Item CELESTIUM_HELMET = register(
			"celestium_helmet",
			Item::new,
			new Item.Settings()
					.armor(ModArmorMaterials.CELESTIUM, EquipmentType.HELMET)
					.maxDamage(EquipmentType.HELMET.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))
					.fireproof()
	);

	public static final Item CELESTIUM_CHESTPLATE = register(
			"celestium_chestplate",
			Item::new,
			new Item.Settings()
					.armor(ModArmorMaterials.CELESTIUM, EquipmentType.CHESTPLATE)
					.maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))
					.fireproof()
	);

	public static final Item CELESTIUM_LEGGINGS = register(
			"celestium_leggings",
			Item::new,
			new Item.Settings()
					.armor(ModArmorMaterials.CELESTIUM, EquipmentType.LEGGINGS)
					.maxDamage(EquipmentType.LEGGINGS.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))
					.fireproof()
	);

	public static final Item CELESTIUM_BOOTS = register(
			"celestium_boots",
			Item::new,
			new Item.Settings()
					.armor(ModArmorMaterials.CELESTIUM, EquipmentType.BOOTS)
					.maxDamage(EquipmentType.BOOTS.getMaxDamage(ModArmorMaterials.BASE_DURABILITY))
					.fireproof()
	);

	private static Item register(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
		RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, NewArmor.id(name));
		Item item = factory.apply(settings.registryKey(key));
		return Registry.register(Registries.ITEM, key, item);
	}

	public static void initialize() {
		ModItemGroups.register();
	}

	private ModItems() {
	}
}
