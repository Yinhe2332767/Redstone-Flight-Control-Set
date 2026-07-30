// package com.yinhe233.redstoneflightcontrolset.block;

// import java.util.ArrayList;
// import java.util.List;

// import com.yinhe233.redstoneflightcontrolset.block_entity.AddMinuserBlockEntity;
// import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
// import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

// import net.minecraft.core.BlockPos;
// import net.minecraft.world.item.ItemStack;
// import net.minecraft.world.level.block.state.BlockState;
// import net.minecraft.world.level.storage.loot.LootParams.Builder;

// public class AccumulatorBlock extends SignalFullBlock{
//     public AccumulatorBlock(Properties properties) {
//         super(properties);
//     }

//     @Override
//     public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
//         return new AccumulatorBlockEntity(pos, state);
//     }

//     @Override
//     public List<ItemStack> getDrops(BlockState state, Builder params) {
//         List<ItemStack> drops = new ArrayList<>();
//         drops.add(new ItemStack(ItemRegister.ACCUMULATOR_ITEM.get()));
//         return drops;
//     }
// }
