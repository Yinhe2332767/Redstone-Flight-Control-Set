package com.yinhe233.redstoneflightcontrolset.block;

import java.util.ArrayList;
import java.util.List;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SinerBlockEntity;
import com.yinhe233.redstoneflightcontrolset.menu.SinerMenu;
import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SinerBlock extends SignalProcessorBlock implements MenuedBlock{
    public SinerBlock(Properties props) {
        super(props);
    }

    @Override
    protected SimpleMenuProvider getMenu(BlockEntity be){
        return new SimpleMenuProvider(
                        (id, inv, p) -> new SinerMenu(id, inv, be),
                        RedstoneFlightControlSet.transr("block", "siner")
                    );
    }

    @Override
    public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SinerBlockEntity(pos, state);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, net.minecraft.world.level.storage.loot.LootParams.Builder params) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(ItemRegister.SINER_ITEM.get()));
        return drops;
    }
}
