package com.berganton.minecraft.simplepaxels.datagen;

import com.berganton.minecraft.simplepaxels.block.ModBlocks;
import com.berganton.minecraft.simplepaxels.item.ModItems;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.ModelIds;
import net.minecraft.data.client.Models;
import net.minecraft.data.client.TextureKey;
import net.minecraft.data.client.TextureMap;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        TextureMap textureMap = new TextureMap()
			.put(TextureKey.PARTICLE, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_front"))
			.put(TextureKey.DOWN, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_bottom"))
			.put(TextureKey.UP, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_top"))
			.put(TextureKey.NORTH, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_front"))
			.put(TextureKey.SOUTH, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_front"))
			.put(TextureKey.EAST, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_side"))
			.put(TextureKey.WEST, TextureMap.getSubId(ModBlocks.ASSEMBLING_TABLE, "_side"));
        blockStateModelGenerator.registerSingleton(ModBlocks.ASSEMBLING_TABLE, textureMap, Models.CUBE);
        blockStateModelGenerator.registerParentedItemModel(ModBlocks.ASSEMBLING_TABLE, ModelIds.getBlockModelId(ModBlocks.ASSEMBLING_TABLE));
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.WOODEN_PAXEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.STONE_PAXEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.IRON_PAXEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.GOLDEN_PAXEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DIAMOND_PAXEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.NETHERITE_PAXEL, Models.HANDHELD);
    }
}
