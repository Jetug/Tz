package com.nukateam.tz.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class NetworkRegistry {
    public static void register() {
        PayloadTypeRegistry.playC2S().register(MessagePayload.TYPE, MessagePayload.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(MessagePayload.TYPE,
                (payload, context) -> {
                    context.server().execute(() -> {
                        MessagePayload.handle(payload, context.player());
                    });
                });
    }
}