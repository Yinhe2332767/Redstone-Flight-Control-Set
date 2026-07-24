package com.yinhe233.redstoneflightcontrolset;

import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;

@EventBusSubscriber(modid = RedstoneFlightControlSet.MOD_ID, value = Dist.CLIENT) // 只在客户端生效
public class TooltipHandler {
    
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if(stack==null || stack.isEmpty()) return;
        ResourceLocation registryName = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if(registryName == null) return; 
        if(!registryName.getNamespace().equals(RedstoneFlightControlSet.MOD_ID)) return; //Else it'll attempt to add [Shift] block to literally everything

        List<Component> tooltip = event.getToolTip();
        String path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        if (Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("item.redstoneflightcontrolset." + path + ".detail"));
        } else {
            tooltip.add(Component.translatable("item.redstoneflightcontrolset.shiftit"));
        }
    }
}