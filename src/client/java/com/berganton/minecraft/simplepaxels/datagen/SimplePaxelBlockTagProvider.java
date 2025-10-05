package com.berganton.minecraft.simplepaxels.datagen;

import java.util.concurrent.CompletableFuture;

import com.berganton.minecraft.simplepaxels.tag.ModBlockTags;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.tag.BlockTags;

public class SimplePaxelBlockTagProvider extends FabricTagProvider<Block> {
    public SimplePaxelBlockTagProvider(FabricDataOutput output, CompletableFuture<WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.BLOCK, registriesFuture);
    }

    @Override
    protected void configure(WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ModBlockTags.PAXEL_MINEABLE)
            .addOptionalTag(BlockTags.AXE_MINEABLE)
            .addOptionalTag(BlockTags.PICKAXE_MINEABLE)
            .addOptionalTag(BlockTags.SHOVEL_MINEABLE)
            .setReplace(true);
    }
}
