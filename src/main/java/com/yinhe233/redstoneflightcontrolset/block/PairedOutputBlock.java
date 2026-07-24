package com.yinhe233.redstoneflightcontrolset.block;

import java.util.ArrayList;
import java.util.List;

import com.yinhe233.redstoneflightcontrolset.block_entity.PairedOutputBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams.Builder;

public class PairedOutputBlock extends SignalFullBlock{
    public PairedOutputBlock(Properties props){
        super(props);
    }

    @Override
    public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PairedOutputBlockEntity(pos, state);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, Builder params) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(ItemRegister.PAIRED_OUTPUT_ITEM.get()));
        return drops;
    }
  
}
