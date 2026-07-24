package com.yinhe233.redstoneflightcontrolset.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;

public record TwoWayPayload(short[] data) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<TwoWayPayload> TYPE =
        new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(RedstoneFlightControlSet.MOD_ID, "two_way"));

    // 修正：手动构建 short[] 的 StreamCodec
    public static final StreamCodec<FriendlyByteBuf, TwoWayPayload> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public @NotNull TwoWayPayload decode(FriendlyByteBuf buf) {
            short length = buf.readShort();
            short[] array = new short[length];
            for (short i = 0; i < length; i++) {
                array[i] = buf.readShort();
            }
            return new TwoWayPayload(array);
        }

        @Override
        public void encode(FriendlyByteBuf buf, TwoWayPayload payload) {
            short[] array = payload.data();
            buf.writeShort(array.length);
            for (short value : array) {
                buf.writeShort(value);
            }
        }
    };

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}