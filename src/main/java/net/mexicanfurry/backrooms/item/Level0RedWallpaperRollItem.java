package net.mexicanfurry.backrooms.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class Level0RedWallpaperRollItem extends Item {
	public Level0RedWallpaperRollItem() {
		super(new Item.Properties());
	}

	public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return slotChanged && !oldStack.equals(newStack);
	}
}