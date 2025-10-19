package com.nukateam.tz.client;

import com.nukateam.proto.MessageOuterClass;
import com.nukateam.tz.network.MessagePayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class MessageScreen extends Screen {
    private EditBox textField;

    public MessageScreen() {
        super(Component.literal("Отправить сообщение"));
    }

    @Override
    protected void init() {
        super.init();

        this.textField = new EditBox(
                this.font,
                this.width / 2 - 100,
                this.height / 2 - 20,
                200, 20,
                Component.literal("Введите сообщение")
        );
        this.textField.setMaxLength(256);
        this.addRenderableWidget(this.textField);
        this.setInitialFocus(this.textField);

        this.addRenderableWidget(Button.builder(
                Component.literal("Отправить"),
                button -> this.sendMessage()
        ).pos(
                this.width / 2 - 100,
                this.height / 2 + 10
        ).size(200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Отмена"),
                button -> this.onClose()
        ).pos(
                this.width / 2 - 100,
                this.height / 2 + 40
        ).size(200, 20).build());
    }

    private void sendMessage() {
        String messageText = this.textField.getValue().trim();
        if (!messageText.isEmpty() && this.minecraft != null && this.minecraft.player != null) {
            try {
                MessageOuterClass.Message message = MessageOuterClass.Message.newBuilder()
                        .setText(messageText)
                        .build();

                MessagePayload payload = new MessagePayload(message.toByteArray());
                ClientPlayNetworking.send(payload);

                System.out.println("Сообщение отправлено: " + messageText);

            } catch (Exception e) {
                System.err.println("Ошибка отправки сообщения: " + e.getMessage());
            }

            this.minecraft.setScreen(null);
        }
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics);

        guiGraphics.drawCenteredString(this.font, this.title,
                this.width / 2, this.height / 2 - 50, 0xFFFFFF);

        this.textField.render(guiGraphics, mouseX, mouseY, partialTick);

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    public void renderTransparentBackground(GuiGraphics guiGraphics) {
        guiGraphics.fillGradient(0, 0, this.width, this.height, 0xC0101010, 0xD0101010);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null) {
            this.minecraft.setScreen(null);
        }
    }
}