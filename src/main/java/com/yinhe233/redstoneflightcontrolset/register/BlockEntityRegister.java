package com.yinhe233.redstoneflightcontrolset.register;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.block_entity.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockEntityRegister {
        public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
                DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, RedstoneFlightControlSet.MOD_ID);
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AddMinuserBlockEntity>> ADD_MINUSER_BE =
                        BLOCK_ENTITIES.register("add_minuser_be", () ->
                                BlockEntityType.Builder.of(
                                        AddMinuserBlockEntity::new,
                                        BlockRegister.ADD_MINUSER.get()
                                ).build(null)
                        );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AnalogMetBlockEntity>> ANALOG_MET_BE =
                BLOCK_ENTITIES.register("analog_met_be", () ->
                        BlockEntityType.Builder.of(
                                AnalogMetBlockEntity::new,
                                BlockRegister.ANALOG_MET.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BirderBlockEntity>> BIRDER_BE =
                BLOCK_ENTITIES.register("birder_be", () ->
                        BlockEntityType.Builder.of(
                                BirderBlockEntity::new,
                                BlockRegister.BIRDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrossBirderBlockEntity>> CROSS_BIRDER_BE =
                BLOCK_ENTITIES.register("cross_birder_be", () ->
                        BlockEntityType.Builder.of(
                                CrossBirderBlockEntity::new,
                                BlockRegister.CROSS_BIRDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SBirderBlockEntity>> SBIRDER_BE =
                BLOCK_ENTITIES.register("sbirder_be", () ->
                        BlockEntityType.Builder.of(
                                SBirderBlockEntity::new,
                                BlockRegister.SBIRDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CommonShiftPairedOutputBlockEntity>> COMM_SHIFT_PAIRED_OUTPUT_BE =
                BLOCK_ENTITIES.register("comm_shift_paired_output", () ->
                        BlockEntityType.Builder.of(
                                CommonShiftPairedOutputBlockEntity::new,
                                BlockRegister.COMM_SHIFT_PAIRED_OUTPUT.get()
                        ).build(null)
                );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrossPIDerBlockEntity>> CROSS_PIDER_BE =
                BLOCK_ENTITIES.register("cross_pider_be", () ->
                        BlockEntityType.Builder.of(
                                CrossPIDerBlockEntity::new,
                                BlockRegister.CROSS_PIDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DifferShiftPairedOutputBlockEntity>> DIFF_SHIFT_PAIRED_OUTPUT_BE =
                BLOCK_ENTITIES.register("diff_shift_paired_output", () ->
                        BlockEntityType.Builder.of(
                                DifferShiftPairedOutputBlockEntity::new,
                                BlockRegister.DIFF_SHIFT_PAIRED_OUTPUT.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FourAdderBlockEntity>> FOUR_ADDER_BE =
                BLOCK_ENTITIES.register("four_adder_be", () ->
                        BlockEntityType.Builder.of(
                                FourAdderBlockEntity::new,
                                BlockRegister.FOUR_ADDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FourMinuserBlockEntity>> FOUR_MINUSER_BE =
                BLOCK_ENTITIES.register("four_minuser_be", () ->
                        BlockEntityType.Builder.of(
                                FourMinuserBlockEntity::new,
                                BlockRegister.FOUR_MINUSER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HalfAddMinuserBlockEntity>> HALF_ADD_MINUSER_BE =
                BLOCK_ENTITIES.register("half_add_minuser_be", () ->
                        BlockEntityType.Builder.of(
                                HalfAddMinuserBlockEntity::new,
                                BlockRegister.HALF_ADD_MINUSER.get()
                        ).build(null)
                );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HalfAdderBlockEntity>> HALF_ADDER_BE =
                BLOCK_ENTITIES.register("half_adder_be", () ->
                        BlockEntityType.Builder.of(
                                HalfAdderBlockEntity::new,
                                BlockRegister.HALF_ADDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HalfMinuserBlockEntity>> HALF_MINUSER_BE =
                BLOCK_ENTITIES.register("half_minuser_be", () ->
                        BlockEntityType.Builder.of(
                                HalfMinuserBlockEntity::new,
                                BlockRegister.HALF_MINUSER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HOLCBlockEntity>> HOLC_BE =
                BLOCK_ENTITIES.register("holc_be", () ->
                        BlockEntityType.Builder.of(
                                HOLCBlockEntity::new,
                                BlockRegister.HOLC.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MixerBlockEntity>> MIXER_BE =
                BLOCK_ENTITIES.register("mixer_be", () ->
                        BlockEntityType.Builder.of(
                                MixerBlockEntity::new,
                                BlockRegister.MIXER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SMixerBlockEntity>> SMIXER_BE =
                BLOCK_ENTITIES.register("smixer_be", () ->
                        BlockEntityType.Builder.of(
                                SMixerBlockEntity::new,
                                BlockRegister.SMIXER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MOSFETBlockEntity>> MOSFET_BE =
                BLOCK_ENTITIES.register("mosfet_be", () ->
                        BlockEntityType.Builder.of(
                                MOSFETBlockEntity::new,
                                BlockRegister.MOSFET.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MOSFETLBlockEntity>> MOSFETL_BE =
                BLOCK_ENTITIES.register("mosfetl_be", () ->
                        BlockEntityType.Builder.of(
                                MOSFETLBlockEntity::new,
                                BlockRegister.MOSFETL.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MOSFETRBlockEntity>> MOSFETR_BE =
                BLOCK_ENTITIES.register("mosfetr_be", () ->
                        BlockEntityType.Builder.of(
                                MOSFETRBlockEntity::new,
                                BlockRegister.MOSFETR.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MOSFETDBlockEntity>> MOSFETD_BE =
                BLOCK_ENTITIES.register("mosfetd_be", () ->
                        BlockEntityType.Builder.of(
                                MOSFETDBlockEntity::new,
                                BlockRegister.MOSFETD.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OscillationDetectorBlockEntity>> OSCI_DETECTOR_BE =
                BLOCK_ENTITIES.register("osci_detector_be", () ->
                        BlockEntityType.Builder.of(
                                OscillationDetectorBlockEntity::new,
                                BlockRegister.OSCI_DETECTOR.get()
                        ).build(null)
                );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PWMerBlockEntity>> PWMER_BE =
                BLOCK_ENTITIES.register("pwmer", () ->
                        BlockEntityType.Builder.of(
                                PWMerBlockEntity::new,
                                BlockRegister.PWMER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PIDerBlockEntity>> PIDER_BE =
                BLOCK_ENTITIES.register("pider", () ->
                        BlockEntityType.Builder.of(
                                PIDerBlockEntity::new,
                                BlockRegister.PIDER.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PairedInputBlockEntity>> PAIRED_INPUT_BE =
                BLOCK_ENTITIES.register("paired_input", () ->
                        BlockEntityType.Builder.of(
                                PairedInputBlockEntity::new,
                                BlockRegister.PAIRED_INPUT.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PairedOutputBlockEntity>> PAIRED_OUTPUT_BE =
                BLOCK_ENTITIES.register("paired_output", () ->
                        BlockEntityType.Builder.of(
                                PairedOutputBlockEntity::new,
                                BlockRegister.PAIRED_OUTPUT.get()
                        ).build(null)
                );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<QuadDecoderBlockEntity>> QUAD_DECODER_BE =
                        BLOCK_ENTITIES.register("quad_decoder_be", () ->
                                BlockEntityType.Builder.of(
                                        QuadDecoderBlockEntity::new,
                                        BlockRegister.QUAD_DECODER.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SignalDiffuserBlockEntity>> SIGNAL_DIFFUSER_BE =
                        BLOCK_ENTITIES.register("signal_diffuser_be", () ->
                                BlockEntityType.Builder.of(
                                        SignalDiffuserBlockEntity::new,
                                        BlockRegister.SIGNAL_DIFFUSER.get()
                                ).build(null)
                        );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SignalPasserBlockEntity>> SIGNAL_PASSER_BE =
                        BLOCK_ENTITIES.register("signal_passer_be", () ->
                                BlockEntityType.Builder.of(
                                        SignalPasserBlockEntity::new,
                                        BlockRegister.SIGNAL_PASSER.get()
                                ).build(null)
                        );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SinerBlockEntity>> SINER_BE =
                        BLOCK_ENTITIES.register("siner_be", () ->
                                BlockEntityType.Builder.of(
                                        SinerBlockEntity::new,
                                        BlockRegister.SINER.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SinerMirroredBlockEntity>> SINER_MIRRORED_BE =
                        BLOCK_ENTITIES.register("siner_mirrored_be", () ->
                                BlockEntityType.Builder.of(
                                        SinerMirroredBlockEntity::new,
                                        BlockRegister.SINER_MIRRORED.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SinerOutBlockEntity>> SINER_OUT_BE =
                        BLOCK_ENTITIES.register("siner_out_be", () ->
                                BlockEntityType.Builder.of(
                                        SinerOutBlockEntity::new,
                                        BlockRegister.SINER_OUT.get()
                                ).build(null)
                        );
        
        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SOutputBlockEntity>> SOUTPUT_BE =
                        BLOCK_ENTITIES.register("soutput_be", () ->
                                BlockEntityType.Builder.of(
                                        SOutputBlockEntity::new,
                                        BlockRegister.SOUTPUT.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SOutputVBlockEntity>> SOUTPUTV_BE =
                        BLOCK_ENTITIES.register("soutputv_be", () ->
                                BlockEntityType.Builder.of(
                                        SOutputVBlockEntity::new,
                                        BlockRegister.SOUTPUTV.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SPairedInputBlockEntity>> SPAIRED_INPUT_BE =
                        BLOCK_ENTITIES.register("spaired_input_be", () ->
                                BlockEntityType.Builder.of(
                                        SPairedInputBlockEntity::new,
                                        BlockRegister.SPAIRED_INPUT.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SCommonInputBlockEntity>> SCOMMON_INPUT_BE =
                        BLOCK_ENTITIES.register("scommon_input_be", () ->
                                BlockEntityType.Builder.of(
                                        SCommonInputBlockEntity::new,
                                        BlockRegister.SCOMMON_INPUT.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SPIDerBlockEntity>> SPIDER_BE =
                        BLOCK_ENTITIES.register("spider_be", () ->
                                BlockEntityType.Builder.of(
                                        SPIDerBlockEntity::new,
                                        BlockRegister.SPIDER.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SQuadDecoderBlockEntity>> SQUAD_DECODER_BE =
                        BLOCK_ENTITIES.register("squad_decoder_be", () ->
                                BlockEntityType.Builder.of(
                                        SQuadDecoderBlockEntity::new,
                                        BlockRegister.SQUAD_DECODER.get()
                                ).build(null)
                        );

        public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SQuadDecoderVBlockEntity>> SQUAD_DECODERV_BE =
                        BLOCK_ENTITIES.register("squad_decoderv_be", () ->
                                BlockEntityType.Builder.of(
                                        SQuadDecoderVBlockEntity::new,
                                        BlockRegister.SQUAD_DECODERV.get()
                                ).build(null)
                        );
}