package com.yinhe233.redstoneflightcontrolset.screen;

import java.util.ArrayList;
import java.util.function.Consumer;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.HOLCMenu;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class HOLCScreen extends BaseScreen<HOLCMenu>{
    private ArrayList<SliderWidget> local_sliders = new ArrayList<>();

    public HOLCScreen(HOLCMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        showPlayerInventory = false; 
    }

    @Override
    protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
        Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
        short[] allData = menu.getData();
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "rs_output"), font, 0, 15, allData[0], 
            RedstoneFlightControlSet.transr("screen", "rs_output_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "holc.invert"), font, 0, 1, allData[1], 
            RedstoneFlightControlSet.transr("screen", "holc.invert_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(new Component[] {
            RedstoneFlightControlSet.transr("screen", "holc.invert_no"),
            RedstoneFlightControlSet.transr("screen", "holc.invert_yes")
        });
        addSlider.accept(local_sliders.get(0));
        addSlider.accept(local_sliders.get(1));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "holc.low"), font, 0, 15, allData[2], 
            RedstoneFlightControlSet.transr("screen", "holc.low_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "holc.high"), font, 0, 15, allData[3], 
            RedstoneFlightControlSet.transr("screen", "holc.high_tip")));
        addDoubleSlider.accept(local_sliders.get(2));
        addDoubleSlider.accept(local_sliders.get(3));
    }

    @Override
    protected short[] collectValues() {
        short[] rtn = new short[local_sliders.size()]; 
        for(int i=0; i<local_sliders.size(); i++){
            rtn[i] = (short) local_sliders.get(i).getIntValue(); 
        }
        return rtn;
    }

    @Override
    public void updateValues(){
        super.updateValues();
        short[] allData = menu.getData(); 
        if(allData == null || allData.length < 4) return;
        for(int i=0; i<local_sliders.size(); i++){
            local_sliders.get(i).setValue(allData[i]);
        }
    }

}
