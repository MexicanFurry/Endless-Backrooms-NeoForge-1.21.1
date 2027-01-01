package net.mexicanfurry.backrooms.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mexicanfurry.backrooms.init.BackroomsModFluids;

public class SomniumMortuorumItem extends BucketItem {
	public SomniumMortuorumItem() {
		super(BackroomsModFluids.SOMNIUM_MORTUORUM.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}