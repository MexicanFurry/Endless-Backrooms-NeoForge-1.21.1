// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.world;

import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.BlockPos;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class PortalSavedData extends SavedData {
	// SavedData storage is world-global: always namespace the ID by the generated mod ID.
	private static final String DATA_NAME = "backrooms_teleport_block_portals";

	private static final class DirtyPortalMap extends ConcurrentHashMap<TeleportBlockHandler.PortalKey, TeleportBlockHandler.TeleportData> {
		private final PortalSavedData owner;

		DirtyPortalMap(PortalSavedData owner) {
			this.owner = owner;
		}

		private void changed() {
			if (!owner.loading)
				owner.setDirty();
		}

		@Override
		public TeleportBlockHandler.TeleportData put(TeleportBlockHandler.PortalKey key, TeleportBlockHandler.TeleportData value) {
			TeleportBlockHandler.TeleportData old = super.put(key, value);
			if (!java.util.Objects.equals(old, value))
				changed();
			return old;
		}

		@Override
		public void putAll(Map<? extends TeleportBlockHandler.PortalKey, ? extends TeleportBlockHandler.TeleportData> values) {
			boolean differs = false;
			for (Map.Entry<? extends TeleportBlockHandler.PortalKey, ? extends TeleportBlockHandler.TeleportData> entry : values.entrySet()) {
				TeleportBlockHandler.TeleportData old = super.put(entry.getKey(), entry.getValue());
				if (!java.util.Objects.equals(old, entry.getValue())) {
					differs = true;
				}
			}
			if (differs)
				changed();
		}

		@Override
		public TeleportBlockHandler.TeleportData remove(Object key) {
			TeleportBlockHandler.TeleportData old = super.remove(key);
			if (old != null)
				changed();
			return old;
		}

		@Override
		public boolean remove(Object key, Object value) {
			boolean removed = super.remove(key, value);
			if (removed)
				changed();
			return removed;
		}

		@Override
		public void clear() {
			if (!isEmpty()) {
				super.clear();
				changed();
			}
		}

		@Override
		public TeleportBlockHandler.TeleportData putIfAbsent(TeleportBlockHandler.PortalKey key, TeleportBlockHandler.TeleportData value) {
			TeleportBlockHandler.TeleportData old = super.putIfAbsent(key, value);
			if (old == null)
				changed();
			return old;
		}

		@Override
		public boolean replace(TeleportBlockHandler.PortalKey key, TeleportBlockHandler.TeleportData oldValue, TeleportBlockHandler.TeleportData newValue) {
			boolean replaced = super.replace(key, oldValue, newValue);
			if (replaced && !java.util.Objects.equals(oldValue, newValue)) {
				changed();
			}
			return replaced;
		}

		@Override
		public TeleportBlockHandler.TeleportData replace(TeleportBlockHandler.PortalKey key, TeleportBlockHandler.TeleportData value) {
			TeleportBlockHandler.TeleportData old = super.replace(key, value);
			if (old != null && !java.util.Objects.equals(old, value)) {
				changed();
			}
			return old;
		}
	}

	private final DirtyPortalMap portals;
	private boolean loading;

	public PortalSavedData() {
		this.portals = new DirtyPortalMap(this);
	}

	public ConcurrentHashMap<TeleportBlockHandler.PortalKey, TeleportBlockHandler.TeleportData> getPortals() {
		return portals;
	}

	public static final SavedData.Factory<PortalSavedData> FACTORY = new SavedData.Factory<>(PortalSavedData::new, PortalSavedData::load, null);

	public static PortalSavedData get(ServerLevel level) {
		ServerLevel overworld = level.getServer().getLevel(Level.OVERWORLD);
		if (overworld == null) {
			overworld = level;
		}
		return overworld.getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);
	}

	public static PortalSavedData load(CompoundTag tag, HolderLookup.Provider provider) {
		PortalSavedData data = new PortalSavedData();
		data.loading = true;
		ListTag list = tag.getList("Portals", Tag.TAG_COMPOUND);
		for (int i = 0; i < list.size(); i++) {
			CompoundTag pTag = list.getCompound(i);
			String dimStr = pTag.getString("Dimension");
			long posLong = pTag.getLong("Pos");
			String targetDimStr = pTag.getString("TargetDimension");
			ResourceKey<Level> dim = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(dimStr.isEmpty() ? "minecraft:overworld" : dimStr));
			BlockPos pos = BlockPos.of(posLong);
			ResourceKey<Level> targetDim = ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse(targetDimStr.isEmpty() ? "minecraft:overworld" : targetDimStr));
			double tx = pTag.getDouble("TargetX");
			double ty = pTag.getDouble("TargetY");
			double tz = pTag.getDouble("TargetZ");
			int ticks = Math.max(1, pTag.getInt("RequiredTicks"));
			int offsetY = pTag.getInt("TriggerOffsetY");
			String entityFilter = (pTag.contains("EntityFilter") ? pTag.getString("EntityFilter") : "ALL");
			String soundStr = pTag.getString("Sound");
			SoundEvent sound = soundStr.isEmpty() ? null : BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse(soundStr));
			String particleStr = pTag.getString("Particle");
			ParticleOptions particle = null;
			if (!particleStr.isEmpty()) {
				ParticleType<?> type = BuiltInRegistries.PARTICLE_TYPE.get(ResourceLocation.parse(particleStr));
				if (type instanceof ParticleOptions options) {
					particle = options;
				}
			}
			TeleportBlockHandler.PortalKey key = new TeleportBlockHandler.PortalKey(dim, pos);
			TeleportBlockHandler.TeleportData value = new TeleportBlockHandler.TeleportData(key, targetDim, tx, ty, tz, sound, particle, ticks, offsetY, entityFilter);
			data.portals.put(key, value);
		}
		data.loading = false;
		return data;
	}

	private CompoundTag saveToTag() {
		CompoundTag tag = new CompoundTag();
		ListTag list = new ListTag();
		for (Map.Entry<TeleportBlockHandler.PortalKey, TeleportBlockHandler.TeleportData> entry : portals.entrySet()) {
			CompoundTag pTag = new CompoundTag();
			pTag.putString("Dimension", entry.getKey().dimension().location().toString());
			pTag.putLong("Pos", entry.getKey().pos().asLong());
			pTag.putString("TargetDimension", entry.getValue().targetDimension().location().toString());
			pTag.putDouble("TargetX", entry.getValue().targetX());
			pTag.putDouble("TargetY", entry.getValue().targetY());
			pTag.putDouble("TargetZ", entry.getValue().targetZ());
			pTag.putInt("RequiredTicks", entry.getValue().requiredTicks());
			pTag.putInt("TriggerOffsetY", entry.getValue().triggerOffsetY());
			pTag.putString("EntityFilter", entry.getValue().entityFilter());
			if (entry.getValue().sound() != null) {
				ResourceLocation soundId = BuiltInRegistries.SOUND_EVENT.getKey(entry.getValue().sound());
				if (soundId != null) {
					pTag.putString("Sound", soundId.toString());
				}
			}
			if (entry.getValue().particle() != null) {
				ResourceLocation particleId = BuiltInRegistries.PARTICLE_TYPE.getKey(entry.getValue().particle().getType());
				if (particleId != null) {
					pTag.putString("Particle", particleId.toString());
				}
			}
			list.add(pTag);
		}
		tag.put("Portals", list);
		return tag;
	}

	@Override
	public CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
		CompoundTag saved = saveToTag();
		tag.merge(saved);
		return tag;
	}
}