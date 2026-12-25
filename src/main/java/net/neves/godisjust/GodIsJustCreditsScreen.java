package net.neves.godisjust;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class GodIsJustCreditsScreen extends Screen {
    private final Screen parent;

    public GodIsJustCreditsScreen(Screen parent) {
        super(Text.literal("GodIsJust Credits"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(Text.literal("Voltar"), button -> { GodIsJustClient.playClick(); this.client.setScreen(parent); })
                .dimensions(this.width / 2 - 95, this.height / 2 + 35, 190, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Use a plain dark backdrop instead of the blur pipeline for Android compatibility.
        context.fill(0, 0, this.width, this.height, 0xD9000000);
        int cx = this.width / 2;
        int cy = this.height / 2;
        context.fill(cx - 125, cy - 55, cx + 125, cy + 75, 0xE6101420);
        context.fill(cx - 125, cy - 55, cx + 125, cy - 53, 0xFF258BFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("GOD IS JUST"), cx, cy - 35, 0xFFFFFFFF);
        Identifier avatar = Identifier.of("godisjust", "textures/credits/neves_profile.png");
        context.drawTexture(RenderPipelines.GUI_TEXTURED, avatar, cx - 83, cy - 12, 0.0F, 0.0F,
                48, 48, 248, 256, 248, 256, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Neves"), cx - 25, cy - 2, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Owner"), cx - 25, cy + 14, 0xFF65AFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
