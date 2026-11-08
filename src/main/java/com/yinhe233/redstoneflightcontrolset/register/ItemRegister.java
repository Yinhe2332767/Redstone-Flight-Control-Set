package com.yinhe233.redstoneflightcontrolset.register;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.item.Plier;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
// import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegister {
        // 物品注册器
        public static final DeferredRegister.Items ITEMS =
                DeferredRegister.createItems(RedstoneFlightControlSet.MOD_ID);

        public static final DeferredHolder<Item, Item> PLIER =
            ITEMS.register("plier",
                    () -> new Plier(Plier.PROPERTIES)
            );

        public static final DeferredItem<BlockItem> ADD_MINUSER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "add_minuser",
                        BlockRegister.ADD_MINUSER
                );

        public static final DeferredItem<BlockItem> ANALOG_MET_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "analog_met",
                        BlockRegister.ANALOG_MET
                );

        public static final DeferredItem<BlockItem> BIRDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "birder",
                        BlockRegister.BIRDER
                );

        public static final DeferredItem<BlockItem> CROSS_BIRDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "cross_birder",
                        BlockRegister.CROSS_BIRDER
                );

        public static final DeferredItem<BlockItem> SBIRDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "sbirder",
                        BlockRegister.SBIRDER
                );

        public static final DeferredItem<BlockItem> COMM_SHIFT_PAIRED_OUTPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "comm_shift_paired_output",
                        BlockRegister.COMM_SHIFT_PAIRED_OUTPUT
                );
        
        public static final DeferredItem<BlockItem> CROSS_PIDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "cross_pider",
                        BlockRegister.CROSS_PIDER
                );

        public static final DeferredItem<BlockItem> DIFF_SHIFT_PAIRED_OUTPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "diff_shift_paired_output",
                        BlockRegister.DIFF_SHIFT_PAIRED_OUTPUT
                );
        
        public static final DeferredItem<BlockItem> FOUR_ADDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "four_adder",
                        BlockRegister.FOUR_ADDER
                );

        public static final DeferredItem<BlockItem> FOUR_MINUSER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "four_minuser",
                        BlockRegister.FOUR_MINUSER
                );

        public static final DeferredItem<BlockItem> HALF_ADD_MINUSER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "half_add_minuser",
                        BlockRegister.HALF_ADD_MINUSER
                );
        
        public static final DeferredItem<BlockItem> HALF_ADDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "half_adder",
                        BlockRegister.HALF_ADDER
                );
        
        public static final DeferredItem<BlockItem> HALF_MINUSER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "half_minuser",
                        BlockRegister.HALF_MINUSER
                );

        public static final DeferredItem<BlockItem> HOLC_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "holc",
                        BlockRegister.HOLC
                );

        public static final DeferredItem<BlockItem> MIXER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "mixer",
                        BlockRegister.MIXER
                );

        public static final DeferredItem<BlockItem> SMIXER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "smixer",
                        BlockRegister.SMIXER
                );

        public static final DeferredItem<BlockItem> MOSFET_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "mosfet",
                        BlockRegister.MOSFET
                );

        public static final DeferredItem<BlockItem> MOSFETL_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "mosfetl",
                        BlockRegister.MOSFETL
                );

        public static final DeferredItem<BlockItem> MOSFETR_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "mosfetr",
                        BlockRegister.MOSFETR
                );

        public static final DeferredItem<BlockItem> MOSFETD_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "mosfetd",
                        BlockRegister.MOSFETD
                );

        public static final DeferredItem<BlockItem> OSCI_DETECTOR_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "osci_detector",
                        BlockRegister.OSCI_DETECTOR
                );

        public static final DeferredItem<BlockItem> PWMER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "pwmer",
                        BlockRegister.PWMER
                );

        public static final DeferredItem<BlockItem> PIDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "pider",
                        BlockRegister.PIDER
                );

        public static final DeferredItem<BlockItem> PAIRED_INPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "paired_input",
                        BlockRegister.PAIRED_INPUT
                );

        public static final DeferredItem<BlockItem> PAIRED_OUTPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "paired_output",
                        BlockRegister.PAIRED_OUTPUT
                );

        public static final DeferredItem<BlockItem> QUAD_DECODER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "quad_decoder",
                        BlockRegister.QUAD_DECODER
                );

        public static final DeferredItem<BlockItem> SIGNAL_DIFFUSER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "signal_diffuser",
                        BlockRegister.SIGNAL_DIFFUSER
                );
        
        public static final DeferredItem<BlockItem> SIGNAL_PASSER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "signal_passer",
                        BlockRegister.SIGNAL_PASSER
                );

        public static final DeferredItem<BlockItem> SINER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "siner",
                        BlockRegister.SINER
                );

        public static final DeferredItem<BlockItem> SINER_MIRRORED_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "siner_mirrored",
                        BlockRegister.SINER_MIRRORED
                );

        public static final DeferredItem<BlockItem> SINER_OUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "siner_out",
                        BlockRegister.SINER_OUT
                );

        public static final DeferredItem<BlockItem> SOUTPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "soutput",
                        BlockRegister.SOUTPUT
                );

        public static final DeferredItem<BlockItem> SOUTPUTV_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "soutputv",
                        BlockRegister.SOUTPUTV
                );

        public static final DeferredItem<BlockItem> SPAIRED_INPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "spaired_input",
                        BlockRegister.SPAIRED_INPUT
                );

        public static final DeferredItem<BlockItem> SCOMMON_INPUT_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "scommon_input",
                        BlockRegister.SCOMMON_INPUT
                );

        public static final DeferredItem<BlockItem> SPIDER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "spider",
                        BlockRegister.SPIDER
                );

        public static final DeferredItem<BlockItem> SQUAD_DECODER_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "squad_decoder",
                        BlockRegister.SQUAD_DECODER
                );

        public static final DeferredItem<BlockItem> SQUAD_DECODERV_ITEM =
                ITEMS.registerSimpleBlockItem(
                        "squad_decoderv",
                        BlockRegister.SQUAD_DECODERV
                );

        // 创造标签（自定义创造物品栏，也可以塞进红石栏）
        // public static CreativeModeTab SIGNAL_TAB;
}