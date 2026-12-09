package dev.weild;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class WeildClient implements ClientModInitializer {
    private static KeyBinding menuKey;
    private static KeyBinding zoomKey;
    private boolean zooming = false;
    private int savedFov = 70;
    private boolean fbApplied = false;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category cat = KeyBinding.Category.create(Identifier.of("weild", "main"));
        menuKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding("key.weild.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, cat));
        zoomKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding("key.weild.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, cat));

        HudElementRegistry.addLast(Identifier.of("weild", "hud"), new WeildHud());

        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient mc) {
        while (menuKey.wasPressed()) {
            if (mc.currentScreen == null) mc.setScreen(new WeildScreen());
        }
        if (mc.player == null) return;

        // Fullbright (client-side night vision, visual only)
        if (Weild.FULLBRIGHT.enabled) {
            var eff = mc.player.getStatusEffect(StatusEffects.NIGHT_VISION);
            if (eff == null || eff.getDuration() < 300) {
                mc.player.addStatusEffect(new StatusEffectInstance(
                        StatusEffects.NIGHT_VISION, 600, 0, false, false, false));
            }
            fbApplied = true;
        } else if (fbApplied) {
            mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
            fbApplied = false;
        }

        // Zoom (hold C)
        boolean want = Weild.ZOOM.enabled && zoomKey.isPressed() && mc.currentScreen == null;
        if (want && !zooming) {
            savedFov = mc.options.getFov().getValue();
            zooming = true;
        }
        if (want) {
            mc.options.getFov().setValue(30);
        } else if (zooming) {
            mc.options.getFov().setValue(savedFov);
            zooming = false;
        }
    }
}
