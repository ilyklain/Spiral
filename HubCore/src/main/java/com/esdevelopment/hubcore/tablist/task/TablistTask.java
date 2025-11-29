package com.esdevelopment.hubcore.tablist.task;

import com.esdevelopment.hubcore.tablist.Tablist;
import com.esdevelopment.hubcore.tablist.TablistManager;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class TablistTask implements Runnable {

    private final TablistManager manager;

    @Override
    public void run() {
        try {
            for (Player player : Bukkit.getOnlinePlayers()) {
                Tablist tablist = manager.getTablists().get(player.getUniqueId());

                if (tablist != null) {
                    tablist.update();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}