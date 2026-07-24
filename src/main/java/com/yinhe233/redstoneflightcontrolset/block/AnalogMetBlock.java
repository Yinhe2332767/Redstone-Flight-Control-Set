package com.yinhe233.redstoneflightcontrolset.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayList;
import java.util.List;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.block_entity.AnalogMetBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SignalProcessorBlockEntity;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.menu.AnalogMetMenu;
import com.yinhe233.redstoneflightcontrolset.register.ItemRegister;

public class AnalogMetBlock extends SignalProcessorBlock implements MenuedBlock{

    public AnalogMetBlock(Properties properties) {
        super(properties);
    }

    @Override //懒了
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return true;
    }

    @Override
    public boolean canConnectRedstone(BlockState state, BlockGetter level, BlockPos pos, Direction direction){
        if(direction == state.getValue(FACING).getOpposite()) return false; 
        return true;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getClickedFace().getOpposite());
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (player.isShiftKeyDown() && player.getMainHandItem().isEmpty()) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof AnalogMetBlockEntity abe) {
                player.openMenu(
                    new SimpleMenuProvider(
                        (id, inv, p) -> new AnalogMetMenu(id, inv, abe),
                        RedstoneFlightControlSet.transr("block", "analog_met")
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
    public SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AnalogMetBlockEntity(pos, state);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case UP -> Shapes.box(0.0D, 0.875D, 0.0D, 1.0D, 1.0D, 1.0D);
            case NORTH -> Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.125D);
            case SOUTH -> Shapes.box(0.0D, 0.0D, 0.875D, 1.0D, 1.0D, 1.0D);
            case WEST -> Shapes.box(0.0D, 0.0D, 0.0D, 0.125D, 1.0D, 1.0D);
            case EAST -> Shapes.box(0.875D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
            default -> Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 0.125D, 1.0D);
        };
    }

    @Override
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir) {
        if (level.getBlockEntity(pos) instanceof SignalProcessorBlockEntity be) {
            return be.getOutput();
        }
        return 0;
    }

    @Override
    public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction){
        if(direction == state.getValue(FACING).getOpposite()){
            return this.getSignal(state, level, pos, direction);
        }
        return 0;
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, Builder params) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(ItemRegister.ANALOG_MET_ITEM.get()));
        return drops;
    }
    
}