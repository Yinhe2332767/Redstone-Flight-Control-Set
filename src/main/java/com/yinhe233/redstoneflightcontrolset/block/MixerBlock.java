package com.yinhe233.redstoneflightcontrolset.block;

import java.util.ArrayList;
import java.util.List;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.block_entity.MixerBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.menu.MixerMenu;
import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams.Builder;

public class MixerBlock extends PWMerBlock implements MenuedBlock{ 

    public MixerBlock(Properties props) {
        super(props);
    }

    @Override
    protected SimpleMenuProvider getMenu(BlockEntity be){
        return new SimpleMenuProvider(
                        (id, inv, p) -> new MixerMenu(id, inv, be),
                        RedstoneFlightControlSet.transr("block", "mixer")
                    );
    }

    @Override
    public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MixerBlockEntity(pos, state);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, Builder params) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(ItemRegister.MIXER_ITEM.get()));
        return drops;
    }

}
