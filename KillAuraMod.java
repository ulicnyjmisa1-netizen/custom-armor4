package com.example.killaura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KillAuraMod implements ClientModInitializer {
    public static KeyBinding toggleKey;
    public static KeyBinding guiKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.killauramod.toggle", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R, "category.killauramod"));

        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.killauramod.gui", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, "category.killauramod"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) KillAura.toggle();
            while (guiKey.wasPressed()) client.setScreen(new KillAuraScreen());
        });
    }
}
