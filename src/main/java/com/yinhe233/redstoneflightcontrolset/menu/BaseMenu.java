package com.yinhe233.redstoneflightcontrolset.menu;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.PacketDistributor;

import javax.annotation.Nullable;

import com.yinhe233.redstoneflightcontrolset.network.RequestPayload;
import com.yinhe233.redstoneflightcontrolset.network.TwoWayPayload;

/**
 * 菜单基类，持有 BlockEntity，提供数据存取接口。
 */
public abstract class BaseMenu<T extends BlockEntity> extends AbstractContainerMenu {
    protected final BlockEntity blockEntity;
    protected final ContainerLevelAccess access;
    private boolean playerInventoryAdded = false;
    protected final Inventory playerInventory;
    protected short[] data; 
    private final Player player;

    public BaseMenu(@Nullable MenuType<?> menuType, int id, Inventory inv, BlockEntity be) {
        super(menuType, id);
        this.blockEntity = be;
        this.access = ContainerLevelAccess.create(inv.player.level(), be.getBlockPos());
        this.playerInventory = inv; 
        this.player = inv.player;
        this.loadDefaultData();
    }

    // Client constructor template (MUST IMPLEMENT)
    // public BaseMenu(int id, Inventory inv, FriendlyByteBuf bbf) {
    //     this(MenuRegister.YOUR_MENU.get(), id, inv, inv.player.level().getBlockEntity(bbf.readBlockPos()));
    // }

    protected abstract void loadDefaultData(); 
    // this.data = new short[numYouWant];

    protected abstract short[] getBEdata(); 
    /** if(this.blockEntity instanceof YourBlockEntity be) return be.getAll();
        return new short[num]; */

    protected abstract boolean isValidBlock(Block b); 
    /** if(b instanceof YourBlock) return true;
     *  return false;
     */

    public void addPlayerInventory(int yOffset) {
        if (playerInventoryAdded) return; // 防止重复添加
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, yOffset + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, yOffset + 58));
        }
        playerInventoryAdded = true;
    }

    @Override //Vanilla can't process inheriting & you just have to register a new menu. Forcing it to do that via custom methods. 
    public boolean stillValid(Player player) {
        if (blockEntity == null) return false;
        return access.evaluate(
            (p_339522_, p_339523_) -> !isValidBlock(p_339522_.getBlockState(p_339523_).getBlock()) ? false : player.canInteractWithBlock(p_339523_, 4.0), true
        );
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY; // 无快速移动
    }


    // 服务端接收数据包后，调用此方法更新BlockEntity
    public void updateBlockEntityData(short[] newData) {
        // 仅在服务端调用，由数据包处理器触发
        if (!this.player.level().isClientSide && this.blockEntity != null) {
            beProcess(newData);
        }
    }

    protected abstract void beProcess(short[] newData); 
    //if(this.blockEntity instanceof YourBlockEntity be) be.setAll(newData);

    public void sendDataToClient(short[] newData){
        if(this.player instanceof ServerPlayer sp){
            PacketDistributor.sendToPlayer(sp, new TwoWayPayload(newData));
        }
    }

    public void sendDataToClient(){
        this.sendDataToClient(this.getBEdata());
    }

    // 由Screen调用，将客户端的修改发送到服务端
    public void sendDataToServer(short[] newData) {
        // 仅客户端调用
        if (this.player.level().isClientSide) {
            PacketDistributor.sendToServer(new TwoWayPayload(newData));
        }
    }

    public void requestServer(){
        if (this.player.level().isClientSide) {
            PacketDistributor.sendToServer(new RequestPayload(1));
        }
    }

    public void clientLoadData(short[] data){
        if (this.player.level().isClientSide) {
            this.data = data; 
        }
    }

    public short[] getData(){ //Is technically client
        return data; 
    }

}