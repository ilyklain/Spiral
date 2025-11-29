package com.esdevelopment.hubcore.util;

import com.viaversion.viaversion.api.Via;
import lombok.experimental.UtilityClass;
import me.clip.placeholderapi.PlaceholderAPI;
import net.md_5.bungee.api.chat.BaseComponent;
import net.minecraft.server.v1_8_R3.*;
import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class PlayerUtil {

    public void sendMessage(CommandSender sender, String text) {
        if (!text.isEmpty()) sender.sendMessage(ColorUtil.translate(text));
    }

    public void sendMessage(CommandSender sender, String... text) {
        sender.sendMessage(ColorUtil.translate(text));
    }

    public void sendMessage(CommandSender sender, List<String> text) {
        text.forEach(sender::sendMessage);
    }

    public void sendMessage(CommandSender sender, BaseComponent[] components) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            player.spigot().sendMessage(components);
        } else {
            sender.sendMessage(BaseComponent.toLegacyText(components));
        }
    }

    public void playSound(Player player, String sound) {
        player.playSound(player.getLocation(), sound, 1.0F, 1.0F);
    }

    public void playSound(Player player, String sound, float volume, float pitch) {
        player.playSound(player.getLocation(), sound, volume, pitch);
    }

    public void playSound(Player player, Sound sound) {
        player.playSound(player.getLocation(), sound, 1.0F, 1.0F);
    }

    public void playSound(Player player, Sound sound, float volume, float pitch) {
        player.playSound(player.getLocation(), sound, volume, pitch);
    }

    public void playEffect(Player player, Effect effect, int id, int data, float offsetX, float offsetY, float offsetZ, float speed, int particleCount, int radius) {
        player.getWorld().spigot().playEffect(player.getLocation(), effect, id, data, offsetX, offsetY, offsetZ, speed, particleCount, radius);
    }

    public String placeholder(Player player, String text) {
        try {
            String replacedText = text
                    .replace("<name>", player.getName())
                    .replace("<displayname>", player.getDisplayName())
                    .replace("<ping>", String.valueOf(getPing(player)));

            if (PlaceholderAPIManager.isHooked()) {
                replacedText = PlaceholderAPI.setPlaceholders(player, replacedText);
            }

            return ColorUtil.translate(replacedText);
        } catch (Exception e) {
            return ColorUtil.translate(text);
        }
    }

    public String[] placeholder(Player player, String... list) {
        for (int i = 0; i < list.length; i++) {
            list[i] = placeholder(player, list[i]);
        }

        return list;
    }

    public List<String> placeholder(Player player, List<String> list) {
        return list.stream().map(text -> placeholder(player, text)).collect(Collectors.toList());
    }

    public void sendTitle(Player player, String title, String subTitle, int fadeIn, int stay, int fadeOut) {
        sendPacket(player, new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE,
                new ChatComponentText(ColorUtil.translate(title)), fadeIn, stay, fadeOut));

        sendPacket(player, new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE,
                new ChatComponentText(ColorUtil.translate(subTitle)), fadeIn, stay, fadeOut));
    }

    public void sendActionBar(Player player, String text) {
        sendPacket(player, new PacketPlayOutChat(IChatBaseComponent.ChatSerializer.a("{\"text\":\"" +
                        ColorUtil.translate(text)
                        + "\"}"), (byte) 2));
    }

    public void sendPacket(Player player, Object packet) {
        ((CraftPlayer) player).getHandle().playerConnection.sendPacket((Packet<? extends PacketListener>) packet);
    }

    public int getPing(Player player) {
        try {
            String a = Bukkit.getServer().getClass().getPackage().getName().substring(23);
            Class<?> b = Class.forName("org.bukkit.craftbukkit." + a + ".entity.CraftPlayer");
            Object c = b.getMethod("getHandle").invoke(player);
            return (int) c.getClass().getDeclaredField("ping").get(c);
        } catch (Exception ex) {
            return 0;
        }
    }

    public boolean isLegacyVersion(Player player) {
        return getPlayerProtocolVersion(player) < 47;
    }

    public int getPlayerProtocolVersion(Player player) {
        Plugin plugin;

        if ((plugin = Bukkit.getPluginManager().getPlugin("ViaVersion")) != null && plugin.isEnabled()) {
            return Via.getAPI().getPlayerVersion(player.getUniqueId());
        } else {
            return 47;
        }
    }
}
