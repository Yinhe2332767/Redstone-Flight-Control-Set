package com.yinhe233.redstoneflightcontrolset.menu;

import com.yinhe233.redstoneflightcontrolset.block.MixerBlock;
import com.yinhe233.redstoneflightcontrolset.block_entity.MixerBlockEntity;
import com.yinhe233.redstoneflightcontrolset.register.MenuRegister;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;

public class MixerMenu extends BaseMenu<MixerBlockEntity>{
    public MixerMenu(int id, Inventory inv, BlockEntity be) {
        super(MenuRegister.MIXER_MENU.get(), id, inv, be);
    }

    public MixerMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
        this(id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    }

    @Override
    protected void loadDefaultData() {
        this.data = new short[4];
    }

    @Override
    protected short[] getBEdata() {
        if(this.blockEntity instanceof MixerBlockEntity be) return be.getAll();
        return new short[4];
    }

    @Override
    protected void beProcess(short[] newData) {
        if(this.blockEntity instanceof MixerBlockEntity be) be.setAll(newData);
    }

    @Override
    protected boolean isValidBlock(Block b){ 
        if(b instanceof MixerBlock) return true;
        return false;
    }

}
