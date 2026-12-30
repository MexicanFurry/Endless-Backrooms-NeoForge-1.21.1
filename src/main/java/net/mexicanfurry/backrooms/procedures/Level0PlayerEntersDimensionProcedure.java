package net.mexicanfurry.backrooms.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;

public class Level0PlayerEntersDimensionProcedure {
	public static void execute(double x, double z, Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = (-60);
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = -60;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = (-50);
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = -50;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = (-40);
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = -40;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = (-30);
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = -30;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = (-20);
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = -20;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = (-10);
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = -10;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 0;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 0;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 10;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 10;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 20;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 20;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 30;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 30;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 40;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 40;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 50;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 50;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 60;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 60;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 70;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 70;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 80;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 80;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 90;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 90;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 100;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 100;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 110;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 110;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 120;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 120;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 130;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 130;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 140;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 140;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 150;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 150;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 160;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 160;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 170;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 170;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 180;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 180;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 190;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 190;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 200;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 200;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 210;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 210;
				_vars.markSyncDirty();
			}
		} else if (Math.random() < 0.0333) {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 220;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 220;
				_vars.markSyncDirty();
			}
		} else {
			{
				Entity _ent = entity;
				double _tx = x;
				double _ty = 230;
				double _tz = z;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			{
				BackroomsModVariables.PlayerVariables _vars = entity.getData(BackroomsModVariables.PLAYER_VARIABLES);
				_vars.Level0PlayerCurrentFloor = 230;
				_vars.markSyncDirty();
			}
		}
	}
}