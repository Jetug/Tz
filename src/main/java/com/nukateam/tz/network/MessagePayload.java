package com.nukateam.tz.network;

import com.nukateam.proto.MessageOuterClass;
import com.nukateam.tz.Tz;
import com.nukateam.tz.database.DatabaseConfig;
import com.nukateam.tz.database.MessageRepository;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import com.google.protobuf.InvalidProtocolBufferException;

public record MessagePayload(byte[] data) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<MessagePayload> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(Tz.MODID, "message"));

    public static final StreamCodec<FriendlyByteBuf, MessagePayload> STREAM_CODEC =
            StreamCodec.ofMember(MessagePayload::write, MessagePayload::new);

    public MessagePayload(FriendlyByteBuf buf) {
        this(buf.readByteArray());
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeByteArray(data);
    }

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(MessagePayload payload, ServerPlayer player) {
        try {
            var message = MessageOuterClass.Message.parseFrom(payload.data());
            MessageRepository repository = new MessageRepository(
                    DatabaseConfig.getEntityManagerFactory()
            );
            repository.saveMessage(player.getUUID(), message.getText());

            System.out.println("Сообщение сохранено: " + message.getText() +
                    " от игрока: " + player.getUUID());

        } catch (InvalidProtocolBufferException e) {
            System.err.println("Ошибка парсинга Protobuf: " + e.getMessage());
        }
    }
}