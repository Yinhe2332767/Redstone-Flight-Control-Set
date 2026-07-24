package com.yinhe233.redstoneflightcontrolset.network;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;

import io.netty.buffer.ByteBuf;
// import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record RequestPayload(int a) implements CustomPacketPayload{

    public static final CustomPacketPayload.Type<RequestPayload> TYPE =
        new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(RedstoneFlightControlSet.MOD_ID, "req"));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
    public static final StreamCodec<ByteBuf, RequestPayload> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        RequestPayload::a, 
        RequestPayload::new
    );
}
