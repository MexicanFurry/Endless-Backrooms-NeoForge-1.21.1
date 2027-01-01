// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;

@SuppressWarnings("removal")
@EventBusSubscriber(modid = "backrooms", bus = EventBusSubscriber.Bus.MOD)
public final class EntityFacingNetwork {
	public record Payload(long most, long least, boolean active, int delay, float power, boolean backward) implements CustomPacketPayload {
		public static final Type<Payload> TYPE = new Type<>(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("backrooms", "entity_facing"));
		public static final StreamCodec<RegistryFriendlyByteBuf, Payload> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.VAR_LONG, Payload::most, ByteBufCodecs.VAR_LONG, Payload::least, ByteBufCodecs.BOOL, Payload::active, ByteBufCodecs.VAR_INT,
				Payload::delay, ByteBufCodecs.FLOAT, Payload::power, ByteBufCodecs.BOOL, Payload::backward, Payload::new);

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	private EntityFacingNetwork() {
	}

	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playToClient(Payload.TYPE, Payload.STREAM_CODEC,
				(payload, context) -> context.enqueueWork(() -> net.mexicanfurry.backrooms.client.EntityFacingClientState.apply(payload.most(), payload.least(), payload.active(), payload.delay(), payload.power(), payload.backward())));
	}

	public static void sendToTracking(Entity entity, boolean active, int delay, float power, boolean backward) {
		if (entity == null || entity.level().isClientSide())
			return;
		PacketDistributor.sendToPlayersTrackingEntity(entity, payload(entity, active, delay, power, backward));
	}

	public static void sendToPlayer(ServerPlayer player, Entity entity, boolean active, int delay, float power, boolean backward) {
		if (player == null || entity == null)
			return;
		PacketDistributor.sendToPlayer(player, payload(entity, active, delay, power, backward));
	}

	private static Payload payload(Entity entity, boolean active, int delay, float power, boolean backward) {
		return new Payload(entity.getUUID().getMostSignificantBits(), entity.getUUID().getLeastSignificantBits(), active, Math.max(0, Math.min(120, delay)), Math.max(0.0F, Math.min(4.0F, power)), backward);
	}
}