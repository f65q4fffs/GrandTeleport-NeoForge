package dev.codex.gtaliketeleport;

import dev.codex.gtaliketeleport.GtaLikeTeleportConfig.ZoomDimension;
import dev.codex.gtaliketeleport.config.AudioConfigPage;
import dev.codex.gtaliketeleport.config.ConfigPageContext;
import dev.codex.gtaliketeleport.config.DurationsConfigPage;
import dev.codex.gtaliketeleport.config.GeneralConfigPage;
import dev.codex.gtaliketeleport.config.IntegrationsConfigPage;
import dev.codex.gtaliketeleport.config.ZoomHeightsConfigPage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

public final class GtaLikeTeleportConfigScreen extends Screen {
    private static final int BACKDROP_COLOR = 0xAA0A0D12;
    private static final int PANEL_BG = 0xEE10141B;
    private static final int SIDEBAR_BG = 0xFF0C1016;
    private static final int BORDER_COLOR = 0x66FFFFFF;
    private static final int DIVIDER_COLOR = 0x33FFFFFF;
    private static final int HEADER_HEIGHT = 36;
    private static final int FOOTER_HEIGHT = 34;

    private final Screen parent;
    private Page currentPage = Page.GENERAL;
    private ZoomDimension selectedDimension = ZoomDimension.OVERWORLD;

    private int panelX;
    private int panelY;
    private int panelWidth;
    private int panelHeight;
    private int sidebarWidth;
    private int contentX;
    private int contentY;
    private int contentWidth;
    private int contentHeight;

    private int scrollY;
    private int maxScrollY;

    private final List<AbstractWidget> scrollWidgets = new ArrayList<>();
    private final List<Integer> scrollWidgetBaseY = new ArrayList<>();
    private final List<ConfigPageContext.DecorElement> scrollDecorations = new ArrayList<>();

    public GtaLikeTeleportConfigScreen(Screen parent) {
        super(Component.translatable("gtalike_teleport.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();
        computeLayout();
        buildStaticChrome();
        buildPageContent();
    }

    @Override
    protected void rebuildWidgets() {
        int savedScroll = this.scrollY;
        super.rebuildWidgets();
        this.scrollY = Math.max(0, Math.min(savedScroll, this.maxScrollY));
        applyScrollOffsets();
    }

    private void computeLayout() {
        this.panelWidth = Math.min(620, Math.max(320, this.width - 28));
        this.panelHeight = Math.min(390, Math.max(200, this.height - 24));
        this.panelX = (this.width - this.panelWidth) / 2;
        this.panelY = (this.height - this.panelHeight) / 2;
        this.sidebarWidth = this.panelWidth >= 440 ? 136 : 108;
        this.contentX = this.panelX + this.sidebarWidth + 14;
        this.contentY = this.panelY + HEADER_HEIGHT + 8;
        this.contentWidth = this.panelWidth - this.sidebarWidth - 32;
        this.contentHeight = this.panelHeight - HEADER_HEIGHT - FOOTER_HEIGHT - 16;
    }

    private void buildStaticChrome() {
        int tabX = this.panelX + 6;
        int tabWidth = this.sidebarWidth - 12;
        int tabY = this.panelY + HEADER_HEIGHT + 8;
        for (Page page : Page.values()) {
            final Page target = page;
            TabButton tabButton = new TabButton(
                    tabX, tabY, tabWidth, 26,
                    page.icon(),
                    Component.translatable(page.labelKey()),
                    () -> this.currentPage == target,
                    () -> {
                        if (this.currentPage != target) {
                            this.currentPage = target;
                            this.scrollY = 0;
                            rebuildWidgets();
                        }
                    }
            );
            addRenderableWidget(tabButton);
            tabY += 30;
        }

        int footerY = this.panelY + this.panelHeight - FOOTER_HEIGHT + 7;
        addRenderableWidget(Button.builder(
                        Component.translatable("gtalike_teleport.config.reset"),
                        button -> {
                            resetCurrentPage();
                            rebuildWidgets();
                        }
                )
                .bounds(this.panelX + this.sidebarWidth + 10, footerY, 108, 20)
                .build());

        addRenderableWidget(Button.builder(
                        Component.translatable("gui.done"),
                        button -> onClose()
                )
                .bounds(this.panelX + this.panelWidth - 102, footerY, 92, 20)
                .build());
    }

    private void buildPageContent() {
        this.scrollWidgets.clear();
        this.scrollWidgetBaseY.clear();
        this.scrollDecorations.clear();

        ConfigPageContext ctx = new ConfigPageContext(
                this.font,
                this.contentX,
                this.contentY + 2,
                this.contentWidth,
                this.scrollWidgets,
                this.scrollDecorations,
                this::rebuildWidgets
        );

        switch (this.currentPage) {
            case GENERAL -> GeneralConfigPage.build(ctx);
            case ZOOM_HEIGHTS -> ZoomHeightsConfigPage.build(ctx, this.selectedDimension, dim -> {
                this.selectedDimension = dim;
                this.scrollY = 0;
                rebuildWidgets();
            });
            case DURATIONS -> DurationsConfigPage.build(ctx);
            case AUDIO -> AudioConfigPage.build(ctx);
            case INTEGRATIONS -> IntegrationsConfigPage.build(ctx);
        }

        for (AbstractWidget widget : this.scrollWidgets) {
            this.scrollWidgetBaseY.add(widget.getY());
            addWidget(widget);
        }

        int totalContentHeight = Math.max(0, ctx.y() - this.contentY);
        this.maxScrollY = Math.max(0, totalContentHeight - this.contentHeight);
        this.scrollY = Math.max(0, Math.min(this.scrollY, this.maxScrollY));
        applyScrollOffsets();
    }

    private void resetCurrentPage() {
        switch (this.currentPage) {
            case GENERAL -> GeneralConfigPage.reset();
            case ZOOM_HEIGHTS -> ZoomHeightsConfigPage.reset(this.selectedDimension);
            case DURATIONS -> DurationsConfigPage.reset();
            case AUDIO -> AudioConfigPage.reset();
            case INTEGRATIONS -> IntegrationsConfigPage.reset();
        }
    }

    private void applyScrollOffsets() {
        for (int i = 0; i < this.scrollWidgets.size(); i++) {
            AbstractWidget widget = this.scrollWidgets.get(i);
            int baseY = this.scrollWidgetBaseY.get(i);
            widget.setY(baseY - this.scrollY);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollYDelta) {
        if (this.maxScrollY > 0 && isInsideContent(mouseX, mouseY)) {
            this.scrollY = (int) Math.max(0, Math.min(this.maxScrollY, this.scrollY - scrollYDelta * 22));
            applyScrollOffsets();
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollYDelta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (isInsideContent(mouseX, mouseY)) {
            for (AbstractWidget widget : this.scrollWidgets) {
                if (widget.visible && widget.mouseClicked(mouseX, mouseY, button)) {
                    setFocused(widget);
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        GuiEventListener focused = getFocused();
        if (focused instanceof AbstractWidget widget && this.scrollWidgets.contains(widget)) {
            if (widget.mouseDragged(mouseX, mouseY, button, dragX, dragY)) {
                return true;
            }
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        GuiEventListener focused = getFocused();
        if (focused instanceof AbstractWidget widget && this.scrollWidgets.contains(widget)) {
            widget.mouseReleased(mouseX, mouseY, button);
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private boolean isInsideContent(double mouseX, double mouseY) {
        return mouseX >= this.contentX - 8
                && mouseX <= this.panelX + this.panelWidth - 4
                && mouseY >= this.contentY
                && mouseY <= this.contentY + this.contentHeight;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, this.width, this.height, BACKDROP_COLOR);

        // Main panel frame
        g.fill(this.panelX, this.panelY, this.panelX + this.panelWidth, this.panelY + this.panelHeight, PANEL_BG);
        g.fill(this.panelX, this.panelY + HEADER_HEIGHT, this.panelX + this.sidebarWidth, this.panelY + this.panelHeight, SIDEBAR_BG);
        g.renderOutline(this.panelX, this.panelY, this.panelWidth, this.panelHeight, BORDER_COLOR);

        // Dividers
        g.fill(this.panelX, this.panelY + HEADER_HEIGHT, this.panelX + this.panelWidth, this.panelY + HEADER_HEIGHT + 1, DIVIDER_COLOR);
        g.fill(this.panelX + this.sidebarWidth, this.panelY + HEADER_HEIGHT, this.panelX + this.sidebarWidth + 1, this.panelY + this.panelHeight, DIVIDER_COLOR);
        g.fill(this.panelX + this.sidebarWidth, this.panelY + this.panelHeight - FOOTER_HEIGHT, this.panelX + this.panelWidth, this.panelY + this.panelHeight - FOOTER_HEIGHT + 1, DIVIDER_COLOR);

        // Header
        g.drawString(this.font, this.title, this.panelX + 12, this.panelY + 14, ConfigPageContext.TEXT_PRIMARY, false);
        Component activePageTitle = Component.translatable(this.currentPage.labelKey());
        int pageTitleW = this.font.width(activePageTitle);
        g.drawString(this.font, activePageTitle, this.panelX + this.panelWidth - pageTitleW - 12, this.panelY + 14, ConfigPageContext.ACCENT, false);

        // Render sidebar tabs and footer buttons
        super.render(g, mouseX, mouseY, partialTick);

        // Scrollable content area
        g.enableScissor(
                this.panelX + this.sidebarWidth + 2,
                this.contentY,
                this.panelX + this.panelWidth - 2,
                this.contentY + this.contentHeight
        );
        for (ConfigPageContext.DecorElement decor : this.scrollDecorations) {
            decor.render(g, this.font, this.scrollY);
        }
        int clampedMouseX = isInsideContent(mouseX, mouseY) ? mouseX : -9999;
        int clampedMouseY = isInsideContent(mouseX, mouseY) ? mouseY : -9999;
        for (AbstractWidget widget : this.scrollWidgets) {
            if (widget.getY() + widget.getHeight() >= this.contentY && widget.getY() <= this.contentY + this.contentHeight) {
                widget.render(g, clampedMouseX, clampedMouseY, partialTick);
            }
        }
        g.disableScissor();

        // Subtle scrollbar
        if (this.maxScrollY > 0) {
            int trackX = this.panelX + this.panelWidth - 7;
            int trackTop = this.contentY + 2;
            int trackHeight = Math.max(12, this.contentHeight - 4);
            g.fill(trackX, trackTop, trackX + 3, trackTop + trackHeight, 0x33FFFFFF);
            int thumbHeight = Math.max(18, (int) (trackHeight * (this.contentHeight / (double) (this.contentHeight + this.maxScrollY))));
            int thumbY = trackTop + (int) ((trackHeight - thumbHeight) * (this.scrollY / (double) this.maxScrollY));
            g.fill(trackX, thumbY, trackX + 3, thumbY + thumbHeight, ConfigPageContext.ACCENT);
        }
    }

    @Override
    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.setScreen(this.parent);
        }
    }

    private enum Page {
        GENERAL("gtalike_teleport.config.tab.general", new ItemStack(Items.COMPASS)),
        ZOOM_HEIGHTS("gtalike_teleport.config.tab.heights", new ItemStack(Items.SPYGLASS)),
        DURATIONS("gtalike_teleport.config.tab.durations", new ItemStack(Items.CLOCK)),
        AUDIO("gtalike_teleport.config.tab.audio", new ItemStack(Items.NOTE_BLOCK)),
        INTEGRATIONS("gtalike_teleport.config.tab.integrations", new ItemStack(Items.ENDER_PEARL));

        private final String labelKey;
        private final ItemStack icon;

        Page(String labelKey, ItemStack icon) {
            this.labelKey = labelKey;
            this.icon = icon;
        }

        String labelKey() {
            return labelKey;
        }

        ItemStack icon() {
            return icon;
        }
    }

    private static final class TabButton extends AbstractWidget {
        private final ItemStack icon;
        private final java.util.function.BooleanSupplier selected;
        private final Runnable onPress;

        TabButton(int x, int y, int width, int height, ItemStack icon, Component label, java.util.function.BooleanSupplier selected, Runnable onPress) {
            super(x, y, width, height, label);
            this.icon = icon.copy();
            this.selected = selected;
            this.onPress = onPress;
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
            this.onPress.run();
        }

        @Override
        protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
            boolean isSelected = selected.getAsBoolean();
            int bg = isSelected ? 0xFF1A2535 : (isHovered() ? 0xFF151C26 : 0x00000000);
            if (bg != 0) {
                g.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), bg);
            }
            if (isSelected) {
                g.fill(getX(), getY() + 2, getX() + 3, getY() + getHeight() - 2, ConfigPageContext.ACCENT);
            }
            g.renderItem(this.icon, getX() + 6, getY() + 5);
            int textColor = isSelected ? ConfigPageContext.TEXT_PRIMARY : ConfigPageContext.TEXT_MUTED;
            g.drawString(Minecraft.getInstance().font, getMessage(), getX() + 26, getY() + (getHeight() - 8) / 2, textColor, false);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output) {
            defaultButtonNarrationText(output);
        }
    }
}
