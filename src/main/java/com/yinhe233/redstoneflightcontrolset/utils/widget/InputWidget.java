package com.yinhe233.redstoneflightcontrolset.utils.widget;

import com.google.common.base.Predicate;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class InputWidget extends LabeledWidget { //Limit may not work as you'd think... 
    private final EditBox editBox;
    private int min, max; 

    public InputWidget(int x, int y, int width, int height, String label, Font font, int min, int max, int initialValue, Component tooltip) {
        super(x, y, width, height, label, font, tooltip);
        this.min = min; 
        this.max = max;
        this.editBox = new EditBox(font, x, y + 12, width, height - 12, Component.literal(label));
        this.editBox.setValue(String.valueOf(initialValue));
        this.editBox.setFilter(s -> s.matches("-?\\d*"));
        this.editBox.setMaxLength(4);
    }

    public InputWidget(String label, Font font, int min, int max, int initialValue, Component tooltip){
        this(0,0,0,0,label,font,min,max,initialValue,tooltip);
    }

    public int getIntValue() {
        try {
            int stuff =  Integer.parseInt(editBox.getValue());
            return Math.max(this.min, Math.min(this.max, stuff));
        } catch (NumberFormatException e) {
            return (this.min+this.max)/2;
        }
    }

    // 🔥 同步位置
    @Override
    public void setPosition(int x, int y) {
        super.setPosition(x, y);
        editBox.setX(x);
        editBox.setY(y + 12);
    }

    // 🔥 同步尺寸
    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        editBox.setWidth(width);
    }

    @Override
    public void setHeight(int height) {
        super.setHeight(height);
        editBox.setHeight(height - 12);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.drawString(font, label, getX(), getY(), 0xFFFFFF);
        editBox.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        this.setValue(this.getIntValue());
        return editBox.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        this.setValue(this.getIntValue());
        return editBox.charTyped(codePoint, modifiers);
    }

    @Override
    public void setFocused(boolean focused) {
        super.setFocused(focused);
        editBox.setFocused(focused);
    }

    @Override
    public boolean isFocused() {
        return editBox.isFocused();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return editBox.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button){
        return super.mouseReleased(mouseX, mouseY, button);
    }

    public void setFilter(Predicate<String> validator){
        this.editBox.setFilter(validator);
    }

    public void setMaxLength(int maxL){
        this.editBox.setMaxLength(maxL);
    }

    public void setValue(String val){
        this.editBox.setValue(val);
    }

    public void setValue(int val){
        this.editBox.setValue(Integer.toString(val));
    }
}