package com.yinhe233.redstoneflightcontrolset;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.ModConfigSpec;

public class RSFCConfig {
        private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

        public static final ModConfigSpec.ConfigValue<String> MENU_BG = BUILDER
                .comment("Color for menu background (Hex alpha-R-G-B each 2 digits). Default 0xFF616161.")
                .translation(RedstoneFlightControlSet.trans("config", "bgc"))
                .define("menu_bg", "0xFF616161");

        public static final ModConfigSpec.ConfigValue<String> MENU_BD = BUILDER
                .comment("Color for menu border. Default 0xFF878787.")
                .translation(RedstoneFlightControlSet.trans("config", "bdc"))
                .define("menu_bd", "0xFF878787");
        
        public static final ModConfigSpec.ConfigValue<String> MENU_SP = BUILDER
                .comment("Color for menu split line. Default 0xFF727272.")
                .translation(RedstoneFlightControlSet.trans("config", "spc"))
                .define("menu_sp", "0xFF727272");

        public static final ModConfigSpec.ConfigValue<List<? extends String>> ITEM_BLACKLIST = BUILDER
                .comment("All items listed below will be prevented from interacting with RSFC blocks via RSFC methods. \nIf any item is causing crash when interacting with RSFC blocks, you should add them here. \nFormat: modid:item_name")
                .defineListAllowEmpty(
                        "item_blacklist",
                        List.of("supplementaries:wrench"),
                        () -> "minecraft:stone",
                        obj -> obj instanceof String s && s.contains(":")
                );

        public static final ModConfigSpec.ConfigValue<List<? extends String>> MOD_BLACKLIST = BUILDER 
                .comment("Same as above but short-cut to ban all items, from interacting with RSFC blocks, from a mod.")
                .defineListAllowEmpty(
                        "mod_blacklist",
                        List.of("supplementaries"),
                        () -> "examplemod",
                        obj -> obj instanceof String
                );

        public static final ModConfigSpec SPEC = BUILDER.build();

        public static boolean onBlackList(ItemStack stack){
                ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
                if (RSFCConfig.MOD_BLACKLIST.get().contains(id.getNamespace()) || RSFCConfig.ITEM_BLACKLIST.get().contains(id.toString())) return true;
                return false;
        }
}
