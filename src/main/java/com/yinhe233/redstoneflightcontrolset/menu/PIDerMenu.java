package com.yinhe233.redstoneflightcontrolset.menu;

import com.yinhe233.redstoneflightcontrolset.block.PIDerBlock;
import com.yinhe233.redstoneflightcontrolset.block_entity.PIDerBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.MenuRegister;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public class PIDerMenu extends BaseMenu<PIDerBlockEntity>{
    public PIDerMenu(int id, Inventory inv, BlockEntity be) {
        super(MenuRegister.PIDER_MENU.get(), id, inv, be);
    }

    public PIDerMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
        this(id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    }

    @Override
    protected void loadDefaultData() {
        this.data = new short[13];
    }

    @Override
    protected short[] getBEdata() {
        if(this.blockEntity instanceof PIDerBlockEntity be) return be.getAll();
        return new short[13];
    }

    // @Override
    // protected Block getBlockType() {
    //     return BlockRegister.PIDER.get();
    // }

    @Override
    protected void beProcess(short[] newData) {
        if(this.blockEntity instanceof PIDerBlockEntity be) be.setAll(newData);
    }

    @Override
    protected boolean isValidBlock(Block b){ 
        if(b instanceof PIDerBlock) return true;
        return false;
    }

}
