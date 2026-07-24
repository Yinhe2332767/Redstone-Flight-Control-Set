package com.yinhe233.redstoneflightcontrolset;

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

        public static final ModConfigSpec SPEC = BUILDER.build();
}
