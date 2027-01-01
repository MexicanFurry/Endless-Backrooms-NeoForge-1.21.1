/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mexicanfurry.backrooms.client.gui.PercentageMeterScreenScreen;

@EventBusSubscriber(Dist.CLIENT)
public class BackroomsModScreens {
	@SubscribeEvent
	public static void clientLoad(RegisterMenuScreensEvent event) {
		event.register(BackroomsModMenus.PERCENTAGE_METER_SCREEN.get(), PercentageMeterScreenScreen::new);
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}