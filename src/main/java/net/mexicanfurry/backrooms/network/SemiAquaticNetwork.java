// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Mob;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;

@SuppressWarnings("removal")
@EventBusSubscriber(modid = "backrooms", bus = EventBusSubscriber.Bus.MOD)
public final class SemiAquaticNetwork {
	public record Payload(long uuidMost, long uuidLeast, boolean active, boolean tilt) implements CustomPacketPayload {
		public static final Type<Payload> TYPE = new Type<>(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("backrooms", "semi_aquatic_state"));
		public static final StreamCodec<RegistryFriendlyByteBuf, Payload> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.VAR_LONG, Payload::uuidMost, ByteBufCodecs.VAR_LONG, Payload::uuidLeast, ByteBufCodecs.BOOL, Payload::active,
				ByteBufCodecs.BOOL, Payload::tilt, Payload::new);

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	private SemiAquaticNetwork() {
	}

	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playToClient(Payload.TYPE, Payload.STREAM_CODEC,
				(payload, context) -> context.enqueueWork(() -> net.mexicanfurry.backrooms.client.SemiAquaticClientState.apply(payload.uuidMost(), payload.uuidLeast(), payload.active(), payload.tilt())));
	}

	public static void sendToTracking(Mob mob, boolean active, boolean tilt) {
		if (mob == null || mob.level().isClientSide())
			return;
		PacketDistributor.sendToPlayersTrackingEntity(mob, payload(mob, active, tilt));
	}

	public static void sendToPlayer(ServerPlayer player, Mob mob, boolean active, boolean tilt) {
		if (player == null || mob == null)
			return;
		PacketDistributor.sendToPlayer(player, payload(mob, active, tilt));
	}

	private static Payload payload(Mob mob, boolean active, boolean tilt) {
		return new Payload(mob.getUUID().getMostSignificantBits(), mob.getUUID().getLeastSignificantBits(), active, tilt);
	}
}