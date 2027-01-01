package net.mexicanfurry.backrooms.init;

import top.theillusivec4.curios.api.type.capability.ICurio;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.CuriosCapability;

import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import net.minecraft.world.item.ItemStack;

import net.mexicanfurry.backrooms.procedures.CrossNecklaceCuriosWhileBaubleIsEquippedTickProcedure;

public class BackroomsModCuriosCompat {
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(CuriosCapability.ITEM, (stack, context) -> new ICurio() {
			@Override
			public ItemStack getStack() {
				return stack;
			}

			@Override
			public void curioTick(SlotContext slotContext) {
				CrossNecklaceCuriosWhileBaubleIsEquippedTickProcedure.execute(slotContext.entity());
			}
		}, BackroomsModItems.CROSS_NECKLACE.get());
	}
}