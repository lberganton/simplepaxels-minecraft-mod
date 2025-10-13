package com.berganton.minecraft.simplepaxels.block;

import com.berganton.minecraft.simplepaxels.SimplePaxels;
import com.berganton.minecraft.simplepaxels.item.ModItems;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class ModBlocks {
    public static final Block ASSEMBLING_TABLE = register("assembling_table", new AssemblingTableBlock(AbstractBlock.Settings.copy(Blocks.SMITHING_TABLE)), true);

    public static Block register(String pathname, Block block, boolean shouldRegisterItem) {
        RegistryKey<Block> registryKey = RegistryKey.of(RegistryKeys.BLOCK, SimplePaxels.id(pathname));
        if (shouldRegisterItem) {
            ModItems.register(pathname, (itemSettings) -> new BlockItem(block, itemSettings), new Item.Settings());
        }
        return Registry.register(Registries.BLOCK, registryKey, block);
    }

    public static void initialize() {
    }
}
