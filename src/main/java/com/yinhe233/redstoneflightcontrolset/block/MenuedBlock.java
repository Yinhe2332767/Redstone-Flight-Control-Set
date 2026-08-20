package com.yinhe233.redstoneflightcontrolset.block;

// import net.minecraft.core.BlockPos;
// import net.minecraft.world.InteractionResult;
// import net.minecraft.world.SimpleMenuProvider;
// import net.minecraft.world.entity.player.Player;
// import net.minecraft.world.level.Level;
// import net.minecraft.world.level.block.entity.BlockEntity;
// import net.minecraft.world.level.block.state.BlockState;
// import net.minecraft.world.phys.BlockHitResult;

public interface MenuedBlock{ //Yeah it's kind of useless now just keeping the structure in case of future pm...
    // public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit); 
    // if (level.isClientSide) return InteractionResult.SUCCESS;
    // if (player.isShiftKeyDown() && player.getMainHandItem().isEmpty()) {
    //     BlockEntity be = level.getBlockEntity(pos);
    //     if (be instanceof AnalogBlockEntity abe) {
    //         player.openMenu(
    //             new SimpleMenuProvider(
    //                 (id, inv, p) -> new AnalogBlockMenu(id, inv, abe),
    //                 Component.literal("Analog Block")
    //             ), 
    //             buf -> {
    //                 buf.writeBlockPos(pos);
    //             }
    //         );
    //         return InteractionResult.CONSUME;
    //     }
    // }
    // return InteractionResult.PASS;

    // protected SimpleMenuProvider getMenu(BlockEntity be); 
}
