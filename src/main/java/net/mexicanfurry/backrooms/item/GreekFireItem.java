package net.mexicanfurry.backrooms.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mexicanfurry.backrooms.init.BackroomsModFluids;

public class GreekFireItem extends BucketItem {
	public GreekFireItem() {
		super(BackroomsModFluids.GREEK_FIRE.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}