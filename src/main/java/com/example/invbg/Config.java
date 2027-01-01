package com.example.invbg;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/** Remembers the On/Off choice between game sessions. */
public final class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("inventorybg.txt");
    private static boolean blackScreen = load();

    private Config() {}

    public static boolean blackScreen() {
        return blackScreen;
    }

    public static void set(boolean value) {
        blackScreen = value;
        try {
            Files.writeString(FILE, Boolean.toString(blackScreen));
        } catch (IOException e) {
            System.err.println("[inventorybg] Could not save setting: " + e.getMessage());
        }
    }

    private static boolean load() {
        try {
            return !Files.readString(FILE).trim().equals("false");
        } catch (IOException e) {
            return true; // normal Minecraft look until changed
        }
    }
}
