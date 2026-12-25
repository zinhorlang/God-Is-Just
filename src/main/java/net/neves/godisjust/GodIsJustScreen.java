package net.neves.godisjust;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class GodIsJustScreen extends Screen {
    private boolean hudDemo = false;
    private boolean cosmeticsDemo = false;
    private boolean animationsDemo = false;
    private long openedAt;

    public GodIsJustScreen() {
        super(Text.literal("God Is Just"));
        this.openedAt = System.currentTimeMillis();
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 54;
        int buttonWidth = 190;
        int left = centerX - buttonWidth / 2;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD: " + (hudDemo ? "ON" : "OFF")),
                button -> {
                    GodIsJustClient.playClick();
                    hudDemo = !hudDemo;
                    button.setMessage(Text.literal("HUD: " + (hudDemo ? "ON" : "OFF")));
                    GodIsJustClient.showNotice("HUD demo " + (hudDemo ? "ativado" : "desativado"));
                }).dimensions(left, startY, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Cosméticos: " + (cosmeticsDemo ? "ON" : "OFF")),
                button -> {
                    GodIsJustClient.playClick();
                    cosmeticsDemo = !cosmeticsDemo;
                    button.setMessage(Text.literal("Cosméticos: " + (cosmeticsDemo ? "ON" : "OFF")));
                    GodIsJustClient.showNotice("Cosméticos: protótipo de interface");
                }).dimensions(left, startY + 25, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Animações: " + (animationsDemo ? "ON" : "OFF")),
                button -> {
                    GodIsJustClient.playClick();
                    animationsDemo = !animationsDemo;
                    button.setMessage(Text.literal("Animações: " + (animationsDemo ? "ON" : "OFF")));
                    GodIsJustClient.showNotice("Animações: protótipo de interface");
                }).dimensions(left, startY + 50, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Som dos botões: " + (GodIsJustClient.clickSounds ? "ON" : "OFF")),
                button -> {
                    GodIsJustClient.clickSounds = !GodIsJustClient.clickSounds;
                    button.setMessage(Text.literal("Som dos botões: " + (GodIsJustClient.clickSounds ? "ON" : "OFF")));
                    GodIsJustClient.playClick();
                    GodIsJustClient.showNotice("Som dos botões " + (GodIsJustClient.clickSounds ? "ativado" : "desativado"));
                }).dimensions(left, startY + 75, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Créditos"),
                button -> { GodIsJustClient.playClick(); this.client.setScreen(new GodIsJustCreditsScreen(this)); }
        ).dimensions(left, startY + 100, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Fechar"),
                button -> { GodIsJustClient.playClick(); this.close(); }
        ).dimensions(left, startY + 125, buttonWidth, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Avoid Minecraft's background blur pipeline: some Android/OpenGL
        // launchers can throw "Can only blur once per frame" when opening screens.
        context.fill(0, 0, this.width, this.height, 0xD9000000);
        int centerX = this.width / 2;
        float progress = Math.min(1.0F, (System.currentTimeMillis() - openedAt) / 220.0F);
        int panelWidth = 250;
        int panelHeight = 225;
        int x = centerX - panelWidth / 2;
        int y = this.height / 2 - 83 + Math.round((1.0F - progress) * 18.0F);

        int alpha = Math.min(255, Math.round(progress * 230.0F));
        context.fill(x, y, x + panelWidth, y + panelHeight, (alpha << 24) | 0x00101420);
        context.fill(x, y, x + panelWidth, y + 2, (Math.min(255, Math.round(progress * 255.0F)) << 24) | 0x00258BFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("GOD IS JUST"), centerX, y + 12, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Client  •  1.21.11"), centerX, y + 27, 0xFF9BBDEB);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
