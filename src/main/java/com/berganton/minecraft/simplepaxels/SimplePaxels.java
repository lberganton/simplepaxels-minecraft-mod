package com.berganton.minecraft.simplepaxels;

import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.berganton.minecraft.simplepaxels.block.ModBlocks;
import com.berganton.minecraft.simplepaxels.item.ModItemGroup;
import com.berganton.minecraft.simplepaxels.item.ModItems;

public class SimplePaxels implements ModInitializer {
	public static final String MOD_ID = "simplepaxels";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String pathname) {
        return Identifier.of(MOD_ID, pathname);
    }

	@Override
	public void onInitialize() {
        ModItems.initialize();
        ModBlocks.initialize();
        ModItemGroup.initialize();
	}
}
