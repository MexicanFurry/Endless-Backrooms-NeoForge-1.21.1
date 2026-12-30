// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.ai;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

import java.util.Set;
import java.util.Locale;
import java.util.HashSet;
import java.util.EnumSet;

public final class OverrideMovementGoal extends Goal {
	private static final String STOP_KEY = "backrooms_abandon_override_movement";
	private final Mob mob;
	private Vec3 target;
	private double speed;
	private boolean forcedFlight;
	private String easing;
	private int giveUpAfterTicks;
	private double initialDistance;
	private Vec3 lastPosition;
	private Vec3 activeDestination;
	private int ticks;
	private int noProgressTicks;
	private int routeUnavailableTicks;
	private boolean routeReachable;
	private int lastPathAttemptTick = -1000;
	private boolean finished;
	private boolean previousNoGravity;
	private boolean started;
	private PathNavigation movementNavigation;
	private boolean auxiliaryFlyingNavigation;
	private boolean auxiliaryManualFlight;

	private static final class PathChoice {
		final Path path;
		final Vec3 end;
		final boolean reachesTarget;

		PathChoice(Path path, Vec3 end, boolean reachesTarget) {
			this.path = path;
			this.end = end;
			this.reachesTarget = reachesTarget;
		}
	}

	public OverrideMovementGoal(Mob mob, double x, double y, double z, double speed, String movementMode, int giveUpAfterTicks) {
		this.mob = mob;
		this.target = new Vec3(x, y, z);
		this.speed = Double.isFinite(speed) ? Mth.clamp(speed, 0.05D, 4.0D) : 1.0D;
		String safeMode = normalizeMode(movementMode);
		this.forcedFlight = safeMode.startsWith("FLY_");
		this.easing = this.forcedFlight ? safeMode.substring(4) : "LINEAR";
		this.giveUpAfterTicks = Math.max(0, giveUpAfterTicks);
		this.initialDistance = Math.max(0.001D, mob.position().distanceTo(target));
		this.lastPosition = mob.position();
		this.previousNoGravity = mob.isNoGravity();
		configureNavigation();
		this.routeReachable = this.forcedFlight;
		this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
	}

	private static String normalizeMode(String mode) {
		String safe = mode == null ? "VANILLA" : mode.trim().toUpperCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
		if (safe.equals("FLY_SINEIN"))
			safe = "FLY_SINE_IN";
		if (safe.equals("FLY_SINEOUT"))
			safe = "FLY_SINE_OUT";
		if (safe.equals("FLY_SINEINOUT"))
			safe = "FLY_SINE_IN_OUT";
		return safe.startsWith("FLY_") ? safe : "VANILLA";
	}

	private boolean hasVanillaFlightMovement() {
		return mob.getNavigation() instanceof FlyingPathNavigation || mob.getMoveControl() instanceof FlyingMoveControl || mob instanceof FlyingAnimal || mob instanceof Blaze;
	}

	private boolean hasUsableVanillaFlyingControl() {
		return mob.getMoveControl() instanceof FlyingMoveControl && mob.getAttributes().hasAttribute(Attributes.FLYING_SPEED);
	}

	private void configureNavigation() {
		PathNavigation vanillaNavigation = mob.getNavigation();
		auxiliaryFlyingNavigation = false;
		auxiliaryManualFlight = false;
		if (forcedFlight) {
			movementNavigation = vanillaNavigation;
		} else if (hasVanillaFlightMovement()) {
			movementNavigation = new FlyingPathNavigation(mob, mob.level());
			auxiliaryFlyingNavigation = true;
			auxiliaryManualFlight = !hasUsableVanillaFlyingControl();
		} else {
			movementNavigation = vanillaNavigation;
		}
		refreshAuxiliaryPathRange();
	}

	private void refreshAuxiliaryPathRange() {
		if (auxiliaryFlyingNavigation && movementNavigation instanceof FlyingPathNavigation) {
			movementNavigation.setMaxVisitedNodesMultiplier(8.0F);
		}
	}

	private void stopMovementNavigations() {
		PathNavigation vanillaNavigation = mob.getNavigation();
		if (vanillaNavigation != null)
			vanillaNavigation.stop();
		if (movementNavigation != null && movementNavigation != vanillaNavigation)
			movementNavigation.stop();
	}

	public void updateTarget(double x, double y, double z, double speed, String movementMode, int giveUpAfterTicks) {
		if (!Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z))
			return;
		Vec3 updatedTarget = new Vec3(x, y, z);
		double updatedSpeed = Double.isFinite(speed) ? Mth.clamp(speed, 0.05D, 4.0D) : 1.0D;
		String safeMode = normalizeMode(movementMode);
		boolean updatedForcedFlight = safeMode.startsWith("FLY_");
		String updatedEasing = updatedForcedFlight ? safeMode.substring(4) : "LINEAR";
		int updatedGiveUp = Math.max(0, giveUpAfterTicks);
		double targetShiftSqr = this.target.distanceToSqr(updatedTarget);
		boolean targetMovedEnoughToRepath = targetShiftSqr > 0.25D;
		boolean targetMovedAfterFinish = finished && targetShiftSqr > 1.0E-6D;
		boolean flightModeChanged = this.forcedFlight != updatedForcedFlight;
		boolean settingsChanged = flightModeChanged || Math.abs(this.speed - updatedSpeed) > 1.0E-4D || !this.easing.equals(updatedEasing) || this.giveUpAfterTicks != updatedGiveUp;
		this.target = updatedTarget;
		this.speed = updatedSpeed;
		this.easing = updatedEasing;
		this.giveUpAfterTicks = updatedGiveUp;
		boolean previousFlightOverride = this.forcedFlight || this.auxiliaryManualFlight || this.auxiliaryFlyingNavigation;
		if (flightModeChanged && started) {
			if (previousFlightOverride)
				mob.setNoGravity(previousNoGravity);
			stopMovementNavigations();
		}
		this.forcedFlight = updatedForcedFlight;
		if (flightModeChanged) {
			configureNavigation();
			if (started && (this.forcedFlight || this.auxiliaryManualFlight)) {
				previousNoGravity = mob.isNoGravity();
				mob.setNoGravity(true);
			}
		}
		if (targetMovedEnoughToRepath || targetMovedAfterFinish || flightModeChanged) {
			if (targetMovedEnoughToRepath || targetMovedAfterFinish)
				refreshAuxiliaryPathRange();
			activeDestination = null;
			lastPathAttemptTick = -1000;
			routeReachable = updatedForcedFlight;
			routeUnavailableTicks = 0;
			stopMovementNavigations();
			if (targetMovedEnoughToRepath || targetMovedAfterFinish) {
				initialDistance = Math.max(0.001D, mob.position().distanceTo(updatedTarget));
				lastPosition = mob.position();
				noProgressTicks = 0;
			}
			if (targetMovedAfterFinish || targetMovedEnoughToRepath || flightModeChanged)
				finished = false;
		}
		if (settingsChanged && started && updatedForcedFlight)
			mob.setNoGravity(true);
	}

	@Override
	public boolean canUse() {
		return mob.isAlive() && !mob.isRemoved() && !isStopRequested() && !finished && mob.position().distanceToSqr(target) > 0.04D;
	}

	@Override
	public void start() {
		ticks = 0;
		noProgressTicks = 0;
		routeUnavailableTicks = 0;
		routeReachable = forcedFlight;
		finished = false;
		activeDestination = null;
		lastPathAttemptTick = -1000;
		lastPosition = mob.position();
		configureNavigation();
		previousNoGravity = mob.isNoGravity();
		started = true;
		stopMovementNavigations();
		if (forcedFlight || auxiliaryManualFlight)
			mob.setNoGravity(true);
	}

	@Override
	public boolean canContinueToUse() {
		return mob.isAlive() && !mob.isRemoved() && !isStopRequested() && !finished;
	}

	@Override
	public void tick() {
		if (!mob.isAlive() || isStopRequested()) {
			finishMovement();
			return;
		}
		ticks++;
		Vec3 current = mob.position();
		double targetDistance = current.distanceTo(target);
		double arrivalTolerance = forcedFlight ? Math.max(0.30D, mob.getBbWidth() * 0.18D) : Math.max(0.75D, mob.getBbWidth() * 0.5D);
		if (targetDistance <= arrivalTolerance) {
			finishMovement();
			return;
		}
		mob.getLookControl().setLookAt(target.x, target.y + mob.getBbHeight() * 0.5D, target.z);
		double progress = Mth.clamp(1.0D - targetDistance / initialDistance, 0.0D, 1.0D);
		double easedSpeed = speed * easingFactor(progress);
		if (forcedFlight) {
			Vec3 difference = target.subtract(current);
			double distance = difference.length();
			if (distance <= arrivalTolerance) {
				finishMovement();
				return;
			}
			Vec3 direction = difference.scale(1.0D / Math.max(1.0E-6D, distance));
			double flightSpeed = Mth.clamp(easedSpeed * 0.3D, 0.025D, 0.8D);
			stopMovementNavigations();
			mob.setDeltaMovement(direction.scale(flightSpeed));
			mob.hurtMarked = true;
			routeReachable = true;
			routeUnavailableTicks = 0;
		} else {
			PathNavigation navigation = movementNavigation != null ? movementNavigation : mob.getNavigation();
			if (auxiliaryFlyingNavigation)
				mob.getNavigation().stop();
			if ((activeDestination == null || navigation.isDone()) && ticks - lastPathAttemptTick >= 10) {
				lastPathAttemptTick = ticks;
				PathChoice choice = findBestPath(navigation);
				if (choice != null) {
					activeDestination = choice.end;
					routeReachable = choice.reachesTarget;
					if (!navigation.moveTo(choice.path, easedSpeed))
						activeDestination = null;
				} else {
					activeDestination = null;
					routeReachable = false;
				}
			}
			if (auxiliaryFlyingNavigation)
				navigation.tick();
			if (auxiliaryManualFlight)
				tickManualFlight(navigation, easedSpeed);
			if (activeDestination != null && current.distanceTo(activeDestination) <= Math.max(0.40D, mob.getBbWidth() * 0.25D)) {
				activeDestination = null;
			}
			if (routeReachable || current.distanceToSqr(lastPosition) >= 0.0025D) {
				routeUnavailableTicks = 0;
			} else if (navigation.isDone()) {
				routeUnavailableTicks++;
			}
			if (giveUpAfterTicks > 0 && routeUnavailableTicks >= giveUpAfterTicks) {
				finishMovement();
				return;
			}
		}
		if (ticks % 20 == 0) {
			Vec3 now = mob.position();
			if (now.distanceToSqr(lastPosition) < 0.0025D)
				noProgressTicks += 20;
			else
				noProgressTicks = 0;
			lastPosition = now;
			if (giveUpAfterTicks > 0 && noProgressTicks >= giveUpAfterTicks) {
				finishMovement();
				return;
			}
		}
	}

	private PathChoice findBestPath(PathNavigation navigation) {
		if (navigation == null)
			return null;
		BlockPos origin = BlockPos.containing(target);
		if (navigation instanceof FlyingPathNavigation) {
			PathChoice bestPartial = null;
			double bestPartialDistance = Double.POSITIVE_INFINITY;
			AABB exactBox = mob.getBoundingBox().move(target.x - mob.getX(), target.y - mob.getY(), target.z - mob.getZ());
			if (mob.level().noCollision(mob, exactBox)) {
				Path exactPath = navigation.createPath(target.x, target.y, target.z, 0);
				if (exactPath != null && exactPath.getEndNode() != null) {
					Node end = exactPath.getEndNode();
					Vec3 endpoint = new Vec3(end.x + 0.5D, end.y, end.z + 0.5D);
					if (exactPath.canReach())
						return new PathChoice(exactPath, endpoint, true);
					if (exactPath.getNodeCount() > 1) {
						bestPartial = new PathChoice(exactPath, endpoint, false);
						bestPartialDistance = endpoint.distanceToSqr(target);
					}
				}
			}
			Set<BlockPos> flightTargets = new HashSet<>();
			for (int dx = -1; dx <= 1; dx++) {
				for (int dy = -1; dy <= 1; dy++) {
					for (int dz = -1; dz <= 1; dz++) {
						BlockPos candidate = origin.offset(dx, dy, dz);
						if (isFreeFlyingDestination(candidate))
							flightTargets.add(candidate);
					}
				}
			}
			if (!flightTargets.isEmpty()) {
				Path flightPath = navigation.createPath(flightTargets, 0);
				if (flightPath != null && flightPath.getTarget() != null && flightTargets.contains(flightPath.getTarget()) && flightPath.getEndNode() != null) {
					Node end = flightPath.getEndNode();
					Vec3 endpoint = new Vec3(end.x + 0.5D, end.y, end.z + 0.5D);
					AABB endBox = mob.getBoundingBox().move(endpoint.x - mob.getX(), endpoint.y - mob.getY(), endpoint.z - mob.getZ());
					if (mob.level().noCollision(mob, endBox)) {
						if (flightPath.canReach())
							return new PathChoice(flightPath, endpoint, true);
						if (flightPath.getNodeCount() > 1) {
							double candidateDistance = endpoint.distanceToSqr(target);
							if (candidateDistance < bestPartialDistance) {
								bestPartial = new PathChoice(flightPath, endpoint, false);
								bestPartialDistance = candidateDistance;
							}
						}
					}
				}
			}
			return bestPartial;
		}
		Set<BlockPos> pathTargets = new HashSet<>();
		pathTargets.add(origin);
		if (navigation instanceof GroundPathNavigation) {
			pathTargets.add(origin.above());
			pathTargets.add(origin.below());
			int[][] offsets = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
			for (int dy = -1; dy <= 1; dy++) {
				for (int[] offset : offsets) {
					BlockPos candidate = origin.offset(offset[0], dy, offset[1]);
					if (mob.level().hasChunkAt(candidate))
						pathTargets.add(candidate);
				}
			}
		}
		Path path = navigation.createPath(pathTargets, 0);
		if (path == null || path.getTarget() == null || !pathTargets.contains(path.getTarget()))
			return null;
		Node end = path.getEndNode();
		if (end == null)
			return null;
		Vec3 endpoint = new Vec3(end.x + 0.5D, end.y, end.z + 0.5D);
		BlockPos endPos = new BlockPos(end.x, end.y, end.z);
		if (navigation instanceof GroundPathNavigation) {
			BlockPos support = endPos.below();
			if (!mob.level().hasChunkAt(support) || !mob.level().getBlockState(support).blocksMotion())
				return null;
		}
		AABB endBox = mob.getBoundingBox().move(endpoint.x - mob.getX(), endpoint.y - mob.getY(), endpoint.z - mob.getZ());
		if (!mob.level().noCollision(mob, endBox))
			return null;
		return new PathChoice(path, endpoint, path.canReach());
	}

	private void tickManualFlight(PathNavigation navigation, double easedSpeed) {
		mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY(), mob.getZ(), 0.0D);
		Path path = navigation == null ? null : navigation.getPath();
		if (path == null || path.isDone()) {
			Vec3 slowed = mob.getDeltaMovement().scale(0.60D);
			if (slowed.lengthSqr() < 0.0004D)
				slowed = Vec3.ZERO;
			mob.setDeltaMovement(slowed);
			return;
		}
		Vec3 waypoint = path.getNextEntityPos(mob);
		Vec3 offset = waypoint.subtract(mob.position());
		double distance = offset.length();
		if (!Double.isFinite(distance) || distance < 1.0E-5D)
			return;
		double baseSpeed = mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
		if (!Double.isFinite(baseSpeed) || baseSpeed <= 0.0D)
			baseSpeed = 0.10D;
		double desiredSpeed = Mth.clamp(baseSpeed * easedSpeed * 1.30D, 0.025D, 0.65D);
		Vec3 desiredVelocity = offset.scale(desiredSpeed / distance);
		Vec3 currentVelocity = mob.getDeltaMovement();
		Vec3 smoothedVelocity = currentVelocity.scale(0.25D).add(desiredVelocity.scale(0.75D));
		double maxVelocity = Math.max(0.025D, desiredSpeed * 1.15D);
		double actualSpeed = smoothedVelocity.length();
		if (actualSpeed > maxVelocity)
			smoothedVelocity = smoothedVelocity.scale(maxVelocity / actualSpeed);
		mob.setDeltaMovement(smoothedVelocity);
		double horizontalDistance = Math.sqrt(offset.x * offset.x + offset.z * offset.z);
		float yaw = (float) (Math.atan2(offset.z, offset.x) * (180.0D / Math.PI)) - 90.0F;
		float pitch = (float) (-Math.atan2(offset.y, horizontalDistance) * (180.0D / Math.PI));
		mob.setYRot(yaw);
		mob.setYBodyRot(yaw);
		mob.setYHeadRot(yaw);
		mob.setXRot(pitch);
		mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY(), mob.getZ(), 0.0D);
		mob.hurtMarked = true;
	}

	private boolean isFreeFlyingDestination(BlockPos pos) {
		if (!mob.level().hasChunkAt(pos))
			return false;
		AABB destinationBox = mob.getBoundingBox().move(pos.getX() + 0.5D - mob.getX(), pos.getY() - mob.getY(), pos.getZ() + 0.5D - mob.getZ());
		return mob.level().noCollision(mob, destinationBox);
	}

	private double easingFactor(double progress) {
		double p = Mth.clamp(progress, 0.0D, 1.0D);
		double value;
		switch (easing) {
			case "SINE_IN", "SINEIN" -> value = 1.0D - Math.cos(p * Math.PI * 0.5D);
			case "SINE_OUT", "SINEOUT" -> value = Math.cos(p * Math.PI * 0.5D);
			case "SINE", "SINE_IN_OUT", "SINEINOUT" -> value = -(Math.cos(Math.PI * p) - 1.0D) * 0.5D;
			default -> value = 1.0D;
		}
		return Mth.clamp(value, 0.35D, 1.0D);
	}

	private boolean isStopRequested() {
		return mob.getPersistentData().getBoolean("backrooms_abandon_block_task") || mob.getPersistentData().getBoolean(STOP_KEY);
	}

	private void finishMovement() {
		finished = true;
		stopMovementNavigations();
		if (forcedFlight || auxiliaryManualFlight || auxiliaryFlyingNavigation) {
			if (started)
				mob.setNoGravity(previousNoGravity);
			if (!mob.isRemoved())
				mob.setDeltaMovement(Vec3.ZERO);
			if (!mob.isRemoved())
				mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY(), mob.getZ(), 0.0D);
		}
		started = false;
	}

	@Override
	public void stop() {
		stopMovementNavigations();
		if (forcedFlight || auxiliaryManualFlight || auxiliaryFlyingNavigation) {
			if (started)
				mob.setNoGravity(previousNoGravity);
			if (!mob.isRemoved())
				mob.setDeltaMovement(Vec3.ZERO);
			if (!mob.isRemoved())
				mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY(), mob.getZ(), 0.0D);
		}
		started = false;
	}
}