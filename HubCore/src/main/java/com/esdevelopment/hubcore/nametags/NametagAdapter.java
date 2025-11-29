package com.esdevelopment.hubcore.nametags;

import org.bukkit.entity.Player;

public interface NametagAdapter {

    String getAndUpdate(Player player, Player target);
}