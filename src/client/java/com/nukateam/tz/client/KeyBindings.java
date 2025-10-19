package com.nukateam.tz.client;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    private static final String CATEGORY = "key.categories.tz";

    public static final KeyMapping OPEN_MESSAGE_SCREEN = new KeyMapping(
            "key.tz.open_message",
            GLFW.GLFW_KEY_M,
            CATEGORY
    );

    public static void register() {
        KeyBindingHelper.registerKeyBinding(OPEN_MESSAGE_SCREEN);
    }

    public static void checkKeys() {
        if (OPEN_MESSAGE_SCREEN.consumeClick()) {
            Minecraft.getInstance().setScreen(new MessageScreen());
        }
    }
}
