package com.yinhe233.redstoneflightcontrolset.register;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MenuRegister {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, RedstoneFlightControlSet.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<AnalogMetMenu>> ANALOG_MET_MENU =
        MENUS.register("analog_met_menu",
            () -> IMenuTypeExtension.create(
                (containerId, inv, extraData) -> {
                    return new AnalogMetMenu(containerId, inv, extraData);
                }
            )
        );

    // public static final DeferredHolder<MenuType<?>, MenuType<BirderMenu>> BIRDER_MENU =
    //     MENUS.register("birder_menu",
    //         () -> IMenuTypeExtension.create(
    //             (containerId, inv, extraData) -> {
    //                 return new BirderMenu(containerId, inv, extraData);
    //             }
    //         )
    //     );

    public static final DeferredHolder<MenuType<?>, MenuType<OscillationDetectorMenu>> OSCI_MENU =
        MENUS.register("osci_menu",
            () -> IMenuTypeExtension.create(
                (containerId, inv, extraData) -> {
                    return new OscillationDetectorMenu(containerId, inv, extraData);
                }
            )
        );

    public static final DeferredHolder<MenuType<?>, MenuType<HOLCMenu>> HOLC_MENU =
        MENUS.register("holc_menu",
            () -> IMenuTypeExtension.create(
                (containerId, inv, extraData) -> {
                    return new HOLCMenu(containerId, inv, extraData);
                }
            )
        );

    public static final DeferredHolder<MenuType<?>, MenuType<PIDerMenu>> PIDER_MENU =
        MENUS.register("pider_menu",
            () -> IMenuTypeExtension.create(
                (containerId, inv, extraData) -> {
                    return new PIDerMenu(containerId, inv, extraData);
                }
            )
        );

    public static final DeferredHolder<MenuType<?>, MenuType<SinerMenu>> SINER_MENU =
        MENUS.register("siner_menu",
            () -> IMenuTypeExtension.create(
                (containerId, inv, extraData) -> {
                    return new SinerMenu(containerId, inv, extraData);
                }
            )
        );

    public static final DeferredHolder<MenuType<?>, MenuType<MixerMenu>> MIXER_MENU =
        MENUS.register("mixer_menu",
            () -> IMenuTypeExtension.create(
                (containerId, inv, extraData) -> {
                    return new MixerMenu(containerId, inv, extraData);
                }
            )
        );
}