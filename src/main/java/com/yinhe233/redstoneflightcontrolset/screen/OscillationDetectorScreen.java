package com.yinhe233.redstoneflightcontrolset.screen;

import java.util.function.Consumer;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.OscillationDetectorMenu;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class OscillationDetectorScreen extends BaseScreen<OscillationDetectorMenu>{
    private SliderWidget ddz; 
    private SliderWidget outpt; 

    public OscillationDetectorScreen(OscillationDetectorMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        showPlayerInventory = false; 
    }

    @Override
    protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
        Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
        short[] allData = menu.getData();
        ddz = new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "osci.ddz"), font, 0, 15, allData[0], 
            RedstoneFlightControlSet.transr("screen", "osci.ddz_tip"));
        outpt = new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "rs_output"), font, 0, 15, allData[1], 
            RedstoneFlightControlSet.transr("screen", "rs_output_tip"));
        addSlider.accept(ddz);
        addSlider.accept(outpt);
    }

    @Override
    protected short[] collectValues() {
        return new short[] {(short) ddz.getIntValue(), (short) outpt.getIntValue()};
    }

    @Override
    public void updateValues(){
        super.updateValues();
        short[] vv = menu.getData();
        if(vv == null || vv.length < 2) return; 
        ddz.setValue(vv[0]);
        outpt.setValue(vv[1]);
    }
}
