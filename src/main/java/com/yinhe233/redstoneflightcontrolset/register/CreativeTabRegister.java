package com.yinhe233.redstoneflightcontrolset.register;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreativeTabRegister {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(
            net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB,
            RedstoneFlightControlSet.MOD_ID
    );

    public static final net.neoforged.neoforge.registries.DeferredHolder<CreativeModeTab, CreativeModeTab> CUSTOM_BLOCK_TAB = CREATIVE_TABS.register("custom_block_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(BlockRegister.PIDER.get()))
                    .title(net.minecraft.network.chat.Component.translatable("itemGroup.redstoneflightcontrolset.creative_tab"))
                    .displayItems((params, output) -> {
                        // Add stuff here
                        output.accept(new ItemStack(ItemRegister.PLIER.get()));

                        output.accept(new ItemStack(BlockRegister.ANALOG_MET.get()));
                        output.accept(new ItemStack(BlockRegister.PWMER.get()));
                        output.accept(new ItemStack(BlockRegister.PIDER.get()));
                        output.accept(new ItemStack(BlockRegister.CROSS_PIDER.get()));
                        output.accept(new ItemStack(BlockRegister.SPIDER.get()));
                        output.accept(new ItemStack(BlockRegister.BIRDER.get()));
                        output.accept(new ItemStack(BlockRegister.CROSS_BIRDER.get()));
                        output.accept(new ItemStack(BlockRegister.SBIRDER.get()));
                        output.accept(new ItemStack(BlockRegister.OSCI_DETECTOR.get()));
                        output.accept(new ItemStack(BlockRegister.HOLC.get()));
                        output.accept(new ItemStack(BlockRegister.SINER.get())); 
                        output.accept(new ItemStack(BlockRegister.SINER_MIRRORED.get())); 
                        output.accept(new ItemStack(BlockRegister.MIXER.get()));
                        output.accept(new ItemStack(BlockRegister.SMIXER.get()));
                        
                        output.accept(new ItemStack(BlockRegister.MOSFET.get()));
                        output.accept(new ItemStack(BlockRegister.MOSFETL.get()));
                        output.accept(new ItemStack(BlockRegister.MOSFETR.get()));
                        output.accept(new ItemStack(BlockRegister.MOSFETD.get()));
                        output.accept(new ItemStack(BlockRegister.ADD_MINUSER.get()));
                        output.accept(new ItemStack(BlockRegister.FOUR_ADDER.get()));
                        output.accept(new ItemStack(BlockRegister.FOUR_MINUSER.get()));
                        output.accept(new ItemStack(BlockRegister.HALF_ADD_MINUSER.get()));
                        output.accept(new ItemStack(BlockRegister.HALF_ADDER.get()));
                        output.accept(new ItemStack(BlockRegister.HALF_MINUSER.get()));

                        output.accept(new ItemStack(BlockRegister.PAIRED_INPUT.get()));
                        output.accept(new ItemStack(BlockRegister.PAIRED_OUTPUT.get()));
                        output.accept(new ItemStack(BlockRegister.SPAIRED_INPUT.get()));
                        output.accept(new ItemStack(BlockRegister.SCOMMON_INPUT.get()));
                        output.accept(new ItemStack(BlockRegister.SOUTPUT.get()));
                        output.accept(new ItemStack(BlockRegister.SOUTPUTV.get()));
                        output.accept(new ItemStack(BlockRegister.SQUAD_DECODER.get()));
                        output.accept(new ItemStack(BlockRegister.SQUAD_DECODERV.get()));
                        output.accept(new ItemStack(BlockRegister.COMM_SHIFT_PAIRED_OUTPUT.get()));
                        output.accept(new ItemStack(BlockRegister.DIFF_SHIFT_PAIRED_OUTPUT.get()));
                        output.accept(new ItemStack(BlockRegister.QUAD_DECODER.get()));
                        output.accept(new ItemStack(BlockRegister.SINER_OUT.get())); 

                        output.accept(new ItemStack(BlockRegister.SIGNAL_DIFFUSER.get()));
                        output.accept(new ItemStack(BlockRegister.SIGNAL_PASSER.get()));
                        
                    })
                    .build()
    );
}