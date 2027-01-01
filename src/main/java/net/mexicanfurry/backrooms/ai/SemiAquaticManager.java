// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.ai;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.BlockPos;

import java.util.EnumSet;

@EventBusSubscriber(modid = "backrooms")
public final class SemiAquaticManager {
	private static final String DATA_KEY = "backrooms_semi_aquatic";

	private SemiAquaticManager() {
	}

	public static synchronized void configure(ServerLevel level, Mob mob, boolean active, double speed, double waterSpeedMultiplier, boolean tilt) {
		if (level == null || mob == null || mob.isRemoved() || mob.level() != level || level.isClientSide())
			return;
		CompoundTag old = readData(mob);
		if (!active) {
			boolean wasEnabled = old.getBoolean("Enabled");
			mob.getPersistentData().remove(DATA_KEY);
			mob.goalSelector.getAvailableGoals().removeIf(wrapped -> wrapped.getGoal() instanceof SemiAquaticSwimGoal);
			ensureFloatGoal(mob);
			if (wasEnabled) {
				mob.setSwimming(false);
				if (mob.getPose() == net.minecraft.world.entity.Pose.SWIMMING)
					mob.setPose(net.minecraft.world.entity.Pose.STANDING);
				net.mexicanfurry.backrooms.network.SemiAquaticNetwork.sendToTracking(mob, false, false);
			}
			return;
		}
		double safeSpeed = Double.isFinite(speed) ? Mth.clamp(speed, 0.0D, 1.5D) : 0.15D;
		double safeWaterMultiplier = Double.isFinite(waterSpeedMultiplier) ? Mth.clamp(waterSpeedMultiplier, 0.0D, 10.0D) : 1.0D;
		boolean changed = !old.getBoolean("Enabled") || old.getBoolean("Tilt") != tilt || Math.abs(old.getDouble("Speed") - safeSpeed) > 1.0E-5D || Math.abs(old.getDouble("WaterSpeedMultiplier") - safeWaterMultiplier) > 1.0E-5D;
		CompoundTag data = new CompoundTag();
		data.putBoolean("Enabled", true);
		data.putBoolean("Tilt", tilt);
		data.putDouble("Speed", safeSpeed);
		data.putDouble("WaterSpeedMultiplier", safeWaterMultiplier);
		mob.getPersistentData().put(DATA_KEY, data);
		ensureFloatGoal(mob);
		ensureSwimGoal(mob);
		if (changed)
			net.mexicanfurry.backrooms.network.SemiAquaticNetwork.sendToTracking(mob, true, tilt);
	}

	@SubscribeEvent
	public static synchronized void onEntityJoin(EntityJoinLevelEvent event) {
		if (!(event.getLevel() instanceof ServerLevel) || !(event.getEntity() instanceof Mob mob))
			return;
		CompoundTag data = readData(mob);
		if (data.getBoolean("Enabled")) {
			ensureFloatGoal(mob);
			ensureSwimGoal(mob);
			net.mexicanfurry.backrooms.network.SemiAquaticNetwork.sendToTracking(mob, true, data.getBoolean("Tilt"));
		}
	}

	@SubscribeEvent
	public static void onStartTracking(PlayerEvent.StartTracking event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player && event.getTarget() instanceof Mob mob) {
			CompoundTag data = readData(mob);
			net.mexicanfurry.backrooms.network.SemiAquaticNetwork.sendToPlayer(player, mob, data.getBoolean("Enabled"), data.getBoolean("Tilt"));
		}
	}

	@SubscribeEvent
	public static void onStopTracking(PlayerEvent.StopTracking event) {
		if (event.getEntity() instanceof net.minecraft.server.level.ServerPlayer player && event.getTarget() instanceof Mob mob) {
			net.mexicanfurry.backrooms.network.SemiAquaticNetwork.sendToPlayer(player, mob, false, false);
		}
	}

	private static void ensureFloatGoal(Mob mob) {
		boolean hasFloatGoal = mob.goalSelector.getAvailableGoals().stream().anyMatch(wrapped -> wrapped.getGoal() instanceof FloatGoal);
		if (!hasFloatGoal)
			mob.goalSelector.addGoal(0, new FloatGoal(mob));
	}

	private static void ensureSwimGoal(Mob mob) {
		boolean hasSwimGoal = mob.goalSelector.getAvailableGoals().stream().anyMatch(wrapped -> wrapped.getGoal() instanceof SemiAquaticSwimGoal);
		if (!hasSwimGoal) {
			mob.goalSelector.addGoal(99, new SemiAquaticSwimGoal(mob));
		}
	}

	private static final class SemiAquaticSwimGoal extends Goal {
		private final Mob mob;

		private SemiAquaticSwimGoal(Mob mob) {
			this.mob = mob;
			this.setFlags(EnumSet.noneOf(Goal.Flag.class));
		}

		private boolean enabledAndInWater() {
			return mob.isAlive() && !mob.isRemoved() && mob.isInWater() && readData(mob).getBoolean("Enabled");
		}

		@Override
		public boolean canUse() {
			return enabledAndInWater();
		}

		@Override
		public boolean canContinueToUse() {
			return enabledAndInWater();
		}

		@Override
		public void tick() {
			apply(mob, readData(mob));
		}

		@Override
		public void stop() {
			mob.setSwimming(false);
			if (mob.getPose() == net.minecraft.world.entity.Pose.SWIMMING)
				mob.setPose(net.minecraft.world.entity.Pose.STANDING);
			Vec3 current = mob.getDeltaMovement();
			mob.setDeltaMovement(current.x * 0.8D, current.y, current.z * 0.8D);
		}
	}

	private static void apply(Mob mob, CompoundTag data) {
		if (!data.getBoolean("Enabled") || !mob.isInWater())
			return;
		Vec3 destination = null;
		LookControl look = mob.getLookControl();
		if (look != null && look.isLookingAtTarget()) {
			Vec3 wanted = new Vec3(look.getWantedX(), look.getWantedY(), look.getWantedZ());
			if (Double.isFinite(wanted.x) && Double.isFinite(wanted.y) && Double.isFinite(wanted.z) && wanted.distanceToSqr(mob.position()) <= 64.0D * 64.0D) {
				destination = wanted;
			}
		}
		if (destination == null) {
			Entity target = mob.getTarget();
			if (target != null && target.isAlive() && target != mob && !target.isRemoved() && target.level() == mob.level()) {
				destination = new Vec3(target.getX(), target.getEyeY(), target.getZ());
			}
		}
		if (destination == null) {
			BlockPos navigationTarget = mob.getNavigation().getTargetPos();
			if (navigationTarget != null) {
				destination = new Vec3(navigationTarget.getX() + 0.5D, navigationTarget.getY() + Math.max(0.35D, mob.getBbHeight() * 0.5D), navigationTarget.getZ() + 0.5D);
			}
		}
		if (destination == null) {
			mob.setSwimming(false);
			return;
		}
		Vec3 difference = destination.subtract(mob.getX(), mob.getY() + mob.getBbHeight() * 0.5D, mob.getZ());
		double distance = difference.length();
		double baseSpeed = data.getDouble("Speed");
		double multiplier = data.getDouble("WaterSpeedMultiplier");
		double swimSpeed = Mth.clamp(baseSpeed * Math.max(0.0D, multiplier), 0.0D, 1.5D);
		mob.setSwimming(true);
		if (look != null)
			look.setLookAt(destination.x, destination.y, destination.z);
		mob.getNavigation().stop();
		mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY(), mob.getZ(), 0.0D);
		if (distance > 0.15D && swimSpeed > 0.0D) {
			Vec3 desired = difference.scale(1.0D / distance).scale(swimSpeed);
			Vec3 current = mob.getDeltaMovement();
			Vec3 next = current.scale(0.20D).add(desired.scale(0.80D));
			mob.setDeltaMovement(next);
		} else if (swimSpeed <= 0.0D) {
			Vec3 current = mob.getDeltaMovement();
			mob.setDeltaMovement(current.x * 0.45D, current.y * 0.45D, current.z * 0.45D);
		}
		double horizontalSqr = difference.x * difference.x + difference.z * difference.z;
		if (horizontalSqr > 1.0E-4D) {
			float desiredYaw = Mth.wrapDegrees((float) (Mth.atan2(difference.z, difference.x) * (180.0D / Math.PI)) - 90.0F);
			mob.yRotO = desiredYaw;
			mob.setYRot(desiredYaw);
			mob.yHeadRotO = desiredYaw;
			mob.yHeadRot = desiredYaw;
			mob.yBodyRotO = desiredYaw;
			mob.yBodyRot = desiredYaw;
		}
	}

	private static CompoundTag readData(Mob mob) {
		return mob.getPersistentData().getCompound(DATA_KEY);
	}
}