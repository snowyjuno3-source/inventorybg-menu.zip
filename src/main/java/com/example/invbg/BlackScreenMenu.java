package com.example.invbg;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Small menu with an On button and an Off button. */
public class BlackScreenMenu extends Screen {
    private final Screen parent;

    public BlackScreenMenu(Screen parent) {
        super(Component.literal("Inventory Black Screen"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = width / 2;
        int y = height / 2;
        addChoice("On", true, x - 102, y - 10);
        addChoice("Off", false, x + 2, y - 10);
        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .bounds(x - 50, y + 20, 100, 20).build());
    }

    // The current choice is greyed out, so you can see which one is picked.
    private void addChoice(String name, boolean value, int x, int y) {
        Button choice = Button.builder(Component.literal(name), button -> {
            Config.set(value);
            rebuildWidgets();
        }).bounds(x, y, 100, 20).build();
        choice.active = Config.blackScreen() != value;
        addRenderableWidget(choice);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 36, 0xFFFFFFFF);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
