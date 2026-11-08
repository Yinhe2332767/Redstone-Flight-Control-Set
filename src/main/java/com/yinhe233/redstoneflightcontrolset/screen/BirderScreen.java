// package com.yinhe233.redstoneflightcontrolset.screen;

// // import com.yinhe233.redstoneflightcontrolset.utils.debugerFc;
// import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
// import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
// import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;
// import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
// import com.yinhe233.redstoneflightcontrolset.menu.BirderMenu;

// import net.minecraft.network.chat.Component;
// import net.minecraft.world.entity.player.Inventory;

// import java.util.ArrayList;
// import java.util.function.Consumer;

// public class BirderScreen extends BaseScreen<BirderMenu> {
//     private ArrayList<SliderWidget> local_sliders = new ArrayList<>();

//     public BirderScreen(BirderMenu menu, Inventory inv, Component title) {
//         super(menu, inv, title);
//         showPlayerInventory = false; 
//     }

//     @Override  //{vi, vd, dclim, maxo, lm, rm, lt, rt} 
//     protected void buildWidgets(Consumer<InputWidget> addInput, Consumer<SliderWidget> addSlider, 
//         Consumer<SliderWidget> addDoubleSlider, Consumer<SliderAndInputWidget> addCombined) {
//         short[] allData = menu.getData();

//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","pider.i_speed"), font, 1, 200, allData[0], 
//             RedstoneFlightControlSet.transr("screen","birder.i_speed_tip")));
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","birder.d_speed"), font, 1, 200, allData[1], 
//             RedstoneFlightControlSet.transr("screen","birder.d_speed_tip")));
//         int brkPt = 0; 
//         for(SliderWidget sd : local_sliders){
//             brkPt++; 
//             addSlider.accept(sd);
//         }

//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","birder.wa"), font, -320, 320, allData[2], 
//             RedstoneFlightControlSet.transr("screen","birder.wa_tip")));
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","birder.wd"), font, -320, 320, allData[3], 
//             RedstoneFlightControlSet.transr("screen","birder.wd_tip")));
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","pider.cor"), font, 0, 10, allData[4], 
//             RedstoneFlightControlSet.transr("screen","pider.cor_tip")));
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","rs_maxo"), font, 0, 15, allData[5], 
//             RedstoneFlightControlSet.transr("screen","rs_maxo_tip")));
        
//         Component[] modeDoc = new Component[]{
//             RedstoneFlightControlSet.transr("screen", "pider.noact"),
//             RedstoneFlightControlSet.transr("screen", "pider.none"),
//             RedstoneFlightControlSet.transr("screen", "pider.setshift")
//         };
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","pider.left_mode"), font, 0, modeDoc.length-1, allData[6], 
//             RedstoneFlightControlSet.transr("screen","pider.left_mode_tip")));
//         local_sliders.get(local_sliders.size()-1).setReplacementMsg(modeDoc);
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","pider.right_mode"), font, 0, modeDoc.length-1, allData[7], 
//             RedstoneFlightControlSet.transr("screen","pider.right_mode_tip")));
//         local_sliders.get(local_sliders.size()-1).setReplacementMsg(modeDoc);
        
//         Component[] toggleDoc = new Component[]{
//             RedstoneFlightControlSet.transr("screen", "pider.act_pres"),
//             RedstoneFlightControlSet.transr("screen", "pider.act_tog")
//         };
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","pider.left_tog"), font, 0, 1, allData[8], 
//             RedstoneFlightControlSet.transr("screen","pider.left_tog_tip")));
//         local_sliders.get(local_sliders.size()-1).setReplacementMsg(toggleDoc);
//         local_sliders.add(new SliderWidget(
//             RedstoneFlightControlSet.trans("screen","pider.right_tog"), font, 0, 1, allData[9], 
//             RedstoneFlightControlSet.transr("screen","pider.right_tog_tip")));
//         local_sliders.get(local_sliders.size()-1).setReplacementMsg(toggleDoc);
//         for(int i=brkPt; i<local_sliders.size(); i++){
//             addDoubleSlider.accept(local_sliders.get(i));
//         }
//     } 

//     @Override
//     protected short[] collectValues() {
//         short[] rtn = new short[local_sliders.size()]; 
//         for(int i=0; i<local_sliders.size(); i++){
//             rtn[i] = (short) local_sliders.get(i).getIntValue(); 
//         }
//         return rtn;
//     }

//     @Override
//     public void updateValues(){
//         super.updateValues();
//         short[] allData = menu.getData(); 
//         if(allData == null || allData.length < 10) return;
//         for(int i=0; i<local_sliders.size(); i++){
//             local_sliders.get(i).setValue(allData[i]);
//         }
//     }
// }