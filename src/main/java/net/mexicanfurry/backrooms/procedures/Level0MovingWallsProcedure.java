package net.mexicanfurry.backrooms.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.SectionPos;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mexicanfurry.backrooms.network.BackroomsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class Level0MovingWallsProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double distance = 0;
		if (!world.isClientSide()) {
			distance = -17;
			if ((entity.level().dimension()) == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("backrooms:level_0"))
					&& world.getBiome(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())).is(ResourceLocation.parse("backrooms:level_0_the_lobby"))
					&& (new Vec3((entity.getX()), (entity.getY()), (entity.getZ())).distanceTo(new Vec3(58, 0, 58)) > 25 || new Vec3((entity.getX()), (entity.getY()), (entity.getZ())).distanceTo(new Vec3((-7537), (-59), (-337))) > 25
							|| new Vec3((entity.getX()), (entity.getY()), (entity.getZ())).distanceTo(new Vec3(216, 228, 433)) > 25)
					&& getEntityGameType(entity) == GameType.SURVIVAL) {
				if (BackroomsModVariables.WorldVariables.get(world).Level0MovingWallsTimer == 0) {
					BackroomsModVariables.WorldVariables.get(world).Level0MovingWallsTimer = Mth.nextInt(RandomSource.create(), 100, 600);
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
					if ((world.getChunkSource()
							.hasChunk(
									SectionPos.blockToSectionCoord(entity.level()
											.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY, entity)).getBlockPos().getX()),
									SectionPos.blockToSectionCoord(
											entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY, entity))
													.getBlockPos().getZ()))
							|| world.getChunkSource().hasChunk(
									SectionPos.blockToSectionCoord(entity.level()
											.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos().getX()),
									SectionPos
											.blockToSectionCoord(
													entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity))
															.getBlockPos().getZ())))
							&& world.getBiome(new BlockPos(
									entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos()
											.getX(),
									entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos()
											.getY(),
									entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos()
											.getZ()))
									.is(ResourceLocation.parse("backrooms:level_0_the_lobby"))) {
						if (Math.random() <= 0.9) {
							if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall1"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall1"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall2"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall2"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall3"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall3"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall4"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall4"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall5"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall5"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall6"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall6"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall7"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall7"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall8"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall8"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else if (Math.random() <= 0.1) {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall9"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall9"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							} else {
								if (Math.random() <= 0.5) {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall10"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMinBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMinBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMinBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								} else {
									if (world instanceof ServerLevel _serverworld) {
										StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_wall10"));
										if (template != null) {
											template.placeInWorld(
													_serverworld, BlockPos
															.containing(
																	world.getChunk(
																			BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockX(),
																	entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor, world
																			.getChunk(BlockPos.containing(
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getX()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getY()),
																					(entity.level()
																							.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																									ClipContext.Fluid.ANY, entity))
																							.getBlockPos().getZ())))
																			.getPos().getMaxBlockZ()),
													BlockPos.containing(
															world.getChunk(
																	BlockPos.containing(
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getX()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getY()),
																			(entity.level()
																					.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																							ClipContext.Fluid.ANY, entity))
																					.getBlockPos().getZ())))
																	.getPos().getMaxBlockX(),
															entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor,
															world.getChunk(BlockPos.containing(
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getX()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getY()),
																	(entity.level()
																			.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																					entity))
																			.getBlockPos().getZ())))
																	.getPos().getMaxBlockZ()),
													new StructurePlaceSettings().setRotation(Rotation.getRandom(_serverworld.random)).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
										}
									}
								}
							}
						} else {
							if (Math.random() <= 0.33) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_room1"));
									if (template != null) {
										template.placeInWorld(
												_serverworld, BlockPos
														.containing(
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockX(),
																entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																				ClipContext.Fluid.ANY, entity)).getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockZ()),
												BlockPos.containing(
														world.getChunk(
																BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																.getPos().getMinBlockX(),
														entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
														world.getChunk(BlockPos.containing(
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getX()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getY()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getZ())))
																.getPos().getMinBlockZ()),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_on")), SoundSource.AMBIENT, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_on")), SoundSource.AMBIENT, 1, 1, false);
									}
								}
							} else if (Math.random() <= 0.33) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_room2"));
									if (template != null) {
										template.placeInWorld(
												_serverworld, BlockPos
														.containing(
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockX(),
																entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																				ClipContext.Fluid.ANY, entity)).getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockZ()),
												BlockPos.containing(
														world.getChunk(
																BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																.getPos().getMinBlockX(),
														entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
														world.getChunk(BlockPos.containing(
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getX()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getY()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getZ())))
																.getPos().getMinBlockZ()),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_on")), SoundSource.AMBIENT, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_on")), SoundSource.AMBIENT, 1, 1, false);
									}
								}
							} else if (Math.random() <= 0.33) {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_room3"));
									if (template != null) {
										template.placeInWorld(
												_serverworld, BlockPos
														.containing(
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockX(),
																entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																				ClipContext.Fluid.ANY, entity)).getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockZ()),
												BlockPos.containing(
														world.getChunk(
																BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																.getPos().getMinBlockX(),
														entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
														world.getChunk(BlockPos.containing(
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getX()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getY()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getZ())))
																.getPos().getMinBlockZ()),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_on")), SoundSource.AMBIENT, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_on")), SoundSource.AMBIENT, 1, 1, false);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverworld) {
									StructureTemplate template = _serverworld.getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("backrooms", "level0_room4"));
									if (template != null) {
										template.placeInWorld(
												_serverworld, BlockPos
														.containing(
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockX(),
																entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
																world.getChunk(BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL,
																				ClipContext.Fluid.ANY, entity)).getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																		.getPos().getMinBlockZ()),
												BlockPos.containing(
														world.getChunk(
																BlockPos.containing(
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getX()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getY()),
																		(entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																						entity))
																				.getBlockPos().getZ())))
																.getPos().getMinBlockX(),
														entity.getData(BackroomsModVariables.PLAYER_VARIABLES).Level0PlayerCurrentFloor - 2,
														world.getChunk(BlockPos.containing(
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getX()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getY()),
																(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(distance)), ClipContext.Block.VISUAL, ClipContext.Fluid.ANY,
																				entity))
																		.getBlockPos().getZ())))
																.getPos().getMinBlockZ()),
												new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
									}
								}
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_off")), SoundSource.AMBIENT, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("backrooms:backrooms.ambient.industrial_lights_off")), SoundSource.AMBIENT, 1, 1, false);
									}
								}
							}
						}
					}
				} else {
					BackroomsModVariables.WorldVariables.get(world).Level0MovingWallsTimer = BackroomsModVariables.WorldVariables.get(world).Level0MovingWallsTimer - 1;
					BackroomsModVariables.WorldVariables.get(world).markSyncDirty();
				}
			}
		}
	}

	private static GameType getEntityGameType(Entity entity) {
		if (entity instanceof ServerPlayer serverPlayer) {
			return serverPlayer.gameMode.getGameModeForPlayer();
		} else if (entity instanceof Player player && player.level().isClientSide()) {
			PlayerInfo playerInfo = Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId());
			if (playerInfo != null)
				return playerInfo.getGameMode();
		}
		return null;
	}
}