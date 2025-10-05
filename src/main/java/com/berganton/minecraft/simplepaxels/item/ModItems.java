package com.berganton.minecraft.simplepaxels.item;

import com.berganton.minecraft.simplepaxels.SimplePaxels;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class ModItems {
    public static Item register(String pathname, Item item) {
        RegistryKey<Item> registryKey = RegistryKey.of(RegistryKeys.ITEM, SimplePaxels.id(pathname));
        return Registry.register(Registries.ITEM, registryKey, item);
    }

    public static void initialize() {
    }
}
