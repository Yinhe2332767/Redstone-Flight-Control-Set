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
            RedstoneFlightControlSet.trans("screen","pider.i"), font, -320, 320, allData[0], 
            RedstoneFlightControlSet.transr("screen","pider.i_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.p"), font, -320, 320, allData[1], 
            RedstoneFlightControlSet.transr("screen","pider.p_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.d"), font, -320, 320, allData[2],
            RedstoneFlightControlSet.transr("screen","pider.d_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.i_speed"), font, 1, 200, allData[3], 
            RedstoneFlightControlSet.transr("screen","pider.i_speed_tip")));
        int brkPt = 0; 
        for(SliderWidget sd : local_sliders){
            brkPt++; 
            addSlider.accept(sd);
        }
        
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.ni"), font, 0, 10, allData[4], 
            RedstoneFlightControlSet.transr("screen","pider.ni_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.nd"), font, 0, 10, allData[5],
            RedstoneFlightControlSet.transr("screen","pider.nd_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.di"), font, 0, 10, allData[6], 
            RedstoneFlightControlSet.transr("screen","pider.di_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.dd"), font, 0, 10, allData[7], 
            RedstoneFlightControlSet.transr("screen","pider.dd_tip")));
            
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.cor"), font, 0, 10, allData[8], 
            RedstoneFlightControlSet.transr("screen","pider.cor_tip")));

        Component[] smartt = new Component[]{
            RedstoneFlightControlSet.transr("screen", "disabled"),
            RedstoneFlightControlSet.transr("screen", "enabled")
        };
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.smarti"), font, 0, 1, allData[9], 
            RedstoneFlightControlSet.transr("screen","pider.smarti_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(smartt);
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.cycl"), font, 1, 32, allData[10], 
            RedstoneFlightControlSet.transr("screen","pider.cycl_tip")));
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","rs_maxo"), font, 0, 15, allData[11], 
            RedstoneFlightControlSet.transr("screen","rs_maxo_tip")));
        
        Component[] modeDoc = new Component[]{
            RedstoneFlightControlSet.transr("screen", "pider.noact"),
            RedstoneFlightControlSet.transr("screen", "pider.noi"),
            RedstoneFlightControlSet.transr("screen", "pider.nop"),
            RedstoneFlightControlSet.transr("screen", "pider.nod"),
            RedstoneFlightControlSet.transr("screen", "pider.oi"),
            RedstoneFlightControlSet.transr("screen", "pider.op"),
            RedstoneFlightControlSet.transr("screen", "pider.od"),
            RedstoneFlightControlSet.transr("screen", "pider.none"),
            RedstoneFlightControlSet.transr("screen", "pider.setshift")
        };
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.left_mode"), font, 0, modeDoc.length-1, allData[12], 
            RedstoneFlightControlSet.transr("screen","pider.left_mode_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(modeDoc);
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.right_mode"), font, 0, modeDoc.length-1, allData[13], 
            RedstoneFlightControlSet.transr("screen","pider.right_mode_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(modeDoc);
        
        Component[] toggleDoc = new Component[]{
            RedstoneFlightControlSet.transr("screen", "pider.act_pres"),
            RedstoneFlightControlSet.transr("screen", "pider.act_tog")
        };
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.left_tog"), font, 0, 1, allData[14], 
            RedstoneFlightControlSet.transr("screen","pider.left_tog_tip")));
        local_sliders.get(local_sliders.size()-1).setReplacementMsg(toggleDoc);
        local_sliders.add(new SliderWidget(
            RedstoneFlightControlSet.trans("screen","pider.right_tog"), font, 0, 1, allData[15], 
            RedstoneFlightControlSet.transr("screen","pider.right_tog_tip")));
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
        if(allData == null || allData.length < 16) return;
        for(int i=0; i<local_sliders.size(); i++){
            local_sliders.get(i).setValue(allData[i]);
        }
    }
}