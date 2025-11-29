package com.esdevelopment.hubcore.nametags.packet;

import lombok.Getter;
import org.bukkit.entity.Player;
import sea.network.hub.model.provider.nametags.extra.NameVisibility;

@Getter
public abstract class NametagPacket {

    protected final Player player;

    public NametagPacket(Player player) {
        this.player = player;
    }

    public abstract void create(String name, String color, String prefix, String suffix, boolean friendlyInvis, NameVisibility visibility);

    public abstract void addToTeam(Player target, String team);

    public abstract void delete();
}