// package com.yinhe233.redstoneflightcontrolset.block_entity;

// import com.yinhe233.redstoneflightcontrolset.register.BlockEntityRegister;

// import net.minecraft.core.BlockPos;
// import net.minecraft.nbt.CompoundTag;
// import net.minecraft.core.HolderLookup.Provider;
// import net.minecraft.world.level.block.entity.BlockEntityType;
// import net.minecraft.world.level.block.state.BlockState;

// public class AccmulatorBlockEntity extends PairedIOBlockEntity{
//     public AccmulatorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
//         super(type, pos, state); 
//     }

//     public AccmulatorBlockEntity(BlockPos pos, BlockState state) {
//         super(BlockEntityRegister.ACCUMULATOR_BE.get(), pos, state); 
//     }

//     @Override
//     public boolean hasSigChanged(int[] newSigs){
//         if(
//             newSigs[0] != this.outputSignals[0] 
//         ){return true;}
//         return false; 
//     }

//     protected int processHelper(int input, boolean posi){
//         return posi ? (int)Math.signum(input) : (int)Math.signum(-input);
//     }

//     @Override //always back to front
//     public int[] processSignal(int front, int left, int right, int back, int up, int down) {
//         int sum = this.outputSignals[0]; 
//         sum += processHelper(left, this.postives[0]);
//         sum += processHelper(right, this.postives[1]);
//         sum += processHelper(up, this.postives[2]);
//         sum += processHelper(down, this.postives[3]);
//         return new int[] {sum, 0, 0, 0, 0, 0};
//     }

//     @Override
//     public BlockPos[] getOutputPoses() {
//         return new BlockPos[] {this.neighbors[0]};
//     }

//     @Override
//     protected void saveAdditional(CompoundTag tag, Provider registries) {
//         super.saveAdditional(tag, registries);
//         tag.putShort("holc_high", (short)this.high);
//         tag.putShort("holc_low", (short)this.low);
//         tag.putShort("holc_onlvl", (short)this.onLvl);
//     }

//     @Override
//     protected void loadAdditional(CompoundTag tag, Provider registries) {
//         super.loadAdditional(tag, registries);
//         this.high = tag.getShort("holc_high"); 
//         this.low = tag.getShort("holc_low"); 
//         this.onLvl = tag.getShort("holc_onlvl");
//     }
// }
