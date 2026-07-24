package com.yinhe233.redstoneflightcontrolset.utils.widget;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

public class SliderAndInputWidget extends SliderWidget { //WIP. Still have problem sychronizing the two parts
    private final InputWidget editBox;
    private int totalWidth; 

    public SliderAndInputWidget(int x, int y, int width, int height, String label, Font font, int min, int max, int initialValue, Component tooltip) {
        super(label, font, min, max, initialValue, tooltip);
        this.totalWidth = width; 
        this.editBox = new InputWidget("", font, min, max, initialValue, tooltip);
        this.editBox.setFilter(s -> s.matches("-?\\d*"));
        this.editBox.setMaxLength(4);
    }

    public SliderAndInputWidget(String label, Font font, int min, int max, int initialValue, Component tooltip) {
        this(0,0,0,0,label,font,min,max,initialValue,tooltip);
    }

    public int getIntValue() {
        try {
            return editBox.getIntValue();
        } catch (NumberFormatException e) {
            return this.getIntValue();
        }
    }

    public void setValue(int value) {
        super.setValue(value);
        editBox.setValue(String.valueOf(value));
    }

    // 🔥 同步位置和尺寸
    @Override
    public void setPosition(int x, int y) {
        super.setPosition(x, y);
        editBox.setPosition(x + this.width + 4, y);
    }

    @Override
    public void setWidth(int width) {
        this.totalWidth = width; 
        int sliderWidth = (int) (width * 0.9);
        int editWidth = totalWidth - sliderWidth - 4;
        super.setWidth(sliderWidth);
        editBox.setWidth(editWidth);
        setPosition(getX(), getY());
    }

    @Override
    public void setHeight(int height) {
        super.setHeight(height);
        editBox.setHeight(height);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderWidget(graphics, mouseX, mouseY, partialTick);
        editBox.renderWidget(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return super.mouseClicked(mouseX, mouseY, button) || editBox.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        this.editBox.setValue(this.getIntValue());
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return editBox.keyPressed(keyCode, scanCode, modifiers) || super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        return editBox.charTyped(codePoint, modifiers) || super.charTyped(codePoint, modifiers);
    }

    @Override
    public void setFocused(boolean focused) {
        super.setFocused(focused);
        editBox.setFocused(focused);
    }
}