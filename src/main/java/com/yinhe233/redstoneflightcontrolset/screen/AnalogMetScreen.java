package com.yinhe233.redstoneflightcontrolset.screen;

import java.util.function.Consumer;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.AnalogMetMenu;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class AnalogMetScreen extends BaseScreen<AnalogMetMenu>{
    private SliderWidget adjuster; 

    public AnalogMetScreen(AnalogMetMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        showPlayerInventory = false; 
    }

    @Override
    protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
        Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
        short[] allData = menu.getData();
        adjuster = new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "rs_output"), font, -15, 15, allData[0], 
            RedstoneFlightControlSet.transr("screen", "rs_output_tip"));
        addSlider.accept(adjuster);
    }

    @Override
    protected short[] collectValues() {
        return new short[] {(short) adjuster.getIntValue()};
    }

    @Override
    public void updateValues(){
        super.updateValues();
        short[] vv = menu.getData();
        if(vv == null || vv.length < 1) return; 
        adjuster.setValue(vv[0]);
    }
}
