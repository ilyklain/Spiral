package com.esdevelopment.hubcore.nametags.packet.type;

import com.google.common.collect.Lists;
import lombok.SneakyThrows;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutScoreboardTeam;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import sea.network.hub.model.provider.nametags.extra.NameInfo;
import sea.network.hub.model.provider.nametags.extra.NameVisibility;
import sea.network.hub.model.provider.nametags.packet.NametagPacket;
import sea.network.hub.utilities.ReflectionUtil;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("unused") // Created using reflection
public class NametagPacketV1_8_R3 extends NametagPacket {

    private static final Field a = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "a");
    private static final Field b = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "b");
    private static final Field c = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "c");
    private static final Field d = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "d");
    private static final Field i = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "i");
    private static final Field h = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "h");
    private static final Field g = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "g");
    private static final Field e = ReflectionUtil.accessField(PacketPlayOutScoreboardTeam.class, "e");
    private static final Method getObfuscatedName = ReflectionUtil.accessMethod(CraftPlayer.class, "getObfuscatedName", false);

    private final Map<String, NameInfo> teams;
    private final Map<String, String> teamsByPlayer;

    public NametagPacketV1_8_R3(Player player) {
        super(player);
        this.teams = new ConcurrentHashMap<>();
        this.teamsByPlayer = new ConcurrentHashMap<>();
    }

    private void sendPacket(Packet<?> packet) {
        PlayerConnection connection = ((CraftPlayer) player).getHandle().playerConnection;
        if (connection != null) connection.sendPacket(packet);
    }

    @Override
    public void addToTeam(Player player, String name) {
        String currentTeam = teamsByPlayer.get(player.getName());
        NameInfo info = teams.get(name);

        if (currentTeam != null && currentTeam.equals(name)) return;
        if (info == null) return;

        teamsByPlayer.put(player.getName(), name);
        sendPacket(new ScoreboardPacket(info, 3, player).toPacket());
    }

    @Override
    public void delete() {
        for (NameInfo info : teams.values()) {
            sendPacket(new ScoreboardPacket(info, 1).toPacket());
        }

        teams.clear();
        teamsByPlayer.clear();
    }

    @Override
    public void create(String name, String color, String prefix, String suffix, boolean friendlyInvis, NameVisibility visibility) {
        NameInfo current = teams.get(name);

        if (current != null) {
            if (!current.getColor().equals(color) || !current.getPrefix().equals(prefix) || !current.getSuffix().equals(suffix)) {
                NameInfo newInfo = new NameInfo(name, color, prefix, suffix, visibility, friendlyInvis);
                teams.put(name, newInfo);
                sendPacket(new ScoreboardPacket(newInfo, 2).toPacket());
            }
            return;
        }

        NameInfo info = new NameInfo(name, color, prefix, suffix, visibility, friendlyInvis);
        teams.put(name, info);
        sendPacket(new ScoreboardPacket(info, 0).toPacket());
    }

    private static class ScoreboardPacket {

        private final NameInfo info;
        private final Player target;
        private final int action;

        public ScoreboardPacket(NameInfo info, int action) {
            this.info = info;
            this.action = action;
            this.target = null;
        }

        public ScoreboardPacket(NameInfo info, int action, Player target) {
            this.info = info;
            this.target = target;
            this.action = action;
        }

        @SneakyThrows
        public PacketPlayOutScoreboardTeam toPacket() {
            PacketPlayOutScoreboardTeam packet = new PacketPlayOutScoreboardTeam();

            // Required variables for all
            a.set(packet, info.getName());
            h.set(packet, action);

            // Create / Update
            if (action == 0 || action == 2) {
                b.set(packet, info.getName());
                c.set(packet, (info.getPrefix().isEmpty() && info.getColor().isEmpty() ? "" : info.getPrefix() + info.getColor()));
                d.set(packet, info.getSuffix());
                i.set(packet, info.isFriendlyInvis() ? 3 : 0);
                e.set(packet, info.getVisibility().getName());
            }

            // Add / Remove
            if (action == 3 || action == 4) {
                if (target != null) {
                    List<String> names = Lists.newArrayList(target.getName());

                    if (getObfuscatedName != null) {
                        names.add(ReflectionUtil.fetch(getObfuscatedName, target));
                    }

                    g.set(packet, names);
                }
            }

            return packet;
        }
    }
}