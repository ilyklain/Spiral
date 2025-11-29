package com.esdevelopment.hubcore.tablist;

import org.bukkit.entity.Player;

public interface TablistAdapter {

    String[] getHeader(Player player);

    String[] getFooter(Player player);

    Tablist getInfo(Player player);
}