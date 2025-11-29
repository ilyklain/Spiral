package com.esdevelopment.hubcore.nametags.task;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import sea.network.hub.model.provider.nametags.NametagManager;

@RequiredArgsConstructor
public class NametagTask implements Runnable {

    private final NametagManager manager;

    @Override
    public void run() {
        try {
            
            for (Player viewer : Bukkit.getOnlinePlayers()) {
                for (Player target : Bukkit.getOnlinePlayers()) {
                    manager.handleUpdate(viewer, target);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}