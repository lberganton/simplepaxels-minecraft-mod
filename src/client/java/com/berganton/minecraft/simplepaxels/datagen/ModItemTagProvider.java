package com.berganton.minecraft.simplepaxels.datagen;

import java.util.concurrent.CompletableFuture;

import com.berganton.minecraft.simplepaxels.item.ModItems;
import com.berganton.minecraft.simplepaxels.tag.ModItemTags;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.tag.ItemTags;

public class ModItemTagProvider extends FabricTagProvider<Item> {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<WrapperLookup> registriesFuture) {
        super(output, RegistryKeys.ITEM, registriesFuture);
    }

    @Override
    protected void configure(WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ModItemTags.PAXELS)
            .add(ModItems.WOODEN_PAXEL)
            .add(ModItems.STONE_PAXEL)
            .add(ModItems.IRON_PAXEL)
            .add(ModItems.GOLDEN_PAXEL)
            .add(ModItems.DIAMOND_PAXEL)
            .add(ModItems.NETHERITE_PAXEL)
            .setReplace(true);
        getOrCreateTagBuilder(ItemTags.AXES)
            .addOptionalTag(ModItemTags.PAXELS)
            .setReplace(true);
        getOrCreateTagBuilder(ItemTags.PICKAXES)
            .addOptionalTag(ModItemTags.PAXELS)
            .setReplace(true);
        getOrCreateTagBuilder(ItemTags.SHOVELS)
            .addOptionalTag(ModItemTags.PAXELS)
            .setReplace(true);
    }
}
