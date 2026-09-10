package com.yinhe233.redstoneflightcontrolset;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.EntityInteract;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock;
import net.neoforged.neoforge.event.level.BlockEvent;

import com.yinhe233.redstoneflightcontrolset.block.SimpleRSInOutBlock;
import com.yinhe233.redstoneflightcontrolset.item.Plier;
import com.yinhe233.redstoneflightcontrolset.utils.ItemHelper;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

@EventBusSubscriber(modid = RedstoneFlightControlSet.MOD_ID)
public class CommonEvents {
    
    @SubscribeEvent
    public static void onEntityInteract(EntityInteract event) { //"Crunch" entity
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        Level level = event.getLevel();
        InteractionHand hd = event.getHand();
        Entity tgt = event.getTarget();
        if (MathHelper.hasNull(new Object[] {player, stack, level})) return;
        Boolean intSucc = false; 
        if (stack.getItem() instanceof Plier p){
            if (level.isClientSide()){
                player.swing(hd);
            }else{
                intSucc = p.entityInteraction(player, stack, tgt);
            }
        }else{
            return; 
        }
        if(intSucc) event.setCanceled(true);
    }

    @SubscribeEvent 
    public static void onBlockInteract(RightClickBlock event) { //"Crunch" blocks
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        InteractionHand hd = event.getHand();
        if (MathHelper.hasNull(new Object[] {player, stack, level, pos, hd})) return; 
        if (RSFCConfig.onBlackList(stack)) return; 
        BlockState bs = level.getBlockState(pos);
        if (bs == null) return; 

        if (player.isShiftKeyDown()){
            if ((stack.is(Tags.Items.TOOLS_WRENCH) && bs.getBlock() instanceof SimpleRSInOutBlock)
                || (stack.getItem() instanceof Plier p && p.canBreak(bs, level, pos, stack))) {
                if (level instanceof ServerLevel sl) {
                    BlockEvent.BreakEvent breakEvent = new BlockEvent.BreakEvent(level, pos, bs, player);
                    if (NeoForge.EVENT_BUS.post(breakEvent).isCanceled()) return; //领地安全
                    ItemHelper.tryBreakAndAddToBackpackOrDrop(bs, sl, pos, sl.getBlockEntity(pos), player, stack);
                }else{
                    player.swing(hd);
                }
                event.setCanceled(true);
            }
        }
    }

    
}