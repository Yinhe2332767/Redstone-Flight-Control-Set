package com.yinhe233.redstoneflightcontrolset;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.yinhe233.redstoneflightcontrolset.menu.*;
import com.yinhe233.redstoneflightcontrolset.network.*;
import com.yinhe233.redstoneflightcontrolset.register.*;
import com.yinhe233.redstoneflightcontrolset.screen.*;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.DirectionalPayloadHandler;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(RedstoneFlightControlSet.MOD_ID)
public class RedstoneFlightControlSet {
    public static final String MOD_ID = "redstoneflightcontrolset";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final int S_DIGITS = 5;

    public RedstoneFlightControlSet(IEventBus bus, ModContainer container) {
        BlockRegister.BLOCKS.register(bus);
        BlockEntityRegister.BLOCK_ENTITIES.register(bus);
        ItemRegister.ITEMS.register(bus);
        CreativeTabRegister.CREATIVE_TABS.register(bus);
        MenuRegister.MENUS.register(bus);
        container.registerConfig(ModConfig.Type.COMMON, RSFCConfig.SPEC, "redstoneflightcontrolset.toml");
        
        bus.addListener(this::registerScreens);
        bus.addListener(this::registerPacket);
    }

    public static String trans(String type, String classDotThing){
        return transr(type, classDotThing).getString();
    }
    public static MutableComponent transr(String type, String classDotThing){
        StringBuilder sb = new StringBuilder(); 
        sb.append(type); 
        sb.append(".");
        sb.append(MOD_ID);
        sb.append("."); 
        sb.append(classDotThing);
        return Component.translatable(sb.toString());
    }

    private void registerScreens(RegisterMenuScreensEvent event) {
        event.register(MenuRegister.ANALOG_MET_MENU.get(), AnalogMetScreen::new);
        event.register(MenuRegister.PIDER_MENU.get(), PIDerScreen::new);
        event.register(MenuRegister.OSCI_MENU.get(), OscillationDetectorScreen::new);
        event.register(MenuRegister.HOLC_MENU.get(), HOLCScreen::new);
        event.register(MenuRegister.SINER_MENU.get(), SinerScreen::new);
        event.register(MenuRegister.MIXER_MENU.get(), MixerScreen::new);
        // event.register(MenuRegister.BIRDER_MENU.get(), BirderScreen::new);
    }

    private void registerPacket(final RegisterPayloadHandlersEvent event) {  
        final PayloadRegistrar registrar = event.registrar("1");  
        registrar.playBidirectional(  
            TwoWayPayload.TYPE,  
            TwoWayPayload.STREAM_CODEC,  
            new DirectionalPayloadHandler<>(  
                RedstoneFlightControlSet::handleDataOnClient,  
                RedstoneFlightControlSet::handleDataOnServer  
            )  
        );  
        registrar.playToServer(
            RequestPayload.TYPE, 
            RequestPayload.STREAM_CODEC, 
            new DirectionalPayloadHandler<>(null, RedstoneFlightControlSet::requestServer)
        );
    }

    // 服务端处理器
    public static void handleDataOnServer(TwoWayPayload payload, IPayloadContext context) {
        // 通过 context.player() 获取服务端玩家对象，并在主线程更新数据
        context.enqueueWork(() -> {
            var player = context.player();
            if (player != null && player.containerMenu instanceof BaseMenu menu) {
                // 将数据传递给Menu，由Menu更新BlockEntity
                menu.updateBlockEntityData(payload.data());
            }
        });
    }

    public static void requestServer(RequestPayload req, IPayloadContext context){
        context.enqueueWork(() -> {
            var player = context.player();
            if (player != null && player.containerMenu instanceof BaseMenu menu) {
                menu.sendDataToClient();
            }
        });
    }

    // 客户端处理器
    public static void handleDataOnClient(TwoWayPayload payload, IPayloadContext context) {
        // 在主线程更新客户端数据
        context.enqueueWork(() -> {
            // 从数据包获取数据，更新到对应的BlockEntity或UI
            var player = context.player();
            if (player == null) return;
            if (player.containerMenu instanceof BaseMenu menu) {
                // 将数据传递给Menu，由Menu更新BlockEntity
                menu.clientLoadData(payload.data());
            }
            // debugerFc.ppl("screen",Minecraft.getInstance().screen);
            if (Minecraft.getInstance().screen instanceof BaseScreen sc){
                sc.updateValues(); 
            }
        });
    }

    /** Broadcast to add players in server. server = if(event.getEntity() instanceof ServerPlayer sp) sp.level() */
    public static void sayAtA(MinecraftServer server, String msg) {
        if (server == null || msg == null) return;
        Component say = Component.literal(msg).withStyle(ChatFormatting.RED);
        server.getPlayerList().broadcastSystemMessage(say, false); // false = 聊天栏，true = 动作栏
    }
}
