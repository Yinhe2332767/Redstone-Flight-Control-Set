package com.yinhe233.redstoneflightcontrolset.block;

import java.util.ArrayList;
import java.util.List;

import com.yinhe233.redstoneflightcontrolset.block_entity.SPIDerBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class SPIDerBlock extends PIDerBlock{
    
    public SPIDerBlock(Properties props) {
        super(props);
    }

    @Override
    public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SPIDerBlockEntity(pos, state);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, net.minecraft.world.level.storage.loot.LootParams.Builder params) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(ItemRegister.SPIDER_ITEM.get()));
        return drops;
    }
}
