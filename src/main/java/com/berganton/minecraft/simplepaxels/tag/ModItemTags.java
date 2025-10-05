package com.berganton.minecraft.simplepaxels.tag;

import com.berganton.minecraft.simplepaxels.SimplePaxels;

import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class ModItemTags {
    public static final TagKey<Item> PAXELS = of("paxels");

    private static TagKey<Item> of(String pathname) {
        return TagKey.of(RegistryKeys.ITEM, SimplePaxels.id(pathname));
    }
}
