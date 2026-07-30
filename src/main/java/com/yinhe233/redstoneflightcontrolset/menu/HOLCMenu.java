package com.yinhe233.redstoneflightcontrolset.menu;

import com.yinhe233.redstoneflightcontrolset.block.HOLCBlock;
import com.yinhe233.redstoneflightcontrolset.block_entity.HOLCBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.MenuRegister;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public class HOLCMenu extends BaseMenu<HOLCBlockEntity>{

    public HOLCMenu(int id, Inventory inv, BlockEntity be) {
        super(MenuRegister.HOLC_MENU.get(), id, inv, be);
    }

    public HOLCMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
        this(id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    }

    @Override
    protected void loadDefaultData() {
        this.data = new short[4];
    }

    @Override
    protected short[] getBEdata() {
        if(this.blockEntity instanceof HOLCBlockEntity be) return be.getAll();
        return new short[4];
    }

    @Override
    protected boolean isValidBlock(Block b) {
        if(b instanceof HOLCBlock) return true;
        return false;
    }

    @Override
    protected void beProcess(short[] newData) {
        if(this.blockEntity instanceof HOLCBlockEntity be) be.setAll(newData);
    }

}
