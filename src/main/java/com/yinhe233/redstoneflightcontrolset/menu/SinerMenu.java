package com.yinhe233.redstoneflightcontrolset.menu;

import com.yinhe233.redstoneflightcontrolset.block.SinerBlock;
import com.yinhe233.redstoneflightcontrolset.block_entity.SinerBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.MenuRegister;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public class SinerMenu extends BaseMenu<SinerBlockEntity>{
    public SinerMenu(int id, Inventory inv, BlockEntity be) {
        super(MenuRegister.SINER_MENU.get(), id, inv, be);
    }

    public SinerMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
        this(id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    }

    @Override
    protected void loadDefaultData() {
        this.data = new short[3];
    }

    @Override
    protected short[] getBEdata() {
        if(this.blockEntity instanceof SinerBlockEntity be) return be.getAll();
        return new short[3];
    }

    // @Override
    // protected Block getBlockType() {
    //     return BlockRegister.ANALOG_MET.get();
    // }

    @Override
    protected void beProcess(short[] newData) {
        if(this.blockEntity instanceof SinerBlockEntity be) be.setAll(newData);
    }

    @Override
    protected boolean isValidBlock(Block b){ 
        if(b instanceof SinerBlock) return true;
        return false;
    }

}
