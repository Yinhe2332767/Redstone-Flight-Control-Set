package com.yinhe233.redstoneflightcontrolset.screen;

import java.util.ArrayList;
import java.util.function.Consumer;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.SinerMenu;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SinerScreen extends BaseScreen<SinerMenu>{
    private ArrayList<SliderWidget> local_sliders = new ArrayList<>();

    public SinerScreen(SinerMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        showPlayerInventory = false; 
    }

    @Override
    protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
        Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
        short[] allData = menu.getData();
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "siner.shift"), font, -180, 180, allData[0], 
            RedstoneFlightControlSet.transr("screen", "siner.shift_tip"))
        );
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "rs_maxo"), font, 0, 15, allData[1], 
            RedstoneFlightControlSet.transr("screen", "rs_maxo_tip"))
        );
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "siner.otherway"), font, 0, 1, allData[0], 
            RedstoneFlightControlSet.transr("screen", "siner.otherway_tip"))
        );
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(new Component[] {
            RedstoneFlightControlSet.transr("screen", "siner.ccw"),
            RedstoneFlightControlSet.transr("screen", "siner.cw")
        });
        addSlider.accept(local_sliders.get(0));
        addSlider.accept(local_sliders.get(1));
        addSlider.accept(local_sliders.get(2));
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
        if(allData == null || allData.length < 3) return;
        for(int i=0; i<local_sliders.size(); i++){
            local_sliders.get(i).setValue(allData[i]);
        }
    }
}
