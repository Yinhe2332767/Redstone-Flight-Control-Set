package com.yinhe233.redstoneflightcontrolset.screen;

// import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;
import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.PIDerMenu;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import java.util.ArrayList;
import java.util.function.Consumer;

public class PIDerScreen extends BaseScreen<PIDerMenu> {
    private ArrayList<SliderWidget> local_sliders = new ArrayList<>();

    public PIDerScreen(PIDerMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        showPlayerInventory = false; 
    }

    @Override
    protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
        Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
        short[] allData = menu.getData();

        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.i"), font, -320, 320, allData[0], 
            RedstoneFlightControlSet.transr("screen","pider_screen.i_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.p"), font, -320, 320, allData[1], 
            RedstoneFlightControlSet.transr("screen","pider_screen.p_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.d"), font, -320, 320, allData[2],
            RedstoneFlightControlSet.transr("screen","pider_screen.d_tip")));
        int brkPt = 0; 
        for(SliderWidget sd : local_sliders){
            brkPt++; 
            addSlider.accept(sd);
        }
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.ni"), font, 0, 10, allData[3], 
            RedstoneFlightControlSet.transr("screen","pider_screen.ni_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.nd"), font, 0, 10, allData[4],
            RedstoneFlightControlSet.transr("screen","pider_screen.nd_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.di"), font, 0, 10, allData[5], 
            RedstoneFlightControlSet.transr("screen","pider_screen.di_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.dd"), font, 0, 10, allData[6], 
            RedstoneFlightControlSet.transr("screen","pider_screen.dd_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.cor"), font, 0, 10, allData[7], 
            RedstoneFlightControlSet.transr("screen","pider_screen.cor_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.maxo"), font, 0, 15, allData[8], 
            RedstoneFlightControlSet.transr("screen","pider_screen.maxo_tip")));
        
        Component[] modeDoc = new Component[]{
            RedstoneFlightControlSet.transr("screen", "pider_screen.noact"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.noi"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.nop"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.nod"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.oi"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.op"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.od"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.none")
        };
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.left_mode"), font, 0, 7, allData[9], 
            RedstoneFlightControlSet.transr("screen","pider_screen.left_mode_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(modeDoc);
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.right_mode"), font, 0, 7, allData[10], 
            RedstoneFlightControlSet.transr("screen","pider_screen.right_mode_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(modeDoc);
        
        Component[] toggleDoc = new Component[]{
            RedstoneFlightControlSet.transr("screen", "pider_screen.act_pres"),
            RedstoneFlightControlSet.transr("screen", "pider_screen.act_tog")
        };
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.left_tog"), font, 0, 1, allData[11], 
            RedstoneFlightControlSet.transr("screen","pider_screen.left_tog_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(toggleDoc);
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider_screen.right_tog"), font, 0, 1, allData[12], 
            RedstoneFlightControlSet.transr("screen","pider_screen.right_tog_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(toggleDoc);
        for(int i=brkPt; i<local_sliders.size(); i++){
            addDoubleSlider.accept(local_sliders.get(i));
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
        if(allData == null || allData.length < 13) return;
        for(int i=0; i<local_sliders.size(); i++){
            local_sliders.get(i).setValue(allData[i]);
        }
    }
}