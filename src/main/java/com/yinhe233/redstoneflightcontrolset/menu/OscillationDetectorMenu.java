package com.yinhe233.redstoneflightcontrolset.menu;

import com.yinhe233.redstoneflightcontrolset.block.OscillationDetectorBlock;
import com.yinhe233.redstoneflightcontrolset.block_entity.OscillationDetectorBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.MenuRegister;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public class OscillationDetectorMenu extends BaseMenu<OscillationDetectorBlockEntity>{
    public OscillationDetectorMenu(int id, Inventory inv, BlockEntity be) {
        super(MenuRegister.OSCI_MENU.get(), id, inv, be);
    }

    public OscillationDetectorMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
        this(id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    }

    @Override
    protected void loadDefaultData() {
        this.data = new short[2];
    }

    @Override
    protected short[] getBEdata() {
        if(this.blockEntity instanceof OscillationDetectorBlockEntity be) return be.getAll();
        return new short[2];
    }

    // @Override
    // protected Block getBlockType() {
    //     return BlockRegister.OSCI_DETECTOR.get();
    // }

    @Override
    protected void beProcess(short[] newData) {
        if(this.blockEntity instanceof OscillationDetectorBlockEntity be) be.setAll(newData);
    }

    @Override
    protected boolean isValidBlock(Block b){ 
        if(b instanceof OscillationDetectorBlock) return true;
        return false;
    }

}
