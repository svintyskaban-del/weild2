package dev.weild;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.Comparator;
import java.util.List;

public class WeildHud implements HudElement {
    @Override
    public void render(DrawContext c, RenderTickCounter tick) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        TextRenderer tr = mc.textRenderer;
        int accent = Weild.accent;

        if (Weild.WATERMARK.enabled) {
            String name = "Weild";
            String rest = " | spookytime";
            int w = tr.getWidth(name + rest) + 10;
            c.fill(4, 4, 4 + w, 18, 0xB0101014);
            c.fill(4, 4, 6, 18, accent);
            c.drawTextWithShadow(tr, name, 10, 8, accent);
            c.drawTextWithShadow(tr, rest, 10 + tr.getWidth(name), 8, 0xFFAAAAAA);
        }

        int y = c.getScaledWindowHeight() - 12;
        if (Weild.COORDS.enabled) {
            String s = "XYZ " + mc.player.getBlockX() + " " + mc.player.getBlockY() + " " + mc.player.getBlockZ();
            c.drawTextWithShadow(tr, s, 6, y, 0xFFFFFFFF);
            y -= 11;
        }
        if (Weild.FPS.enabled) {
            c.drawTextWithShadow(tr, mc.getCurrentFps() + " FPS", 6, y, accent);
        }

        if (Weild.MODULELIST.enabled) {
            List<Module> on = Weild.MODULES.stream()
                    .filter(m -> m.enabled)
                    .sorted(Comparator.comparingInt((Module m) -> tr.getWidth(m.name)).reversed())
                    .toList();
            int sw = c.getScaledWindowWidth();
            int ry = 4;
            for (Module m : on) {
                int w = tr.getWidth(m.name);
                c.fill(sw - w - 10, ry, sw - 2, ry + 11, 0xA0101014);
                c.fill(sw - 4, ry, sw - 2, ry + 11, accent);
                c.drawTextWithShadow(tr, m.name, sw - w - 7, ry + 2, accent);
                ry += 11;
            }
        }
    }
}
