package com.nukateam.tz;

import com.nukateam.tz.database.DatabaseConfig;
import com.nukateam.tz.network.NetworkRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class Tz implements ModInitializer {
    public static final String MODID = "tz";

    @Override
    public void onInitialize() {
        DatabaseConfig.initialize();

        NetworkRegistry.register();

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("message")
                    .executes(context -> {
                        ServerPlayer player = context.getSource().getPlayer();
                        if (player != null) {
                            player.sendSystemMessage(Component.literal("Используйте клиентскую команду для открытия GUI"));
                        }
                        return 1;
                    })
            );
        });

        System.out.println("Мод инициализирован!");
    }
}
