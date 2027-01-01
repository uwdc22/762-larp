package com.uwdc.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Client762Screen extends Screen {
    private static final int RED = 0xFFE02028;
    private static final int PANEL = 0xF20A0A0C;
    private static final int CARD = 0xFF151518;
    private static final int MUTED = 0xFFAAAAB0;
    private static final String[] CATEGORIES = {"Combat", "Movement", "Render", "Player", "World", "Misc"};
    private static final Map<String, Boolean> MODULES = new LinkedHashMap<>();
    private String selected = "Combat";

    static {
        MODULES.put("Sprint indicator", false);
        MODULES.put("Fullbright indicator", false);
        MODULES.put("Coordinates HUD", true);
        MODULES.put("FPS counter", true);
        MODULES.put("Keystrokes HUD", false);
        MODULES.put("Armor HUD", false);
    }

    public Client762Screen() {
        super(Text.literal("Client Menu"));
    }

    @Override
    protected void init() {
        clearChildren();
        int left = Math.max(12, (width - 620) / 2);
        int top = Math.max(12, (height - 390) / 2);
        int sidebar = left + 14;
        int y = top + 82;

        for (String category : CATEGORIES) {
            final String choice = category;
            addDrawableChild(ButtonWidget.builder(Text.literal(category), button -> {
                selected = choice;
                clearAndInit();
            }).dimensions(sidebar, y, 132, 25).build());
            y += 32;
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), button -> close())
                .dimensions(left + 535, top + 12, 70, 22).build());

        int moduleY = top + 112;
        for (Map.Entry<String, Boolean> entry : MODULES.entrySet()) {
            String name = entry.getKey();
            addDrawableChild(ButtonWidget.builder(Text.literal(name + "  [" + (entry.getValue() ? "ON" : "OFF") + "]"), button -> {
                MODULES.put(name, !MODULES.get(name));
                clearAndInit();
            }).dimensions(left + 190, moduleY, 390, 28).build());
            moduleY += 38;
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = Math.max(12, (width - 620) / 2);
        int top = Math.max(12, (height - 390) / 2);
        int right = left + 620;
        int bottom = top + 390;

        context.fill(left, top, right, bottom, PANEL);
        context.fill(left, top, right, top + 4, RED);
        context.fill(left, top + 4, left + 164, bottom, 0xFF101013);
        context.fill(left + 164, top + 4, left + 166, bottom, 0xFF3A1114);
        context.fill(left + 180, top + 72, right - 16, bottom - 16, CARD);
        context.drawText(textRenderer, "CLIENT MENU", left + 18, top + 20, 0xFFFFFFFF, false);
        context.drawText(textRenderer, "Minecraft 1.21.11  |  Fabric", left + 18, top + 43, MUTED, false);
        context.drawText(textRenderer, selected.toUpperCase(), left + 196, top + 88, RED, false);
        context.drawText(textRenderer, "Right Shift  -  toggle menu", left + 18, bottom - 24, MUTED, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
