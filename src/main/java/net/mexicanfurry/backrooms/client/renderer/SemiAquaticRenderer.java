// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.client.renderer;

import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.LivingEntity;

import java.util.Deque;
import java.util.ArrayDeque;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.PoseStack;

@EventBusSubscriber(modid = "backrooms", value = Dist.CLIENT)
public final class SemiAquaticRenderer {
	private static final ThreadLocal<Deque<PoseStack>> PUSHED = ThreadLocal.withInitial(ArrayDeque::new);

	private SemiAquaticRenderer() {
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onRenderLiving(RenderLivingEvent.Pre<?, ?> event) {
		LivingEntity entity = event.getEntity();
		if (entity == null)
			return;
		boolean waterTilt = entity.isInWater() && net.mexicanfurry.backrooms.client.SemiAquaticClientState.isTiltEnabled(entity) && Math.abs(entity.getXRot()) > 5.0F;
		boolean fullFacing = net.mexicanfurry.backrooms.client.EntityFacingClientState.isActive(entity);
		if (!waterTilt && !fullFacing)
			return;
		PoseStack poseStack = event.getPoseStack();
		poseStack.pushPose();
		float centerY = entity.getBbHeight() * 0.5F;
		float bodyPitch = fullFacing ? net.mexicanfurry.backrooms.client.EntityFacingClientState.getBodyPitch(entity) : entity.getXRot();
		poseStack.rotateAround(Axis.XP.rotationDegrees(-bodyPitch), 0.0F, centerY, 0.0F);
		if (fullFacing) {
			float bank = net.minecraft.util.Mth.clamp(net.minecraft.util.Mth.wrapDegrees(entity.getYRot() - entity.yBodyRot) * 0.35F, -45.0F, 45.0F);
			poseStack.rotateAround(Axis.ZP.rotationDegrees(-bank), 0.0F, centerY, 0.0F);
		}
		PUSHED.get().push(poseStack);
	}

	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void onRenderLivingPost(RenderLivingEvent.Post<?, ?> event) {
		Deque<PoseStack> stack = PUSHED.get();
		if (!stack.isEmpty() && stack.peek() == event.getPoseStack()) {
			stack.pop().popPose();
		}
		if (stack.isEmpty())
			PUSHED.remove();
	}
}