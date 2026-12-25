package net.neves.godisjust;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Small persistent client configuration. */
public final class GodIsJustConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("godisjust.properties");
    public static boolean hudEnabled = true;
    public static boolean animationsEnabled = true;
    public static boolean clickSounds = true;
    public static String cosmetic = "Nenhum";
    public static int backgroundIndex = 0;

    private GodIsJustConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) return;
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            hudEnabled = Boolean.parseBoolean(p.getProperty("hud", "true"));
            animationsEnabled = Boolean.parseBoolean(p.getProperty("animations", "true"));
            clickSounds = Boolean.parseBoolean(p.getProperty("clickSounds", "true"));
            cosmetic = p.getProperty("cosmetic", "Nenhum");
            backgroundIndex = Math.floorMod(Integer.parseInt(p.getProperty("backgroundIndex", "0")), 4);
        } catch (IOException e) {
            System.err.println("[GodIsJust] Could not load config: " + e.getMessage());
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("hud", Boolean.toString(hudEnabled));
        p.setProperty("animations", Boolean.toString(animationsEnabled));
        p.setProperty("clickSounds", Boolean.toString(clickSounds));
        p.setProperty("cosmetic", cosmetic);
        p.setProperty("backgroundIndex", Integer.toString(backgroundIndex));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "God Is Just client settings");
            }
        } catch (IOException e) {
            System.err.println("[GodIsJust] Could not save config: " + e.getMessage());
        }
    }
}
