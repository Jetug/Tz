package com.nukateam.tz.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class TzClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommandManager.literal("message")
                    .executes(context -> {
                        if (context.getSource().getPlayer() != null) {
                            context.getSource().getPlayer().clientSideCloseContainer();
                            context.getSource().getClient().setScreen(new MessageScreen());
                        }
                        return 1;
                    })
            );
        });


        KeyBindings.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                KeyBindings.checkKeys();
            }
        });
    }
}
