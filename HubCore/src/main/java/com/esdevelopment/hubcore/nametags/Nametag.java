package com.esdevelopment.hubcore.nametags;

import lombok.Getter;
import org.bukkit.entity.Player;
import sea.network.hub.model.provider.nametags.packet.NametagPacket;
import sea.network.hub.utilities.PlayerUtil;

@Getter
public class Nametag {

    private final Player player;
    private final NametagPacket packet;
    private final int protocolVersion;

    public Nametag(NametagManager manager, Player player) {
        this.player = player;
        this.packet = manager.createPacket(player);
        this.protocolVersion = PlayerUtil.getPlayerProtocolVersion(player);
    }

    public void delete() {
        packet.delete();
    }
}