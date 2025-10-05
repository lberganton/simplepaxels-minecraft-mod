package com.berganton.minecraft.simplepaxels.item;

import com.berganton.minecraft.simplepaxels.tag.ModBlockTags;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.MiningToolItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.ActionResult;

public class PaxelItem extends MiningToolItem {
    private final AxeItem axeItem;
    private final PickaxeItem pickaxeItem;
    private final ShovelItem shovelItem;

    private PaxelItem(AxeItem axeItem, PickaxeItem pickaxeItem, ShovelItem shovelItem) {
        super(axeItem.getMaterial(), ModBlockTags.PAXEL_MINEABLE, new Item.Settings().attributeModifiers(axeItem.getComponents().get(DataComponentTypes.ATTRIBUTE_MODIFIERS)));
        this.axeItem = axeItem;
        this.pickaxeItem = pickaxeItem;
        this.shovelItem = shovelItem;
    }

    public static PaxelItem factory(AxeItem axeItem, PickaxeItem pickaxeItem, ShovelItem shovelItem) {
        ToolMaterial axeMaterial = axeItem.getMaterial();
        ToolMaterial pickaxeMaterial = pickaxeItem.getMaterial();
        ToolMaterial shovelMaterial = shovelItem.getMaterial();

        if (!axeMaterial.equals(pickaxeMaterial) || !pickaxeMaterial.equals(shovelMaterial)) {
            throw new RuntimeException("The AxeItem, PickaxeItem and ShovelItem must be of the same ToolMaterial");
        }

        return new PaxelItem(axeItem, pickaxeItem, shovelItem);
    }

    public static PaxelItem factory(Item axeItem, Item pickaxeItem, Item shovelItem) {
        return factory((AxeItem) axeItem, (PickaxeItem) pickaxeItem, (ShovelItem) shovelItem);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        ActionResult axeResult = axeItem.useOnBlock(context);
        return axeResult.isAccepted() ? axeResult : shovelItem.useOnBlock(context);
    }

    public AxeItem getAxeItem() {
        return axeItem;
    }

    public PickaxeItem getPickaxeItem() {
        return pickaxeItem;
    }

    public ShovelItem getShovelItem() {
        return shovelItem;
    }
}
