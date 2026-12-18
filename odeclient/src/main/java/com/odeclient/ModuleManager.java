package com.odeclient;

import com.odeclient.module.Category;
import com.odeclient.module.Module;
import com.odeclient.modules.*;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();
    public static BaseFinder baseFinder;

    private ModuleManager() {}

    public static void init() {
        baseFinder = new BaseFinder();

        modules.add(new Watermark());
        modules.add(new InfoHud());
        modules.add(new SpotifyHud());
        modules.add(new StaffList());
        modules.add(new Keystrokes());
        modules.add(new ArmorHud());
        modules.add(new ModuleList());
        modules.add(new Fullbright());
        modules.add(baseFinder);

        // defaults (a saved config overrides these)
        get("Watermark").setEnabled(true);
        get("Info HUD").setEnabled(true);
    }

    public static Module get(String name) {
        for (Module m : modules) if (m.name.equals(name)) return m;
        return null;
    }

    public static List<Module> inCategory(Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : modules) if (m.category == c) out.add(m);
        return out;
    }

    public static void tick(MinecraftClient mc) {
        for (Module m : modules) if (m.isEnabled()) m.onTick(mc);
    }
}
