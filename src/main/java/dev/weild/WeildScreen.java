package dev.weild;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class WeildScreen extends Screen {
    private static final int PW = 240, ROW = 24, GAP = 4;
    private int px, py, ph;

    public WeildScreen() { super(Text.literal("Weild")); }

    private static void rect(DrawContext c, int x, int y, int w, int h, int col) {
        c.fill(x + 1, y, x + w - 1, y + h, col);
        c.fill(x, y + 1, x + w, y + h - 1, col);
    }

    @Override
    protected void init() {
        int n = Weild.MODULES.size();
        ph = 44 + n * (ROW + GAP) + 44;
        px = (width - PW) / 2;
        py = (height - ph) / 2;
        int y = py + 38;
        for (Module m : Weild.MODULES) {
            addDrawableChild(new ModuleButton(px + 10, y, PW - 20, ROW, m));
            y += ROW + GAP;
        }
        int sx = px + 10;
        for (int color : Weild.ACCENTS) {
            addDrawableChild(new Swatch(sx, py + ph - 26, 20, 14, color));
            sx += 24;
        }
    }

    @Override
    public void renderBackground(DrawContext c, int mx, int my, float d) {
        c.fill(0, 0, width, height, 0x88000000);
    }

    @Override
    public void render(DrawContext c, int mx, int my, float d) {
        rect(c, px - 1, py - 1, PW + 2, ph + 2, Weild.accent);
        rect(c, px, py, PW, ph, 0xF2121216);
        c.fill(px + 10, py + 30, px + PW - 10, py + 31, 0x30FFFFFF);
        c.drawTextWithShadow(textRenderer, "Weild", px + 12, py + 11, Weild.accent);
        c.drawTextWithShadow(textRenderer, "visuals", px + 12 + textRenderer.getWidth("Weild "), py + 11, 0xFF888888);
        c.drawTextWithShadow(textRenderer, "Accent", px + 12, py + ph - 38, 0xFF888888);
        super.render(c, mx, my, d);
    }

    @Override
    public boolean shouldPause() { return false; }

    private static class ModuleButton extends ButtonWidget {
        private final Module m;
        private float anim;

        ModuleButton(int x, int y, int w, int h, Module m) {
            super(x, y, w, h, Text.literal(m.name), b -> m.toggle(), DEFAULT_NARRATION_SUPPLIER);
            this.m = m;
            this.anim = m.enabled ? 1f : 0f;
        }

        @Override
        public void renderWidget(DrawContext c, int mx, int my, float d) {
            anim += ((m.enabled ? 1f : 0f) - anim) * 0.25f;
            int bg = isHovered() ? 0xFF24242C : 0xFF1B1B21;
            rect(c, getX(), getY(), getWidth(), getHeight(), bg);
            var tr = MinecraftClient.getInstance().textRenderer;
            c.drawTextWithShadow(tr, m.name, getX() + 8, getY() + 4, Weild.lerpColor(0xFFAAAAAA, 0xFFFFFFFF, anim));
            c.drawTextWithShadow(tr, m.description, getX() + 8, getY() + 14 - 1, 0xFF666666);
            int tw = 26, th = 12;
            int tx = getX() + getWidth() - tw - 8, ty = getY() + (getHeight() - th) / 2;
            rect(c, tx, ty, tw, th, Weild.lerpColor(0xFF3A3A44, Weild.accent, anim));
            int kx = tx + 2 + (int) ((tw - th) * anim);
            rect(c, kx, ty + 2, th - 4, th - 4, 0xFFFFFFFF);
        }
    }

    private static class Swatch extends ButtonWidget {
        private final int color;

        Swatch(int x, int y, int w, int h, int color) {
            super(x, y, w, h, Text.literal(""), b -> Weild.accent = color, DEFAULT_NARRATION_SUPPLIER);
            this.color = color;
        }

        @Override
        public void renderWidget(DrawContext c, int mx, int my, float d) {
            if (Weild.accent == color) rect(c, getX() - 2, getY() - 2, getWidth() + 4, getHeight() + 4, 0xFFFFFFFF);
            rect(c, getX(), getY(), getWidth(), getHeight(), color);
        }
    }
}
