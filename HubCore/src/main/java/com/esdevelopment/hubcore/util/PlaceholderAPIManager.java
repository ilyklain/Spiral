package com.esdevelopment.hubcore.util;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class PlaceholderAPIManager {

    @Getter
    public static boolean hooked;

    public PlaceholderAPIManager() {
        loadHook();
    }

    public void loadHook() {
        Plugin papi = Bukkit.getPluginManager().getPlugin("PlaceholderAPI");
        hooked = papi != null && papi.isEnabled();
    }

    public void onDisable() {
        hooked = false;
    }
}