package com.example.killaura;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class KillAuraScreen extends Screen {
    private boolean waitingForBind = false;

    public KillAuraScreen() {
        super(Text.literal("KillAura Menu"));
    }

    @Override
    protected void init() {
        int cx = width / 2;
        int cy = height / 2;

        addDrawableChild(ButtonWidget.builder(moduleLabel(), button -> {
            KillAura.toggle();
            button.setMessage(moduleLabel());
        }).dimensions(cx - 100, cy - 55, 200, 24).build());

        addDrawableChild(ButtonWidget.builder(bindLabel(), button -> {
            waitingForBind = true;
            button.setMessage(Text.literal("Нажми новую клавишу..."));
        }).dimensions(cx - 100, cy - 20, 200, 24).build());
    }

    private Text moduleLabel() {
        return Text.literal("KillAura: " + (KillAura.enabled ? "ON" : "OFF"));
    }

    private Text bindLabel() {
        return Text.literal("Бинд: " + currentBindName() + "  |  Изменить");
    }

    private String currentBindName() {
        return KillAuraMod.toggleKey.getBoundKeyLocalizedText().getString();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Right-clicking the module row also opens the bind picker.
        int cx = width / 2;
        int cy = height / 2;
        if (button == 1 && mouseX >= cx - 100 && mouseX <= cx + 100
                && mouseY >= cy - 55 && mouseY <= cy - 31) {
            waitingForBind = true;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (waitingForBind) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                waitingForBind = false;
                return true;
            }
            KeyBinding key = KillAuraMod.toggleKey;
            key.setBoundKey(InputUtil.fromKeyCode(keyCode, scanCode));
            KeyBinding.updateKeysByCode();
            waitingForBind = false;
            clearAndInit();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFF);
        context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal(waitingForBind
                        ? "Нажми клавишу для бинда (ESC — отмена)"
                        : "ПКМ по KillAura — изменить бинд"),
                width / 2, height - 48, 0xB080FF);
        context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("KillAura  |  Бинд: " + currentBindName()),
                width / 2, height - 28, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
