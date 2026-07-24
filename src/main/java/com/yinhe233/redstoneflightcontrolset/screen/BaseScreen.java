package com.yinhe233.redstoneflightcontrolset.screen;

import com.yinhe233.redstoneflightcontrolset.RSFCConfig;
import com.yinhe233.redstoneflightcontrolset.RedstoneFlightControlSet;
import com.yinhe233.redstoneflightcontrolset.menu.BaseMenu;
import com.yinhe233.redstoneflightcontrolset.utils.MathHelper;
import com.yinhe233.redstoneflightcontrolset.utils.widget.InputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderAndInputWidget;
import com.yinhe233.redstoneflightcontrolset.utils.widget.SliderWidget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public abstract class BaseScreen<T extends BaseMenu<?>> extends AbstractContainerScreen<T> {
    protected int bgc = 0xFF616161; //BG default color
    protected int bdc = 0xFF878787; //Border default color
    protected int spc = 0xFF717171; //Split line default color

    protected List<InputWidget> inputs = new ArrayList<>();
    protected List<SliderWidget> sliders = new ArrayList<>();
    protected List<SliderWidget> doubleSliders = new ArrayList<>();
    protected List<SliderAndInputWidget> combined = new ArrayList<>();
    protected ArrayList<Integer> splitsAt = new ArrayList<>();
    protected boolean showPlayerInventory = true;

    protected static final int PADDING = 8;
    protected static final int WIDGET_WIDTH = 160;
    protected static final int WIDGET_HEIGHT = 28;
    protected static final int SPACING = 6;
    protected static final int SPLIT_WIDTH = 6;
    protected static final int LINE_HEIGHT = WIDGET_HEIGHT + SPACING;
    protected static final int COLUMN_WIDTH = WIDGET_WIDTH + SPACING;
    protected static final int TITLE_Y = 12;

    private int autoSavePeriod = Integer.MAX_VALUE; 
    private int autoSaveCount = 0;
    private boolean opened = false; 

    public BaseScreen(T menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176; // 初始值，后面会重新计算
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        this.clearWidgets(); // 清除所有已有控件
        buildWidgets(inputs::add, sliders::add, doubleSliders::add, combined::add);
        calculateAndLayout();
        if (showPlayerInventory) {
            int playerInvY = imageHeight - 58; 
            menu.addPlayerInventory(playerInvY);
        }
        menu.requestServer();
    }

    protected abstract void buildWidgets(Consumer<InputWidget> addInput,
                                         Consumer<SliderWidget> addSlider,
                                         Consumer<SliderWidget> addDoubleSlider,
                                         Consumer<SliderAndInputWidget> addCombined);

    @Override
    protected void containerTick(){ //autosave in case game crashes when entering
        autoSaveCount++; 
        if(autoSaveCount >= autoSavePeriod){
            menu.sendDataToServer(collectValues());
            autoSaveCount = 0;
        }
        super.containerTick();
    }

    private void calculateAndLayout() {
        // 1. 计算行数
        int inputRows = (inputs.size() + 2) / 3;
        int sliderRows = sliders.size();
        int doubleSliderRows = (doubleSliders.size()+1)/2; 
        int combinedRows = combined.size();

        int totalRows = inputRows + sliderRows + doubleSliderRows + combinedRows;
        if (inputRows > 0 && sliderRows > 0) totalRows++;
        if (sliderRows > 0 && combinedRows > 0) totalRows++;

        int contentHeight = totalRows * LINE_HEIGHT + (totalRows - 1) * 2;
        int contentWidth = Math.max(WIDGET_WIDTH * 3 + SPACING * 2, 64);

        int desiredWidth = contentWidth + PADDING * 2;
        int desiredHeight = contentHeight + PADDING * 2 + TITLE_Y; 
        if(this.showPlayerInventory) desiredHeight += 58 + TITLE_Y + 4; // 玩家背包区域
        desiredWidth = Math.max(64, desiredWidth); // 0 prevention
        desiredHeight = Math.max(64, desiredHeight);

        // 2. 获取屏幕尺寸
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        int screenHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();

        // 3. 计算缩放因子，使 GUI 适应屏幕（保留边距）
        float scaleX = (float)(screenWidth - 20) / desiredWidth;
        float scaleY = (float)(screenHeight - 20) / desiredHeight;
        float scale = Math.min(1.0f, Math.min(scaleX, scaleY));

        // 4. 应用缩放
        this.imageWidth = (int)(desiredWidth * scale);
        this.imageHeight = (int)(desiredHeight * scale);
        // 确保最小尺寸
        this.imageWidth = Math.max(this.imageWidth, desiredWidth/2);
        this.imageHeight = Math.max(this.imageHeight, desiredHeight/2);

        this.leftPos = (screenWidth - this.imageWidth) / 2;
        this.topPos = (screenHeight - this.imageHeight) / 2;

        // 5. 布局控件（使用缩放后的尺寸）
        int x = leftPos + (int)(PADDING * scale);
        int y = topPos + (int)(PADDING * scale) + TITLE_Y;
        int widgetWidth = (int)(WIDGET_WIDTH * scale);
        int widgetHeight = (int)(WIDGET_HEIGHT * scale);
        int spacing = (int)(SPACING * scale);
        int lineHeight = widgetHeight + spacing;

        // 6. 输入框（每行3个）
        int idx = 0;
        for (InputWidget widget : inputs) {
            int col = idx % 3;
            int row = idx / 3;
            idx++;
            if(widget == null) continue;
            widget.setPosition(x + col * (widgetWidth + spacing), y + row * lineHeight);
            widget.setWidth(widgetWidth);
            widget.setHeight(widgetHeight);
            addRenderableWidget(widget);
        }
        y += inputRows * lineHeight;
        if (inputRows > 0 && (doubleSliders.size() > 0 || sliders.size() > 0 || combined.size() > 0)) {
            y = addSplit(y); 
        }

        int fullWidth = widgetWidth * 3 + spacing * 2;
        // 7. 滑动条（每行1个，占满宽度）
        for (SliderWidget widget : sliders) {
            if(widget == null) {
                y += lineHeight;
                continue;
            }
            widget.setPosition(x, y);
            widget.setWidth(fullWidth);
            widget.setHeight(widgetHeight);
            addRenderableWidget(widget);
            y += lineHeight;
        }
        if (sliders.size() > 0 && (combined.size() > 0 || doubleSliders.size() > 0)) {
            y = addSplit(y);
        }

        // 7.5. double滑动条（每行2个，占满宽度）
        int halfWidth = fullWidth/2 - spacing;
        boolean left = false; 
        y -= lineHeight;
        for (SliderWidget widget : doubleSliders) {
            left = !left; 
            if(left) y += lineHeight;
            if(widget == null) continue;
            if(left){
                widget.setPosition(x, y);
            }else{
                widget.setPosition(x+halfWidth+2*spacing, y);
            }
            widget.setWidth(halfWidth);
            widget.setHeight(widgetHeight);
            addRenderableWidget(widget);
        }
        y += lineHeight; 
        if (doubleSliders.size() > 0 && combined.size() > 0) {
            y = addSplit(y);
        }

        // 8. 组合控件（每行1个，占满宽度）
        for (SliderAndInputWidget widget : combined) {
            if(widget == null) {
                y += lineHeight;
                continue;
            }
            widget.setPosition(x, y);
            widget.setWidth(fullWidth);
            widget.setHeight(widgetHeight);
            addRenderableWidget(widget);
            y += lineHeight;
        }
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, this.title, this.titleLabelX, this.titleLabelY, 4210752, false);
        if(showPlayerInventory){
            guiGraphics.drawString(this.font, this.playerInventoryTitle, this.inventoryLabelX, imageHeight - 58 - TITLE_Y, 4210752, false);
        }
    }

    private int addSplit(int y){ //Helper function
        this.splitsAt.add(y);
        return y+SPLIT_WIDTH;   
    }

    /** Do implement update widget values to menu.getData(). Super inits autoSavePeriod so do call super.updateValues() */
    public void updateValues(){
        this.autoSavePeriod = 20; 
    }

    @Override
    protected void clearWidgets() {
        this.inputs.clear();
        this.sliders.clear();
        this.combined.clear();
        this.splitsAt.clear();
        super.clearWidgets();
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = leftPos, y = topPos, w = imageWidth, h = imageHeight;
        if(!opened){
            try{
                bgc = Integer.parseUnsignedInt(MathHelper.rmvUnnes(RSFCConfig.MENU_BG.get()), 16); 
                bdc = Integer.parseUnsignedInt(MathHelper.rmvUnnes(RSFCConfig.MENU_BD.get()), 16);
                spc = Integer.parseUnsignedInt(MathHelper.rmvUnnes(RSFCConfig.MENU_SP.get()), 16);
            }catch(Exception e){
                RedstoneFlightControlSet.LOGGER.error("Invalid menu color format in config! Please enter 8-digit HEX value (as String) only. Proceeding with default.");
            }
        }
        opened = true;
        graphics.fill(x, y, x + w, y + h, bgc);
        graphics.fill(x, y, x + w, y + 1, bdc);
        graphics.fill(x, y + h - 1, x + w, y + h, bdc);
        graphics.fill(x, y, x + 1, y + h, bdc);
        graphics.fill(x + w - 1, y, x + w, y + h, bdc);
        for(int yi:this.splitsAt){
            graphics.fill(x+PADDING, yi, x+w-PADDING, yi+1, spc);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    public void onClose() {
        short[] collected = collectValues();
        menu.sendDataToServer(collected);
        super.onClose();
    }

    @Override
    public void removed(){
        this.clearWidgets();
        super.removed();
    }

    /**
     * pack info into short[] to be sent
     */
    protected abstract short[] collectValues();
}