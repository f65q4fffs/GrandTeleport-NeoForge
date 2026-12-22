package dev.codex.gtaliketeleport.config;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public final class ConfigPageContext {
    public static final int CARD_BG = 0xAA161A22;
    public static final int CARD_BORDER = 0x55FFFFFF;
    public static final int TEXT_PRIMARY = 0xFFF3F6FA;
    public static final int TEXT_MUTED = 0xFF9AA5B4;
    public static final int ACCENT = 0xFF3FA9F5;
    public static final int ON_BG = 0xFF1F6E43;
    public static final int ON_BORDER = 0xFF3AC478;
    public static final int OFF_BG = 0xFF3A3F4B;
    public static final int OFF_BORDER = 0xFF6B7385;

    private final Font font;
    private final int x;
    private final int width;
    private int cursorY;
    private final List<AbstractWidget> widgets;
    private final List<DecorElement> decorations;
    private final Runnable rebuildCallback;

    public ConfigPageContext(
            Font font,
            int x,
            int startY,
            int width,
            List<AbstractWidget> widgets,
            List<DecorElement> decorations,
            Runnable rebuildCallback
    ) {
        this.font = font;
        this.x = x;
        this.cursorY = startY;
        this.width = width;
        this.widgets = widgets;
        this.decorations = decorations;
        this.rebuildCallback = rebuildCallback;
    }

    public Font font() {
        return font;
    }

    public int x() {
        return x;
    }

    public int width() {
        return width;
    }

    public int y() {
        return cursorY;
    }

    public void space(int pixels) {
        cursorY += pixels;
    }

    public void rebuild() {
        rebuildCallback.run();
    }

    public <T extends AbstractWidget> T addWidget(T widget) {
        widgets.add(widget);
        return widget;
    }

    public void addSectionHeader(Component title, Component subtitle) {
        int top = cursorY;
        decorations.add((g, f, scrollY) -> {
            int drawY = top - scrollY;
            g.drawString(f, title, x, drawY, ACCENT, false);
            if (subtitle != null) {
                g.drawString(f, subtitle, x, drawY + 12, TEXT_MUTED, false);
            }
            int lineY = drawY + (subtitle != null ? 24 : 13);
            g.fill(x, lineY, x + width, lineY + 1, 0x33FFFFFF);
        });
        cursorY += (subtitle != null ? 30 : 19);
    }

    public void addCardBackground(int startY, int endY) {
        int cardX = x - 6;
        int cardW = width + 12;
        decorations.add((g, f, scrollY) -> {
            int y0 = startY - scrollY;
            int y1 = endY - scrollY;
            g.fill(cardX, y0, cardX + cardW, y1, CARD_BG);
            g.renderOutline(cardX, y0, cardW, y1 - y0, CARD_BORDER);
        });
    }

    public void addToggleRow(Component label, Component tooltip, boolean value, Consumer<Boolean> onToggle) {
        int rowTop = cursorY;
        int rowHeight = 28;
        int buttonWidth = Math.min(82, Math.max(62, width / 4));
        int buttonX = x + width - buttonWidth - 6;
        int buttonY = rowTop + 4;

        addCardBackground(rowTop, rowTop + rowHeight);
        decorations.add((g, f, scrollY) -> {
            int drawY = rowTop - scrollY + (rowHeight - f.lineHeight) / 2;
            g.drawString(f, label, x + 6, drawY, TEXT_PRIMARY, false);
        });

        ToggleButton button = new ToggleButton(buttonX, buttonY, buttonWidth, 20, () -> value, () -> {
            onToggle.accept(!value);
            rebuildCallback.run();
        });
        if (tooltip != null) {
            button.setTooltip(Tooltip.create(tooltip));
        }
        addWidget(button);
        cursorY += rowHeight + 5;
    }

    public void addActionRow(Component label, Component buttonLabel, Component tooltip, Runnable onPress) {
        int rowTop = cursorY;
        int rowHeight = 28;
        int buttonWidth = Math.min(130, Math.max(84, width / 3));
        int buttonX = x + width - buttonWidth - 6;
        int buttonY = rowTop + 4;

        addCardBackground(rowTop, rowTop + rowHeight);
        decorations.add((g, f, scrollY) -> {
            int drawY = rowTop - scrollY + (rowHeight - f.lineHeight) / 2;
            g.drawString(f, label, x + 6, drawY, TEXT_PRIMARY, false);
        });

        Button button = Button.builder(buttonLabel, b -> onPress.run())
                .bounds(buttonX, buttonY, buttonWidth, 20)
                .build();
        if (tooltip != null) {
            button.setTooltip(Tooltip.create(tooltip));
        }
        addWidget(button);
        cursorY += rowHeight + 5;
    }

    public void addHint(Component text) {
        int top = cursorY;
        decorations.add((g, f, scrollY) -> g.drawString(f, text, x + 2, top - scrollY, TEXT_MUTED, false));
        cursorY += 13;
    }

    public EditBox addLabeledNumberField(Component label, String initialValue, Component tooltip, Consumer<String> onValidSubmit) {
        int rowTop = cursorY;
        int rowHeight = 28;
        int fieldWidth = Math.min(72, Math.max(54, width / 4));
        int fieldX = x + width - fieldWidth - 6;
        int fieldY = rowTop + 4;

        addCardBackground(rowTop, rowTop + rowHeight);
        decorations.add((g, f, scrollY) -> {
            int drawY = rowTop - scrollY + (rowHeight - f.lineHeight) / 2;
            g.drawString(f, label, x + 6, drawY, TEXT_PRIMARY, false);
        });

        EditBox box = new EditBox(font, fieldX, fieldY, fieldWidth, 20, label);
        box.setMaxLength(8);
        box.setValue(initialValue);
        box.setResponder(onValidSubmit);
        if (tooltip != null) {
            box.setTooltip(Tooltip.create(tooltip));
        }
        addWidget(box);
        cursorY += rowHeight + 5;
        return box;
    }

    public interface DecorElement {
        void render(GuiGraphics graphics, Font font, int scrollY);
    }

    public static final class ToggleButton extends AbstractWidget {
        private final BooleanSupplier state;
        private final Runnable onToggle;

        public ToggleButton(int x, int y, int width, int height, BooleanSupplier state, Runnable onToggle) {
            super(x, y, width, height, Component.empty());
            this.state = state;
            this.onToggle = onToggle;
        }

        @Override
        public void onClick(double mouseX, double mouseY) {
            if (this.active) {
                this.onToggle.run();
            }
        }

        @Override
        protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
            boolean on = state.getAsBoolean();
            int bg = on ? (isHovered() ? 0xFF288954 : ON_BG) : (isHovered() ? 0xFF4A5060 : OFF_BG);
            int border = on ? ON_BORDER : OFF_BORDER;
            g.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), bg);
            g.renderOutline(getX(), getY(), getWidth(), getHeight(), border);
            String label = on ? "ON" : "OFF";
            int textX = getX() + (getWidth() - net.minecraft.client.Minecraft.getInstance().font.width(label)) / 2;
            int textY = getY() + (getHeight() - 8) / 2;
            g.drawString(net.minecraft.client.Minecraft.getInstance().font, label, textX, textY, TEXT_PRIMARY, false);
        }

        @Override
        protected void updateWidgetNarration(net.minecraft.client.gui.narration.NarrationElementOutput output) {
            defaultButtonNarrationText(output);
        }
    }
}
