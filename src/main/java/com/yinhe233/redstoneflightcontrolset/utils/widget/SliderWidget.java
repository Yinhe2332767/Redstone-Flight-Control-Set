package com.yinhe233.redstoneflightcontrolset.utils.widget;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public class SliderWidget extends LabeledWidget {
    private final SliderInternal slider;

    public SliderWidget(int x, int y, int width, int height, String label, Font font, int min, int max, int initialValue, Component tooltip) {
        super(x, y, width, height, label, font, tooltip);
        this.slider = new SliderInternal(x, y + 12, width, height - 12, min, max, initialValue);
    }

    public SliderWidget(String label, Font font, int min, int max, int initialValue, Component tooltip){
        this(0,0,0,0,label,font,min,max,initialValue,tooltip);
    }

    public int getIntValue() {
        return slider.getIntValue();
    }

    public void setValue(int value) {
        slider.setValue(value);
    }

    // 🔥 同步位置和尺寸
    @Override
    public void setPosition(int x, int y) {
        super.setPosition(x, y);
        slider.setX(x);
        slider.setY(y + 12);
    }

    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        slider.setWidth(width);
    }

    @Override
    public void setHeight(int height) {
        super.setHeight(height);
        slider.setHeight(height - 12);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.drawString(font, label, getX(), getY(), 0xFFFFFF);
        slider.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return slider.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        return slider.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return slider.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void onRelease(double mouseX, double mouseY) {
        slider.onRelease(mouseX, mouseY);
    }

    public void setReplacementMsg(Component[] rpc){
        slider.setReplacementMsg(rpc);
    }

    // 内部滑块类
    private class SliderInternal extends AbstractSliderButton {
        private int intValue;
        private final int min, max;
        private Component[] replaceMentMsg;

        public SliderInternal(int x, int y, int width, int height, int min, int max, int initial) {
            super(x, y, width, height, Component.empty(), (initial - min) / (double) (max - min));
            if(max > min){
                this.min = min;
                this.max = max;
            }else if(min > max){
                this.min = max;
                this.max = min;
            }else{
                this.min = -1; 
                this.max = 1;
            }
            this.intValue = initial;
            replaceMentMsg = new Component[max-min+1];
            updateMessage();
        }

        protected void setReplacementMsg(Component[] replacemt){
            this.replaceMentMsg = replacemt; 
        }

        @Override
        protected void updateMessage() {
            int idx = intValue-min;
            if(idx < 0 || idx >= replaceMentMsg.length || replaceMentMsg[idx] == null){
                setMessage(Component.literal(String.valueOf(intValue)));
            }else{
                setMessage(replaceMentMsg[idx]);
            }
        }

        @Override
        protected void applyValue() {
            intValue = (int) Math.round(value * (max - min) + min);
            intValue = Math.clamp(intValue, min, max);
            updateMessage();
        }

        public int getIntValue() { return intValue; }
        public void setValue(int v) {
            intValue = Math.clamp(v, min, max);
            this.value = (intValue - min) / (double) (max - min);
            updateMessage();
        }
    }
}