package net.neves.godisjust;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class GodIsJustClient implements ClientModInitializer {
    private static KeyBinding openMenuKey;
    private static final KeyBinding.Category GOD_IS_JUST_CATEGORY =
            KeyBinding.Category.create(Identifier.of("godisjust", "main"));

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.godisjust.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                GOD_IS_JUST_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen instanceof GodIsJustScreen) {
                    client.setScreen(null);
                } else if (client.currentScreen == null) {
                    client.setScreen(new GodIsJustScreen());
                }
            }
        });

        System.out.println("[GodIsJust] Client initialized. Press Right Shift to open the menu.");
    }

    public static void showNotice(String message) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            client.player.sendMessage(Text.literal("[GodIsJust] " + message), true);
        }
    }
}
