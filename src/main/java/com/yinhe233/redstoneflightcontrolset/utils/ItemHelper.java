package com.yinhe233.redstoneflightcontrolset.utils;

import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ItemHelper {
    public static boolean tryBreakAndAddToBackpackOrDrop(BlockState state, ServerLevel level, BlockPos pos, BlockEntity be, Player player, ItemStack tool){
        if (MathHelper.hasNull(new Object[] {state, level, pos})) return false;
        List<ItemStack> drops = Block.getDrops(state, level, pos, be, player, tool);
        int exp = state.getBlock().getExpDrop(state, level, pos, be, player, tool);
        if(level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL)){
            level.levelEvent(2001, pos, Block.getId(state));
            for (ItemStack drop : drops) {
                if (!player.getInventory().add(drop)) {
                    // 背包满了，掉落在玩家脚下
                    player.drop(drop, false);
                }
            }
            if (exp > 0) {
                player.giveExperiencePoints(exp);
            }
            return true; 
        }
        return false;
    }
}
