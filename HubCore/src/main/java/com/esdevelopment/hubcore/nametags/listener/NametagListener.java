package com.esdevelopment.hubcore.nametags.listener;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import sea.network.hub.model.provider.nametags.Nametag;
import sea.network.hub.model.provider.nametags.NametagManager;

@RequiredArgsConstructor
public class NametagListener implements Listener {

    private final NametagManager manager;

    @EventHandler(priority = EventPriority.LOWEST) // call first
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        manager.getNametags().put(player.getUniqueId(), new Nametag(manager, player));
    }

    @EventHandler(priority = EventPriority.HIGHEST) // call last
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        Nametag nametag = manager.getNametags().remove(player.getUniqueId());
        if (nametag != null) nametag.delete();
    }
}