package com.yinhe233.redstoneflightcontrolset.utils.widget;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;

public abstract class LabeledWidget extends AbstractWidget {
    protected final String label;
    protected final Font font;

    public LabeledWidget(int x, int y, int width, int height, String label, Font font, Component tooltip) {
        super(x, y, width, height, Component.literal(label));
        this.label = label;
        this.font = font;
        this.visible = true;
        this.active = true;
        this.setTooltip(Tooltip.create(tooltip));
    }

    public LabeledWidget(String label, Font font, Component tooltip){
        this(0,0,0,0,label,font,tooltip);
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // 子类重写
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {}

}