package com.esdevelopment.hubcore.tablist.listener;

import com.esdevelopment.hubcore.HubCore;
import com.esdevelopment.hubcore.tablist.Tablist;
import com.esdevelopment.hubcore.tablist.TablistManager;
import com.esdevelopment.hubcore.tablist.extra.TablistSkin;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

@RequiredArgsConstructor
public class TablistListener implements Listener {

    private final HubCore plugin;
    private final TablistManager manager;

    @EventHandler(priority = EventPriority.HIGHEST) // call last
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        Bukkit.getScheduler().runTaskLaterAsynchronously(plugin, () -> new Tablist(manager, player), 20L);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        // Remove them from the map to help ram usage.
        manager.getTablists().remove(player.getUniqueId());
        TablistSkin.SKIN_CACHE.remove(player.getUniqueId());
    }
}