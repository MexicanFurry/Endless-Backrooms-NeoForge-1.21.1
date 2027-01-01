/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

@EventBusSubscriber(Dist.CLIENT)
public class BackroomsModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(BackroomsModEntities.HAZARDOUS_WASTE_ENTITY.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BackroomsModEntities.BITING_BULLETS_ENTITY.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BackroomsModEntities.BLUE_SMILER_REPELLENT_ENTITY.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BackroomsModEntities.YELLOW_SMILER_REPELLENT_ENTITY.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BackroomsModEntities.GREEN_SMILER_REPELLENT_ENTITY.get(), ThrownItemRenderer::new);
	}
}