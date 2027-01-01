// Advanced Procedures MCreator Plugin Created by GotorFI
package net.mexicanfurry.backrooms.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.RegistryFriendlyByteBuf;

@SuppressWarnings("removal")
@EventBusSubscriber(modid = "backrooms", bus = EventBusSubscriber.Bus.MOD)
public final class WhiteFlashNetwork {
	public record Payload(int fadeInTicks, int holdTicks, int fadeOutTicks, float strength) implements CustomPacketPayload {
		public static final Type<Payload> TYPE = new Type<>(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("backrooms", "white_flash"));
		public static final StreamCodec<RegistryFriendlyByteBuf, Payload> STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.VAR_INT, Payload::fadeInTicks, ByteBufCodecs.VAR_INT, Payload::holdTicks, ByteBufCodecs.VAR_INT, Payload::fadeOutTicks,
				ByteBufCodecs.FLOAT, Payload::strength, Payload::new);

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	private WhiteFlashNetwork() {
	}

	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		event.registrar("1").playToClient(Payload.TYPE, Payload.STREAM_CODEC,
				(payload, context) -> context.enqueueWork(() -> net.mexicanfurry.backrooms.client.WhiteFlashClient.trigger(payload.fadeInTicks(), payload.holdTicks(), payload.fadeOutTicks(), payload.strength())));
	}

	public static void send(ServerPlayer player, int fadeInTicks, int holdTicks, int fadeOutTicks, float strength) {
		if (player == null)
			return;
		int fadeIn = Math.max(0, Math.min(100, fadeInTicks));
		int hold = Math.max(0, Math.min(600, holdTicks));
		int fadeOut = Math.max(0, Math.min(100, fadeOutTicks));
		float alpha = Float.isFinite(strength) ? Math.max(0.0F, Math.min(1.0F, strength)) : 0.0F;
		if (fadeIn + hold + fadeOut == 0 || alpha <= 0.0F)
			return;
		PacketDistributor.sendToPlayer(player, new Payload(fadeIn, hold, fadeOut, alpha));
	}
}