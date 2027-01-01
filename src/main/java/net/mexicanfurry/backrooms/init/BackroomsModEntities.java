/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mexicanfurry.backrooms.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mexicanfurry.backrooms.entity.YellowSmilerRepellentEntityEntity;
import net.mexicanfurry.backrooms.entity.HazardousWasteEntityEntity;
import net.mexicanfurry.backrooms.entity.GreenSmilerRepellentEntityEntity;
import net.mexicanfurry.backrooms.entity.BlueSmilerRepellentEntityEntity;
import net.mexicanfurry.backrooms.entity.BitingBulletsEntityEntity;
import net.mexicanfurry.backrooms.BackroomsMod;

public class BackroomsModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, BackroomsMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<HazardousWasteEntityEntity>> HAZARDOUS_WASTE_ENTITY = register("hazardous_waste_entity",
			EntityType.Builder.<HazardousWasteEntityEntity>of(HazardousWasteEntityEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<BitingBulletsEntityEntity>> BITING_BULLETS_ENTITY = register("biting_bullets_entity",
			EntityType.Builder.<BitingBulletsEntityEntity>of(BitingBulletsEntityEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<BlueSmilerRepellentEntityEntity>> BLUE_SMILER_REPELLENT_ENTITY = register("blue_smiler_repellent_entity",
			EntityType.Builder.<BlueSmilerRepellentEntityEntity>of(BlueSmilerRepellentEntityEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<YellowSmilerRepellentEntityEntity>> YELLOW_SMILER_REPELLENT_ENTITY = register("yellow_smiler_repellent_entity",
			EntityType.Builder.<YellowSmilerRepellentEntityEntity>of(YellowSmilerRepellentEntityEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<GreenSmilerRepellentEntityEntity>> GREEN_SMILER_REPELLENT_ENTITY = register("green_smiler_repellent_entity",
			EntityType.Builder.<GreenSmilerRepellentEntityEntity>of(GreenSmilerRepellentEntityEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}
}