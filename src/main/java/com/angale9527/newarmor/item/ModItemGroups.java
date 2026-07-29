package com.angale9527.newarmor.item;

import com.angale9527.newarmor.NewArmor;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;

public final class ModItemGroups {
	public static final RegistryKey<ItemGroup> NEWARMOR_KEY =
			RegistryKey.of(RegistryKeys.ITEM_GROUP, NewArmor.id("newarmor"));

	public static void register() {
		Registry.register(Registries.ITEM_GROUP, NEWARMOR_KEY, FabricItemGroup.builder()
				.displayName(Text.translatable("itemGroup.newarmor.newarmor"))
				.icon(() -> new ItemStack(ModItems.CELESTIUM_INGOT))
				.entries((context, entries) -> {
					entries.add(ModItems.CELESTIUM_INGOT);
					entries.add(ModItems.CELESTIUM_UPGRADE_SMITHING_TEMPLATE);
					entries.add(ModItems.CELESTIUM_HELMET);
					entries.add(ModItems.CELESTIUM_CHESTPLATE);
					entries.add(ModItems.CELESTIUM_LEGGINGS);
					entries.add(ModItems.CELESTIUM_BOOTS);
				})
				.build());
	}

	private ModItemGroups() {
	}
}
