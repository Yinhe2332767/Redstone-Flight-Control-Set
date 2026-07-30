package com.yinhe233.redstoneflightcontrolset.block;

import java.util.ArrayList;
import java.util.List;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.block_entity.HOLCBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.menu.HOLCMenu;
import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.phys.BlockHitResult;

public class HOLCBlock extends SignalProcessorBlock implements MenuedBlock{

    public HOLCBlock(Properties props){
        super(props);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (player.isShiftKeyDown() && player.getMainHandItem().isEmpty()) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof HOLCBlockEntity abe) {
                player.openMenu(
                    new SimpleMenuProvider(
                        (id, inv, p) -> new HOLCMenu(id, inv, abe),
                        RedstoneFlightControlSet.transr("block", "holc")
                    ), 
                    buf -> {
                        buf.writeBlockPos(pos);
                    }
                );
                return InteractionResult.CONSUME;
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public boolean canConnectRedstone(BlockState state, BlockGetter level, BlockPos pos, Direction direction){
        Direction front = state.getValue(FACING);
        if (direction == null) return false; 
        if (direction == front || direction == front.getOpposite()){
            return true; 
        }
        return false; 
    }

    @Override
    public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HOLCBlockEntity(pos, state);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, Builder params) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(ItemRegister.HOLC_ITEM.get()));
        return drops;
    }
    
}
