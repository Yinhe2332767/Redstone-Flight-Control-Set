package com.yinhe233.redstoneflightcontrolset.register;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.block.*;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegister {

        public static final DeferredRegister.Blocks BLOCKS =
                DeferredRegister.createBlocks(RedstoneFlightControlSet.MOD_ID);
        
        public static final DeferredBlock<AddMinuserBlock> ADD_MINUSER =
                BLOCKS.register("add_minuser", () -> new AddMinuserBlock(AddMinuserBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<AnalogMetBlock> ANALOG_MET =
                BLOCKS.register("analog_met", () -> new AnalogMetBlock(AnalogMetBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<BirderBlock> BIRDER =
                BLOCKS.register("birder", () -> new BirderBlock(BirderBlock.BLOCK_PROPERTIES));
        
        public static final DeferredBlock<CrossBirderBlock> CROSS_BIRDER =
                BLOCKS.register("cross_birder", () -> new CrossBirderBlock(CrossBirderBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<SBirderBlock> SBIRDER =
                BLOCKS.register("sbirder", () -> new SBirderBlock(SBirderBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<CommonShiftPairedOutput> COMM_SHIFT_PAIRED_OUTPUT =
                BLOCKS.register("comm_shift_paired_output", () -> new CommonShiftPairedOutput(CommonShiftPairedOutput.BLOCK_PROPERTIES));

        public static final DeferredBlock<CrossPIDerBlock> CROSS_PIDER =
                BLOCKS.register("cross_pider", () -> new CrossPIDerBlock(CrossPIDerBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<DifferShiftPairedOutput> DIFF_SHIFT_PAIRED_OUTPUT =
                BLOCKS.register("diff_shift_paired_output", () -> new DifferShiftPairedOutput(DifferShiftPairedOutput.BLOCK_PROPERTIES));

        public static final DeferredBlock<FourAdderBlock> FOUR_ADDER =
                BLOCKS.register("four_adder", () -> new FourAdderBlock(FourAdderBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<FourMinuserBlock> FOUR_MINUSER =
                BLOCKS.register("four_minuser", () -> new FourMinuserBlock(FourMinuserBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<HalfAddMinuserBlock> HALF_ADD_MINUSER =
                BLOCKS.register("half_add_minuser", () -> new HalfAddMinuserBlock(HalfAddMinuserBlock.BLOCK_PROPERTIES));
        
        public static final DeferredBlock<HalfAdderBlock> HALF_ADDER =
                BLOCKS.register("half_adder", () -> new HalfAdderBlock(HalfAdderBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<HalfMinuserBlock> HALF_MINUSER =
                BLOCKS.register("half_minuser", () -> new HalfMinuserBlock(HalfMinuserBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<HOLCBlock> HOLC =
                BLOCKS.register("holc", () -> new HOLCBlock(HOLCBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<MixerBlock> MIXER =
                BLOCKS.register("mixer", () -> new MixerBlock(MixerBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<MixerBlock> SMIXER =
                BLOCKS.register("smixer", () -> new SMixerBlock(SMixerBlock.BLOCK_PROPERTIES));
        
        public static final DeferredBlock<MOSFETBlock> MOSFET =
                BLOCKS.register("mosfet", () -> new MOSFETBlock(MOSFETBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<MOSFETLBlock> MOSFETL =
                BLOCKS.register("mosfetl", () -> new MOSFETLBlock(MOSFETLBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<MOSFETRBlock> MOSFETR =
                BLOCKS.register("mosfetr", () -> new MOSFETRBlock(MOSFETRBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<MOSFETDBlock> MOSFETD =
                BLOCKS.register("mosfetd", () -> new MOSFETDBlock(MOSFETDBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<OscillationDetectorBlock> OSCI_DETECTOR =
                BLOCKS.register("osci_detector", () -> new OscillationDetectorBlock(OscillationDetectorBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<PWMerBlock> PWMER =
                BLOCKS.register("pwmer", () -> new PWMerBlock(PWMerBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<PIDerBlock> PIDER =
                BLOCKS.register("pider", () -> new PIDerBlock(PIDerBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<PairedInputBlock> PAIRED_INPUT =
                BLOCKS.register("paired_input", () -> new PairedInputBlock(PairedInputBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<PairedOutputBlock> PAIRED_OUTPUT =
                BLOCKS.register("paired_output", () -> new PairedOutputBlock(PairedOutputBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<QuadDecoderBlock> QUAD_DECODER =
                BLOCKS.register("quad_decoder", () -> new QuadDecoderBlock(QuadDecoderBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<SignalDiffuserBlock> SIGNAL_DIFFUSER =
                BLOCKS.register("signal_diffuser", () -> new SignalDiffuserBlock(SignalDiffuserBlock.BLOCK_PROPERTIES));    
        
        public static final DeferredBlock<SignalPasserBlock> SIGNAL_PASSER =
                BLOCKS.register("signal_passer", () -> new SignalPasserBlock(SignalPasserBlock.BLOCK_PROPERTIES));    
                
        public static final DeferredBlock<SinerBlock> SINER =
                BLOCKS.register("siner", () -> new SinerBlock(SinerBlock.BLOCK_PROPERTIES));    

        public static final DeferredBlock<SinerMirroredBlock> SINER_MIRRORED =
                BLOCKS.register("siner_mirrored", () -> new SinerMirroredBlock(SinerMirroredBlock.BLOCK_PROPERTIES));    

        public static final DeferredBlock<SinerOutBlock> SINER_OUT =
                BLOCKS.register("siner_out", () -> new SinerOutBlock(SinerOutBlock.BLOCK_PROPERTIES));    

        public static final DeferredBlock<SOutputBlock> SOUTPUT =
                BLOCKS.register("soutput", () -> new SOutputBlock(SOutputBlock.BLOCK_PROPERTIES));    
        
        public static final DeferredBlock<SOutputVBlock> SOUTPUTV =
                BLOCKS.register("soutputv", () -> new SOutputVBlock(SOutputVBlock.BLOCK_PROPERTIES));    

        public static final DeferredBlock<SPairedInputBlock> SPAIRED_INPUT =
                BLOCKS.register("spaired_input", () -> new SPairedInputBlock(SPairedInputBlock.BLOCK_PROPERTIES)); 
                
        public static final DeferredBlock<SCommonInputBlock> SCOMMON_INPUT =
                BLOCKS.register("scommon_input", () -> new SCommonInputBlock(SCommonInputBlock.BLOCK_PROPERTIES));

        public static final DeferredBlock<SPIDerBlock> SPIDER =
                BLOCKS.register("spider", () -> new SPIDerBlock(SPIDerBlock.BLOCK_PROPERTIES));    
                
        public static final DeferredBlock<SQuadDecoderBlock> SQUAD_DECODER =
                BLOCKS.register("squad_decoder", () -> new SQuadDecoderBlock(SQuadDecoderBlock.BLOCK_PROPERTIES));    

        public static final DeferredBlock<SQuadDecoderVBlock> SQUAD_DECODERV =
                BLOCKS.register("squad_decoderv", () -> new SQuadDecoderVBlock(SQuadDecoderVBlock.BLOCK_PROPERTIES));   
}