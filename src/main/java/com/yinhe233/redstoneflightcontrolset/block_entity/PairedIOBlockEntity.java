package com.yinhe233.redstoneflightcontrolset.block_entity;

import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class PairedIOBlockEntity extends SignalFullBlockEntity{

    protected boolean[] postives = new boolean[4]; //left, right, top, bottom

    public PairedIOBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.initPositives();
    }

    /** Default left-right and up-down. Override as needed will auto init. */
    protected void initPositives(){
        this.postives = new boolean[] {true, false, true, false};
    }

    /** Flips sign of dir and its opposite pair */
    public void toggleSign(int dir){ // Is not really implemented. Seems like nether needed. 
        int opp = (int)MathHelper.circularAdd(dir, 2, this.postives.length); 
        this.postives[dir] = !this.postives[dir]; 
        this.postives[opp] = !this.postives[opp];
    }

}
