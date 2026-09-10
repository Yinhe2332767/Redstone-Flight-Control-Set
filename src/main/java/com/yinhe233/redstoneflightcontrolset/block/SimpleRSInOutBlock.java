package com.yinhe233.redstoneflightcontrolset.block;

import java.util.List;

import com.yinhe233.redstoneflightcontrolset.RSFCConfig;
import com.yinhe233.redstoneflightcontrolset.block_entity.SimpleRSInOutBlockEntity;
import com.yinhe233.redstoneflightcontrolset.utils.DirectionHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.Tags;

public abstract class SimpleRSInOutBlock extends Block implements EntityBlock {

    public SimpleRSInOutBlock(Properties props) {
        super(props);
    }

    protected SimpleMenuProvider getMenu(BlockEntity be){
        return null; 
        // return new SimpleMenuProvider(
                    //     (id, inv, p) -> new YourMenu(id, inv, abe),
                    //     RedstoneFlightControlSet.transr("block", "your_block")
                    // )
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (player.isShiftKeyDown() && player.getMainHandItem().isEmpty()) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof SimpleRSInOutBlockEntity abe) {
                SimpleMenuProvider smp = getMenu(abe); 
                if(smp == null) return InteractionResult.PASS;
                player.openMenu(
                    smp, 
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
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if(level.isClientSide) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if(RSFCConfig.onBlackList(stack)) return ItemInteractionResult.SUCCESS;
        if(stack.is(Tags.Items.TOOLS_WRENCH)){
            if(player.isShiftKeyDown()){ // Just in case some other mod could bypass the default action...
                level.destroyBlock(pos, true, player); 
                return ItemInteractionResult.SUCCESS;
            }
            Direction hf = hitResult.getDirection();
            BlockState rotated = realRotate(state, hf);
            level.setBlock(pos, rotated, Block.UPDATE_NEIGHBORS | Block.UPDATE_CLIENTS);
            BlockEntity ent = level.getBlockEntity(pos);
            if (ent instanceof SimpleRSInOutBlockEntity be) {
                be.updateAll();
            }
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override //Life is hard no need to make it harder
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {return true;}

    // 标记可输出红石
    @Override
    public boolean isSignalSource(BlockState state) {
        return true;
    }
    @Override
    public boolean canConnectRedstone(BlockState state, BlockGetter level, BlockPos pos, Direction direction){
        return DirectionHelper.in6Dirs(direction);
    }

    // Removed that random 1 tick delay
    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
        // 只在服务端执行
        if (level.isClientSide()) return;
        // 检测方块是否还能存活（下方方块被破坏直接掉落）
        if (!this.canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
            return;
        }
        level.scheduleTick(pos, this, 0);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
        if (!level.isClientSide()) {
            // 放置方块立刻计算一次输出
            level.scheduleTick(pos, this, 0);
            BlockEntity ent = level.getBlockEntity(pos);
            if (ent instanceof SimpleRSInOutBlockEntity be) {
                be.updateAll();
            }
        }
        super.onPlace(state, level, pos, oldState, moved);
    }

    // 方块拆除清理红石信号
    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.is(newState.getBlock())) {
            level.updateNeighborsAt(pos, this);
            // this.blks.remove(new BlockPosHasher(pos));
        }
        super.onRemove(state, level, pos, newState, moved);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource randomSource) { 
        if (!(level.getBlockEntity(pos) instanceof SimpleRSInOutBlockEntity be)) return;
        boolean signalChanged = be.updateOutput(level.getGameTime());
        if (signalChanged) { 
            level.updateNeighbourForOutputSignal(pos, this);
            level.updateNeighborsAt(pos, this);
        }
    }

    // @Override // Doesn't seem like can disable water-replace easily... 
    // public boolean canBeReplaced(BlockState state, Fluid fluid) {
    //     return false;
    // }

    // 放置时根据玩家朝向设置方向
    @Override
    public abstract BlockState getStateForPlacement(BlockPlaceContext ctx);
    /**
     * Call ai for help
     */

    // 创建方块实体
    @Override
    public abstract SimpleRSInOutBlockEntity newBlockEntity(BlockPos pos, BlockState state);
    /**
     * return new YourBlockEntity(pos, state);
     */

    @Override
    public abstract int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir);
    /**
     * Hook for other blocks to get signal. Call ai for help.
     */

    @Override
    public abstract int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction);
    /**
     * "Piercing" signal
     */

    // 注册方块状态
    @Override
    protected abstract void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder);
    /**
     * builder.add(FACING, HORI_ROT, ...);
     */

    @Override
    public abstract VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context);
    /**
     * return Shapes.box(0.0D, 0.0D, 0.0D, 1.0D, 0.125D, 1.0D);
     */

    // 实体碰撞箱（和视觉形状一致）
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.getShape(state, level, pos, context);
    }

    /** Interface for real rotation. If your block doesn't need to rotate other than y, just do
     * return rotate(state, Rotation.CLOCKWISE_90)
     */
    protected abstract BlockState realRotate(BlockState state, Direction axis);

    // 支持方块被旋转
    @Override
    public abstract BlockState rotate(BlockState state, Rotation rot);
    /**
     * Call ai for help
     */

    @Override
    public abstract BlockState mirror(BlockState state, Mirror mirror);
    /**
     * Call ai for help
     */

    @Override
    public abstract List<ItemStack> getDrops(BlockState state, net.minecraft.world.level.storage.loot.LootParams.Builder params);
    /** 
     * List<ItemStack> drops = new ArrayList<>();
     * drops.add(new ItemStack(ItemRegister.SIGNAL_PROCESSOR_ITEM.get()));
     * return drops;
     */
}
