// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.client;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(modid = "backrooms", value = Dist.CLIENT)
public final class WhiteFlashClient {
	private static int fadeInTicks;
	private static int holdTicks;
	private static int fadeOutTicks;
	private static int age;
	private static float strength;
	private static boolean active;

	private WhiteFlashClient() {
	}

	public static synchronized void trigger(int fadeIn, int hold, int fadeOut, float alpha) {
		fadeInTicks = Math.max(0, Math.min(100, fadeIn));
		holdTicks = Math.max(0, Math.min(600, hold));
		fadeOutTicks = Math.max(0, Math.min(100, fadeOut));
		strength = Float.isFinite(alpha) ? Math.max(0.0F, Math.min(1.0F, alpha)) : 0.0F;
		age = 0;
		active = fadeInTicks + holdTicks + fadeOutTicks > 0 && strength > 0.0F;
	}

	@SubscribeEvent
	public static synchronized void tick(ClientTickEvent.Post event) {
		if (!active)
			return;
		age++;
		if (age >= fadeInTicks + holdTicks + fadeOutTicks)
			active = false;
	}

	@SubscribeEvent
	public static synchronized void render(RenderGuiEvent.Post event) {
		if (!active)
			return;
		float alpha;
		if (fadeInTicks > 0 && age < fadeInTicks) {
			alpha = strength * Math.min(1.0F, (age + 1.0F) / fadeInTicks);
		} else if (age < fadeInTicks + holdTicks) {
			alpha = strength;
		} else if (fadeOutTicks > 0) {
			int fadeAge = age - fadeInTicks - holdTicks;
			alpha = strength * Math.max(0.0F, 1.0F - (fadeAge + 1.0F) / fadeOutTicks);
		} else {
			alpha = 0.0F;
		}
		int alphaByte = Math.max(0, Math.min(255, Math.round(alpha * 255.0F)));
		if (alphaByte > 0) {
			var graphics = event.getGuiGraphics();
			graphics.fill(0, 0, graphics.guiWidth(), graphics.guiHeight(), (alphaByte << 24) | 0x00FFFFFF);
		}
	}
}