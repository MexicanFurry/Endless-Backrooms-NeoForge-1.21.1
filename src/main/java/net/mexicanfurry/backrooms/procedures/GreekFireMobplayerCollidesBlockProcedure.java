package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.entity.Entity;

public class GreekFireMobplayerCollidesBlockProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getRemainingFireTicks() > 0) {
			entity.igniteForSeconds(30);
		}
	}
}