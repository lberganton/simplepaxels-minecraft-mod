package com.berganton.minecraft.simplepaxels.tag;

import com.berganton.minecraft.simplepaxels.SimplePaxels;

import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class ModBlockTags {
    public static final TagKey<Block> PAXEL_MINEABLE = of("mineable/paxel");

    private static TagKey<Block> of(String pathname) {
        return TagKey.of(RegistryKeys.BLOCK, SimplePaxels.id(pathname));
    }
}
