package com.berganton.minecraft.simplepaxels.item;

import com.berganton.minecraft.simplepaxels.SimplePaxels;
import com.berganton.minecraft.simplepaxels.block.ModBlocks;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;

public class ModItemGroup {
    public static final RegistryKey<ItemGroup> KEY = RegistryKey.of(RegistryKeys.ITEM_GROUP, SimplePaxels.id("item_group"));

    public static void initialize() {
        ItemGroup itemGroup = FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup." + SimplePaxels.MOD_ID))
            .icon(() -> new ItemStack(ModItems.NETHERITE_PAXEL))
            .entries((displayContext, entries) -> {
                entries.add(ModBlocks.ASSEMBLING_TABLE);
                entries.add(ModItems.WOODEN_PAXEL);
                entries.add(ModItems.STONE_PAXEL);
                entries.add(ModItems.IRON_PAXEL);
                entries.add(ModItems.GOLDEN_PAXEL);
                entries.add(ModItems.DIAMOND_PAXEL);
                entries.add(ModItems.NETHERITE_PAXEL);
            }).build();
        Registry.register(Registries.ITEM_GROUP, KEY, itemGroup);
    }
}
