package net.neves.godisjust;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.List;
import java.util.IdentityHashMap;
import java.util.Map;

public final class GodIsJustScreen extends Screen {
    private enum Tab { HOME, HUD, COSMETICS, ANIMATIONS }
    private Tab tab = Tab.HOME;
    private final List<ButtonWidget> animatedButtons = new ArrayList<>();
    private final Map<ButtonWidget, Integer> originalButtonY = new IdentityHashMap<>();
    private long openedAt;
    private int panelX;
    private int panelY;
    private int panelWidth = 330;
    private int panelHeight = 230;

    public GodIsJustScreen() {
        super(Text.literal("God Is Just"));
        openedAt = System.currentTimeMillis();
    }

    @Override
    protected void init() {
        animatedButtons.clear();
        originalButtonY.clear();
        panelX = (width - panelWidth) / 2;
        panelY = (height - panelHeight) / 2;
        int navY = panelY + 48;
        addButton("Início", panelX + 12, navY, 72, () -> changeTab(Tab.HOME));
        addButton("HUD", panelX + 88, navY, 54, () -> changeTab(Tab.HUD));
        addButton("Cosméticos", panelX + 146, navY, 88, () -> changeTab(Tab.COSMETICS));
        addButton("Animações", panelX + 238, navY, 80, () -> changeTab(Tab.ANIMATIONS));
        buildTabButtons();
        addButton("Créditos", panelX + 12, panelY + panelHeight - 34, 90,
                () -> client.setScreen(new GodIsJustCreditsScreen(this)));
        addButton("Fechar", panelX + panelWidth - 102, panelY + panelHeight - 34, 90, this::close);
    }

    private void addButton(String label, int x, int y, int w, Runnable action) {
        ButtonWidget b = ButtonWidget.builder(Text.literal(label), button -> {
            GodIsJustClient.playClick();
            action.run();
        }).dimensions(x, y, w, 20).build();
        animatedButtons.add(b);
        originalButtonY.put(b, y);
        addDrawableChild(b);
    }

    private void changeTab(Tab next) {
        tab = next;
        openedAt = System.currentTimeMillis();
        clearAndInit();
    }

    private void buildTabButtons() {
        int x = panelX + 22;
        int y = panelY + 91;
        switch (tab) {
            case HOME -> {
                addButton("Abrir configurações do HUD", x, y, 286, () -> changeTab(Tab.HUD));
                addButton("Ver cosméticos", x, y + 27, 286, () -> changeTab(Tab.COSMETICS));
                addButton("Configurar animações", x, y + 54, 286, () -> changeTab(Tab.ANIMATIONS));
                addButton("Fundo anterior", x, y + 81, 137, () -> cycleBackground(-1));
                addButton("Próximo fundo", x + 149, y + 81, 137, () -> cycleBackground(1));
            }
            case HUD -> addButton("HUD: " + (GodIsJustConfig.hudEnabled ? "ON" : "OFF"), x, y, 286, () -> {
                GodIsJustConfig.hudEnabled = !GodIsJustConfig.hudEnabled;
                GodIsJustConfig.save(); changeTab(Tab.HUD);
                GodIsJustClient.showNotice("HUD " + (GodIsJustConfig.hudEnabled ? "ativado" : "desativado"));
            });
            case COSMETICS -> {
                addButton("Cosmético: Nenhum", x, y, 286, () -> selectCosmetic("Nenhum"));
                addButton("Cosmético: Capa (visual em desenvolvimento)", x, y + 27, 286, () -> selectCosmetic("Capa"));
                addButton("Cosmético: Chapéu (visual em desenvolvimento)", x, y + 54, 286, () -> selectCosmetic("Chapéu"));
            }
            case ANIMATIONS -> {
                addButton("Animações: " + (GodIsJustConfig.animationsEnabled ? "ON" : "OFF"), x, y, 286, () -> {
                    GodIsJustConfig.animationsEnabled = !GodIsJustConfig.animationsEnabled;
                    GodIsJustConfig.save(); changeTab(Tab.ANIMATIONS);
                });
                addButton("Som dos botões: " + (GodIsJustConfig.clickSounds ? "ON" : "OFF"), x, y + 27, 286, () -> {
                    GodIsJustConfig.clickSounds = !GodIsJustConfig.clickSounds;
                    GodIsJustConfig.save(); changeTab(Tab.ANIMATIONS);
                });
            }
        }
    }

    private void cycleBackground(int direction) {
        GodIsJustConfig.backgroundIndex = Math.floorMod(GodIsJustConfig.backgroundIndex + direction, 4);
        GodIsJustConfig.save();
        GodIsJustClient.showNotice("Banner " + (GodIsJustConfig.backgroundIndex + 1) + " selecionado");
        changeTab(Tab.HOME);
    }

    private void selectCosmetic(String value) {
        GodIsJustConfig.cosmetic = value;
        GodIsJustConfig.save();
        GodIsJustClient.showNotice("Seleção salva: " + value);
        changeTab(Tab.COSMETICS);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        Identifier[] banners = new Identifier[] {
                Identifier.of("godisjust", "textures/backgrounds/banner_1.png"),
                Identifier.of("godisjust", "textures/backgrounds/banner_2.png"),
                Identifier.of("godisjust", "textures/backgrounds/banner_3.png"),
                Identifier.of("godisjust", "textures/backgrounds/banner_4.png")
        };
        int banner = Math.floorMod(GodIsJustConfig.backgroundIndex, banners.length);
        int textureHeight = banner == 2 ? 807 : 864;
        // Preserve the exact original banner proportions and show the complete image.
        float scale = Math.min(width / 1536.0F, height / (float) textureHeight);
        int drawWidth = Math.round(1536 * scale);
        int drawHeight = Math.round(textureHeight * scale);
        int drawX = (width - drawWidth) / 2;
        int drawY = (height - drawHeight) / 2;
        context.fill(0, 0, width, height, 0xFF000000);
        context.drawTexture(RenderPipelines.GUI_TEXTURED, banners[banner], drawX, drawY, 0.0F, 0.0F,
                drawWidth, drawHeight, 1536, textureHeight, 1536, textureHeight, 0xFFFFFFFF);
        float t = Math.min(1.0F, (System.currentTimeMillis() - openedAt) / 360.0F);
        float eased = 1.0F - (float)Math.pow(1.0F - t, 3.0);
        int slide = GodIsJustConfig.animationsEnabled ? Math.round((1.0F - eased) * 42.0F) : 0;
        int x = panelX;
        int y = panelY + slide;
        context.fill(x - 1, y - 1, x + panelWidth + 1, y + panelHeight + 1, 0xFF258BFF);
        context.fill(x, y, x + panelWidth, y + panelHeight, 0xF0101420);
        context.fill(x, y, x + panelWidth, y + 3, 0xFF258BFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("GOD IS JUST"), width / 2, y + 13, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Fabric 1.21.11  •  Right Shift"), width / 2, y + 28, 0xFF9BBDEB);
        String heading = switch (tab) {
            case HOME -> "Painel principal";
            case HUD -> "Personalização do HUD";
            case COSMETICS -> "Cosméticos";
            case ANIMATIONS -> "Animações e interface";
        };
        context.drawTextWithShadow(textRenderer, Text.literal(heading), x + 18, y + 77, 0xFFFFFFFF);
        if (tab == Tab.HUD) context.drawTextWithShadow(textRenderer, Text.literal("Estado salvo: " + (GodIsJustConfig.hudEnabled ? "Ativo" : "Desativado")), x + 22, y + 122, 0xFFB7C9E8);
        if (tab == Tab.COSMETICS) {
            context.drawTextWithShadow(textRenderer, Text.literal("Selecionado: " + GodIsJustConfig.cosmetic), x + 22, y + 174, 0xFFB7C9E8);
            context.drawTextWithShadow(textRenderer, Text.literal("Renderização no personagem ainda não implementada."), x + 22, y + 188, 0xFFFFC76B);
        }
        if (tab == Tab.ANIMATIONS) context.drawTextWithShadow(textRenderer, Text.literal("Entrada com slide e easing: " + (GodIsJustConfig.animationsEnabled ? "Ativa" : "Desativada")), x + 22, y + 142, 0xFFB7C9E8);
        // Move widgets with the panel so the opening animation applies to the complete menu.
        for (ButtonWidget button : animatedButtons) {
            button.setY(originalButtonY.getOrDefault(button, button.getY()) + slide);
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override public boolean shouldPause() { return false; }
}
