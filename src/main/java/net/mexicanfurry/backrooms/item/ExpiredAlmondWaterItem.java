package net.mexicanfurry.backrooms.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;

import net.mexicanfurry.backrooms.procedures.ExpiredAlmondWaterPlayerFinishesUsingItemProcedure;
import net.mexicanfurry.backrooms.init.BackroomsModItems;

public class ExpiredAlmondWaterItem extends Item {
	public ExpiredAlmondWaterItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(2).saturationModifier(0.1f).alwaysEdible().build()));
	}

	@Override
	public UseAnim getUseAnimation(ItemStack itemstack) {
		return UseAnim.DRINK;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack usedItemstack = itemstack.copy();
		ItemStack retval = new ItemStack(BackroomsModItems.LARGE_GLASS_WATER.get());
		super.finishUsingItem(itemstack, world, entity);
		ExpiredAlmondWaterPlayerFinishesUsingItemProcedure.execute(entity);
		if (itemstack.isEmpty()) {
			return retval;
		} else {
			if (entity instanceof Player player && !player.getAbilities().instabuild) {
				if (!player.getInventory().add(retval))
					player.drop(retval, false);
			}
			return itemstack;
		}
	}

	public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return slotChanged && !oldStack.equals(newStack);
	}
}