package com.yinhe233.redstoneflightcontrolset.menu;

import com.yinhe233.redstoneflightcontrolset.block.AnalogMetBlock;
import com.yinhe233.redstoneflightcontrolset.block_entity.AnalogMetBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.MenuRegister;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public class AnalogMetMenu extends BaseMenu<AnalogMetBlockEntity>{
    public AnalogMetMenu(int id, Inventory inv, BlockEntity be) {
        super(MenuRegister.ANALOG_MET_MENU.get(), id, inv, be);
    }

    public AnalogMetMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
        this(id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    }

    @Override
    protected void loadDefaultData() {
        this.data = new short[1];
    }

    @Override
    protected short[] getBEdata() {
        if(this.blockEntity instanceof AnalogMetBlockEntity be) return be.getAll();
        return new short[1];
    }

    // @Override
    // protected Block getBlockType() {
    //     return BlockRegister.ANALOG_MET.get();
    // }

    @Override
    protected void beProcess(short[] newData) {
        if(this.blockEntity instanceof AnalogMetBlockEntity be) be.setAll(newData);
    }

    @Override
    protected boolean isValidBlock(Block b){ 
        if(b instanceof AnalogMetBlock) return true;
        return false;
    }

}
