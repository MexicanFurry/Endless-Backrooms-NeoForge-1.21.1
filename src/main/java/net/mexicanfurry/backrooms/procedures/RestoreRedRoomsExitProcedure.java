package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;

public class RestoreRedRoomsExitProcedure {
	public static void execute(LevelAccessor world) {
		BackroomsModVariables.WorldVariables.get(world).areTheRedRoomsExitPresent = false;
		BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
		if (world instanceof ServerLevel _level) {
			_level.getServer().getPlayerList().broadcastSystemMessage(Component.literal("Leave the world and come back in for it to work"), false);
		}
	}
}