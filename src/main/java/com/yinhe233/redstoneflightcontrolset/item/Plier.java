package com.yinhe233.redstoneflightcontrolset.item;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BeaconBlock;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.BlastFurnaceBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CalibratedSculkSensorBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.CartographyTableBlock;
import net.minecraft.world.level.block.CauldronBlock;
import net.minecraft.world.level.block.ConduitBlock;
import net.minecraft.world.level.block.CrafterBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.DropperBlock;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.FletchingTableBlock;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.GrindstoneBlock;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.LightningRodBlock;
import net.minecraft.world.level.block.LoomBlock;
import net.minecraft.world.level.block.ObserverBlock;
import net.minecraft.world.level.block.SculkSensorBlock;
import net.minecraft.world.level.block.SculkShriekerBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SmithingTableBlock;
import net.minecraft.world.level.block.SmokerBlock;
import net.minecraft.world.level.block.StonecutterBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.state.BlockState;
// import net.neoforged.neoforge.common.Tags;

public class Plier extends Item{ // A wrench, and a bit more...
    private final double attackDamage;
    private final ResourceLocation ATK_ID = ResourceLocation.fromNamespaceAndPath("redstoneflightcontrolset", "plier_attack_damage");

    public static final Item.Properties PROPERTIES = new Item.Properties()
        .stacksTo(1);

    public Plier(Properties prop, double atk){
        super(prop); 
        attackDamage = atk;
    }

    public Plier(Properties prop){
        this(prop, 1.0);
    }

    // @Override // -> ServerEvents
    // public InteractionResult useOn(UseOnContext context) { // For some Minecraft reason it just has to be done here or on the event bus. Can't do in Blocks
    //     Player player = context.getPlayer(); 
    //     Level level = context.getLevel(); 

    //     if(player == null || level == null) return InteractionResult.PASS;
    //     if(!level.isClientSide() && player.isShiftKeyDown()){
    //         BlockPos pos = context.getClickedPos();
    //         BlockState bs = level.getBlockState(pos); 
    //         if(bs.isAir() || shouldNotBreak(bs)) return InteractionResult.PASS; 
    //         if((bs.getDestroySpeed(level, pos) <= 1.0f && bs.getDestroySpeed(level, pos) >= 0.0f)
    //             || canBreakInAddition(bs)){
    //             if(level instanceof ServerLevel sl){
    //                 if (ItemHelper.tryBreakAndAddToBackpackOrDrop(bs, sl, pos, level.getBlockEntity(pos), player, player.getMainHandItem())) return InteractionResult.SUCCESS;
    //             }
    //         }
    //     }
    //     return InteractionResult.PASS;
    // }

    public boolean canBreak(BlockState bs, Level level, BlockPos pos, ItemStack itm){
        return ((bs.getDestroySpeed(level, pos) <= 1.0f && bs.getDestroySpeed(level, pos) >= 0.0f)
                || canBreakInAddition(bs, itm)) && !shouldNotBreak(bs, itm);
    }

    // Logs what blocks can be broken in addition to the hardness rule. 
    // Attempted to grab everything from the Redstone tab, but that turned out incredibally bothering and could let break odd things (e.g. doors)
    protected boolean canBreakInAddition(BlockState state, ItemStack itm) {
        Block block = state.getBlock();
        if (block instanceof PistonBaseBlock) return true;
        if (block instanceof ObserverBlock) return true;
        if (block instanceof SculkSensorBlock) return true;
        if (block instanceof SculkShriekerBlock) return true;
        if (block instanceof CalibratedSculkSensorBlock) return true;
        if (block instanceof FurnaceBlock) return true;
        if (block instanceof DispenserBlock) return true;
        if (block instanceof DropperBlock) return true;
        if (block instanceof CrafterBlock) return true;
        if (block instanceof HopperBlock) return true;
        if (block instanceof CauldronBlock) return true;
        if (block instanceof JukeboxBlock) return true;
        if (block instanceof BellBlock) return true;
        if (block instanceof AnvilBlock) return true; 
        if (block instanceof BeaconBlock) return true; 
        if (block instanceof LightningRodBlock) return true; 
        if (block instanceof CampfireBlock) return true; 
        if (block instanceof ConduitBlock) return true; 
        if (block instanceof SmokerBlock) return true; 
        if (block instanceof BlastFurnaceBlock) return true; 
        if (block instanceof StonecutterBlock) return true; 
        if (block instanceof LoomBlock) return true; 
        if (block instanceof SmithingTableBlock) return true; 
        if (block instanceof FletchingTableBlock) return true; 
        if (block instanceof GrindstoneBlock) return true; 
        if (block instanceof ShulkerBoxBlock) return true; 
        if (block instanceof EnchantingTableBlock) return true; 
        if (block instanceof CartographyTableBlock) return true; 
        if (block instanceof LanternBlock) return true;
        return false;
    }

    protected boolean shouldNotBreak(BlockState state, ItemStack itm){
        // Block block = state.getBlock();
        // if (itm.getEnchantmentLevel(Enchantment))
        // if (state.is(Tags.Blocks.GLASS_BLOCKS)) return true; //there's no GlassBlock??
        // if (state.is(Tags.Blocks.GLASS_PANES)) return true;
        return false;
    }

    // ---------- 让物品可以被附魔 ----------
    @Override 
    public boolean isEnchantable(ItemStack stk){
        return true;
    }
    
    @Override
    public int getEnchantmentValue() {
        return 15; // 附魔能力（类似铁质工具）
    }

    // 获取攻击力的方法，供事件调用
    public double getAttackDamage() {
        return this.attackDamage;
    }

    // 重写此方法以将攻击力属性添加到物品上
    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
        AttributeModifier damageModifier = new AttributeModifier(
            ATK_ID,
            this.attackDamage,          
            AttributeModifier.Operation.ADD_VALUE
        );

        // 构建物品属性，指定在主手生效
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, damageModifier, EquipmentSlotGroup.MAINHAND)
                .build();
    }

    public boolean entityInteraction(Player player, ItemStack stack, Entity tar){
        if(player.isShiftKeyDown() 
            && stack.getItem() instanceof Plier p
            && tar instanceof LivingEntity tgt){
            DamageSource dmgs = player.damageSources().playerAttack(player);
            double dmg = p.getAttackDamage();
            tgt.hurt(dmgs, (float)dmg);
            return true; 
        }
        return false; 
    }
}
