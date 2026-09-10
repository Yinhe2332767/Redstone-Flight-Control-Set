package com.yinhe233.redstoneflightcontrolset.screen;

import java.util.ArrayList;
import java.util.function.Consumer;

import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.MixerMenu;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class MixerScreen extends BaseScreen<MixerMenu>{
    private ArrayList<SliderWidget> local_sliders = new ArrayList<>();

    public MixerScreen(MixerMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        showPlayerInventory = false; 
    }

    @Override
    protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
        Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
        short[] allData = menu.getData();
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "mixer.wl"), font, -256, 256, allData[0], 
            RedstoneFlightControlSet.transr("screen", "mixer.wl_tip"))
        );
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "mixer.wr"), font, -256, 256, allData[0], 
            RedstoneFlightControlSet.transr("screen", "mixer.wr_tip"))
        );
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "mixer.wb"), font, -256, 256, allData[0], 
            RedstoneFlightControlSet.transr("screen", "mixer.wb_tip"))
        );
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen", "rs_maxo"), font, 0, 32, allData[1], 
            RedstoneFlightControlSet.transr("screen", "rs_maxo_tip"))
        );
        for(SliderWidget sd : local_sliders){
            addSlider.accept(sd);
        }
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
