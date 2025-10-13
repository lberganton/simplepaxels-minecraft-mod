package com.berganton.minecraft.simplepaxels.item;

import java.util.function.Function;

import com.berganton.minecraft.simplepaxels.SimplePaxels;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class ModItems {
    public static final Item WOODEN_PAXEL = register("wooden_paxel", PaxelItem.factory(Items.WOODEN_AXE, Items.WOODEN_PICKAXE, Items.WOODEN_SHOVEL));
    public static final Item STONE_PAXEL = register("stone_paxel", PaxelItem.factory(Items.STONE_AXE, Items.STONE_PICKAXE, Items.STONE_SHOVEL));
    public static final Item IRON_PAXEL = register("iron_paxel", PaxelItem.factory(Items.IRON_AXE, Items.IRON_PICKAXE, Items.IRON_SHOVEL));
    public static final Item GOLDEN_PAXEL = register("golden_paxel", PaxelItem.factory(Items.GOLDEN_AXE, Items.GOLDEN_PICKAXE, Items.GOLDEN_SHOVEL));
    public static final Item DIAMOND_PAXEL = register("diamond_paxel", PaxelItem.factory(Items.DIAMOND_AXE, Items.DIAMOND_PICKAXE, Items.DIAMOND_SHOVEL));
    public static final Item NETHERITE_PAXEL = register("netherite_paxel", PaxelItem.factory(Items.NETHERITE_AXE, Items.NETHERITE_PICKAXE, Items.NETHERITE_SHOVEL, new Item.Settings().fireproof()));

    public static Item register(String pathname, Item item) {
        RegistryKey<Item> registryKey = RegistryKey.of(RegistryKeys.ITEM, SimplePaxels.id(pathname));
        return Registry.register(Registries.ITEM, registryKey, item);
    }

    public static Item register(String pathname, Function<Item.Settings, Item> itemFactory, Item.Settings itemSettings) {
        RegistryKey<Item> registryKey = RegistryKey.of(RegistryKeys.ITEM, SimplePaxels.id(pathname));
        Item item = itemFactory.apply(itemSettings);
        return Registry.register(Registries.ITEM, registryKey, item);
    }

    public static void initialize() {
    }
}
