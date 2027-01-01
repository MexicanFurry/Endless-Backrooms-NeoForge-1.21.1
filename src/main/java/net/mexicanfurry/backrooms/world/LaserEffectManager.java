// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.world;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleOptions;

import java.util.*;

@EventBusSubscriber(modid = "backrooms")
public final class LaserEffectManager {
	private static final String OWNER_MOD_ID = "backrooms";
	private static final int FADE_OUT_TICKS = 10;
	private static final double MAX_LASER_LENGTH = 512.0D;
	private static final int MAX_EFFECTS_PER_LEVEL = 64;
	private static final int MAX_POINTS_PER_EFFECT_TICK = 160;
	private static final int MAX_POINTS_PER_LEVEL_TICK = 2048;
	private static final int MAX_GEOMETRY_POINTS = 1200;
	private static final Map<ServerLevel, Map<UUID, LaserEffect>> ACTIVE = new WeakHashMap<>();

	private static final class LaserEffect {
		final String owner;
		final Vec3 start;
		final Vec3 end;
		final String pattern;
		final int typeRate;
		final int particleRate;
		final double spread;
		final ParticleOptions particle;
		final long startedAt;
		final int displayTicks;
		final int fadeInTicks;
		final UUID id;

		LaserEffect(String owner, Vec3 start, Vec3 end, String pattern, int typeRate, int particleRate, double spread, ParticleOptions particle, long startedAt, int displayTicks, int fadeInTicks, UUID id) {
			this.owner = owner;
			this.start = start;
			this.end = end;
			this.pattern = pattern;
			this.typeRate = typeRate;
			this.particleRate = particleRate;
			this.spread = spread;
			this.particle = particle;
			this.startedAt = startedAt;
			this.displayTicks = displayTicks;
			this.fadeInTicks = fadeInTicks;
			this.id = id;
		}
	}

	private LaserEffectManager() {
	}

	public static void start(ServerLevel level, Vec3 start, Vec3 end, String pattern, int typeRate, int particleRate, double spread, double durationSeconds, ParticleOptions particle) {
		if (level == null || level.isClientSide() || start == null || end == null || particle == null)
			return;
		if (!Double.isFinite(durationSeconds) || durationSeconds < 0.0D)
			return;
		if (!Double.isFinite(start.x) || !Double.isFinite(start.y) || !Double.isFinite(start.z) || !Double.isFinite(end.x) || !Double.isFinite(end.y) || !Double.isFinite(end.z))
			return;
		if (start.distanceTo(end) > MAX_LASER_LENGTH)
			return;
		double duration = Math.max(0.0D, Math.min(120.0D, durationSeconds));
		int displayTicks = duration <= 0.0D ? 0 : Math.max(1, Math.min(2400, (int) Math.ceil(duration * 20.0D)));
		int fadeInTicks;
		if (duration < 0.1D) {
			fadeInTicks = 0;
		} else if (duration < 0.5D) {
			fadeInTicks = 2;
		} else {
			fadeInTicks = Math.min(10, Math.max(2, (int) Math.ceil(displayTicks * 0.25D)));
		}
		String safePattern = pattern == null ? "STRING" : pattern;
		if (!safePattern.equals("STRING") && !safePattern.equals("SNAKE") && !safePattern.equals("RINGS") && !safePattern.equals("COIL") && !safePattern.equals("STARS") && !safePattern.equals("SQUARES") && !safePattern.equals("TRIANGLES"))
			safePattern = "STRING";
		int safeTypeRate = Math.max(1, Math.min(32, typeRate));
		int safeParticleRate = Math.max(1, Math.min(16, particleRate));
		double safeSpread = Double.isFinite(spread) ? Math.max(0.0D, Math.min(16.0D, spread)) : 0.0D;
		UUID id = UUID.randomUUID();
		LaserEffect effect = new LaserEffect(OWNER_MOD_ID, start, end, safePattern, safeTypeRate, safeParticleRate, safeSpread, particle, level.getGameTime(), displayTicks, fadeInTicks, id);
		synchronized (ACTIVE) {
			Map<UUID, LaserEffect> effects = ACTIVE.computeIfAbsent(level, ignored -> new HashMap<>());
			if (effects.size() >= MAX_EFFECTS_PER_LEVEL)
				return;
			effects.put(id, effect);
		}
	}

	@SubscribeEvent
	public static void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level))
			return;
		synchronized (ACTIVE) {
			Map<UUID, LaserEffect> effects = ACTIVE.get(level);
			if (effects == null || effects.isEmpty())
				return;
			long now = level.getGameTime();
			Iterator<Map.Entry<UUID, LaserEffect>> iterator = effects.entrySet().iterator();
			int remainingEffects = effects.size();
			int remainingLevelBudget = MAX_POINTS_PER_LEVEL_TICK;
			while (iterator.hasNext()) {
				LaserEffect effect = iterator.next().getValue();
				long age = Math.max(0L, now - effect.startedAt);
				long totalLife = (long) effect.displayTicks + FADE_OUT_TICKS;
				if (age >= totalLife) {
					iterator.remove();
					remainingEffects--;
					continue;
				}
				double intensity = 1.0D;
				if (effect.fadeInTicks > 0 && age < effect.fadeInTicks) {
					intensity = Math.min(1.0D, (age + 1.0D) / effect.fadeInTicks);
				}
				if (age >= effect.displayTicks) {
					double fade = 1.0D - ((age - effect.displayTicks) / (double) FADE_OUT_TICKS);
					intensity = Math.min(intensity, Math.max(0.0D, fade));
				}
				int fairShare = remainingEffects > 0 ? Math.max(0, remainingLevelBudget / remainingEffects) : 0;
				if (intensity > 0.0D && fairShare > 0 && remainingLevelBudget > 0) {
					int emitted = render(level, effect, age, intensity, Math.min(fairShare, remainingLevelBudget));
					remainingLevelBudget = Math.max(0, remainingLevelBudget - emitted);
				}
				remainingEffects--;
			}
			if (effects.isEmpty())
				ACTIVE.remove(level);
		}
	}

	private static int render(ServerLevel level, LaserEffect effect, long age, double intensity, int tickBudget) {
		if (tickBudget <= 0)
			return 0;
		Vec3 delta = effect.end.subtract(effect.start);
		double length = delta.length();
		Vec3 forward = length < 1.0E-6D ? new Vec3(0.0D, 0.0D, 1.0D) : delta.scale(1.0D / length);
		Vec3 reference = Math.abs(forward.y) > 0.95D ? new Vec3(1.0D, 0.0D, 0.0D) : new Vec3(0.0D, 1.0D, 0.0D);
		Vec3 u = forward.cross(reference).normalize();
		Vec3 v = forward.cross(u).normalize();
		double phase = age * 0.18D;
		List<Vec3> points = new ArrayList<>();
		int segments = Math.max(2, Math.min(256, (int) Math.ceil(Math.max(1.0D, length) * effect.particleRate)));
		switch (effect.pattern) {
			case "SNAKE" -> {
				for (int i = 0; i <= segments && points.size() < MAX_GEOMETRY_POINTS; i++) {
					double t = i / (double) segments;
					double angle = t * effect.typeRate * Math.PI * 2.0D + phase;
					points.add(effect.start.add(delta.scale(t)).add(u.scale(Math.sin(angle) * effect.spread)));
				}
			}
			case "RINGS" -> {
				int ringSamples = Math.max(8, Math.min(32, effect.particleRate * 3));
				double ringSpacing = Math.max(0.5D, 6.0D / Math.max(1, effect.typeRate));
				int desiredRings = Math.max(2, (int) Math.ceil(Math.max(1.0D, length) / ringSpacing) + 1);
				int budgetRings = Math.max(1, Math.min(MAX_POINTS_PER_EFFECT_TICK, tickBudget) / ringSamples);
				int geometryRings = Math.max(1, MAX_GEOMETRY_POINTS / ringSamples);
				int ringCount = Math.max(1, Math.min(64, Math.min(desiredRings, Math.min(budgetRings, geometryRings))));
				for (int ring = 0; ring < ringCount && points.size() + ringSamples <= MAX_GEOMETRY_POINTS; ring++) {
					double t = ringCount == 1 ? 0.5D : ring / (double) (ringCount - 1);
					Vec3 center = effect.start.add(delta.scale(t));
					for (int j = 0; j < ringSamples && points.size() < MAX_GEOMETRY_POINTS; j++) {
						double a = j * Math.PI * 2.0D / ringSamples + phase;
						points.add(center.add(u.scale(Math.cos(a) * effect.spread)).add(v.scale(Math.sin(a) * effect.spread)));
					}
				}
			}
			case "COIL" -> {
				for (int i = 0; i <= segments && points.size() < MAX_GEOMETRY_POINTS; i++) {
					double t = i / (double) segments;
					double a = t * effect.typeRate * Math.PI * 2.0D + phase;
					Vec3 offset = u.scale(Math.cos(a) * effect.spread).add(v.scale(Math.sin(a) * effect.spread));
					points.add(effect.start.add(delta.scale(t)).add(offset));
				}
			}
			case "STARS", "SQUARES", "TRIANGLES" -> {
				int vertices = effect.pattern.equals("STARS") ? 10 : effect.pattern.equals("SQUARES") ? 4 : 3;
				int edgeSteps = Math.max(1, Math.min(3, effect.particleRate / 2));
				int pointsPerShape = vertices * edgeSteps;
				int maxShapesByBudget = Math.max(1, Math.min(tickBudget, MAX_POINTS_PER_EFFECT_TICK) / pointsPerShape);
				int maxShapesByGeometry = Math.max(1, MAX_GEOMETRY_POINTS / pointsPerShape);
				double spacing = Math.max(0.75D, 8.0D / Math.max(1, effect.typeRate));
				int desiredShapes = Math.max(1, (int) Math.ceil(Math.max(1.0D, length) / spacing));
				int shapeCount = Math.max(1, Math.min(desiredShapes, Math.min(64, Math.min(maxShapesByBudget, maxShapesByGeometry))));
				double rotationPhase = age * 0.018D;
				double angleOffset = effect.pattern.equals("SQUARES") ? Math.PI / 4.0D : effect.pattern.equals("TRIANGLES") ? -Math.PI / 2.0D : 0.0D;
				for (int shape = 0; shape < shapeCount && points.size() + pointsPerShape <= MAX_GEOMETRY_POINTS; shape++) {
					double t = (shape + 0.5D) / shapeCount;
					Vec3 center = effect.start.add(delta.scale(t));
					double twist = rotationPhase + t * 0.08D;
					for (int edge = 0; edge < vertices; edge++) {
						double radius1 = effect.pattern.equals("STARS") && edge % 2 == 1 ? 0.38D : 1.0D;
						double radius2 = effect.pattern.equals("STARS") && (edge + 1) % 2 == 1 ? 0.38D : 1.0D;
						double a1 = edge * Math.PI * 2.0D / vertices + angleOffset + twist;
						double a2 = (edge + 1) * Math.PI * 2.0D / vertices + angleOffset + twist;
						Vec3 p1 = u.scale(Math.cos(a1) * effect.spread * radius1).add(v.scale(Math.sin(a1) * effect.spread * radius1));
						Vec3 p2 = u.scale(Math.cos(a2) * effect.spread * radius2).add(v.scale(Math.sin(a2) * effect.spread * radius2));
						for (int step = 0; step < edgeSteps; step++) {
							double q = step / (double) edgeSteps;
							points.add(center.add(p1.scale(1.0D - q)).add(p2.scale(q)));
						}
					}
				}
			}
			default -> {
				for (int i = 0; i <= segments && points.size() < MAX_GEOMETRY_POINTS; i++) {
					double t = i / (double) segments;
					points.add(effect.start.add(delta.scale(t)));
				}
			}
		}
		if (points.isEmpty())
			points.add(effect.start);
		int emitCount = Math.max(1, Math.min(Math.min(MAX_POINTS_PER_EFFECT_TICK, tickBudget), (int) Math.ceil(points.size() * intensity)));
		for (int i = 0; i < emitCount; i++) {
			int index = emitCount == 1 ? points.size() / 2 : (int) Math.round(i * (points.size() - 1.0D) / (emitCount - 1.0D));
			Vec3 point = points.get(Math.max(0, Math.min(points.size() - 1, index)));
			level.sendParticles(effect.particle, point.x, point.y, point.z, 0, 0.0D, 0.0D, 0.0D, 0.0D);
		}
		return emitCount;
	}
}