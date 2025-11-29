package com.esdevelopment.hubcore.util;

import lombok.experimental.UtilityClass;
import org.bukkit.ChatColor;
import org.bukkit.Color;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class ColorUtil {

    public String NORMAL_LINE = ChatColor.GRAY + ChatColor.STRIKETHROUGH.toString() + "-----------------------------";

    public String[] translate(String[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = translate(array[i]);
        }

        return array;
    }

    public List<String> translate(List<String> list) {
        return list.stream().map(ColorUtil::translate).collect(Collectors.toList());
    }

    public String translate(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    public int getGlassColor(ChatColor chatColor) {
        switch (chatColor) {
            case BLACK: return 15;
            case DARK_BLUE:
            case BLUE:
                return 11;
            case DARK_GREEN: return 13;
            case DARK_AQUA: return 9;
            case DARK_RED:
            case RED:
                return 14;
            case DARK_PURPLE: return 10;
            case GOLD: return 1;
            case GRAY: return 8;
            case DARK_GRAY: return 7;
            case GREEN: return 5;
            case AQUA: return 3;
            case LIGHT_PURPLE: return 6;
            case YELLOW: return 4;
            default: return 0;
        }
    }

    public Color getColor(ChatColor chatColor) {
        switch (chatColor) {
            case BLACK: return Color.fromRGB(0, 0, 0);
            case DARK_BLUE: return Color.fromRGB(0, 0, 170);
            case DARK_GREEN: return Color.fromRGB(0, 170, 0);
            case DARK_AQUA: return Color.fromRGB(0, 170, 170);
            case DARK_RED: return Color.fromRGB(170, 0, 0);
            case DARK_PURPLE: return Color.fromRGB(170, 0, 170);
            case GOLD: return Color.fromRGB(255, 170, 0);
            case GRAY: return Color.fromRGB(170, 170, 170);
            case DARK_GRAY: return Color.fromRGB(85, 85, 85);
            case BLUE: return Color.fromRGB(85, 85, 255);
            case GREEN: return Color.fromRGB(85, 255, 85);
            case AQUA: return Color.fromRGB(85, 255, 255);
            case RED: return Color.fromRGB(255, 85, 85);
            case LIGHT_PURPLE: return Color.fromRGB(255, 85, 193);
            case YELLOW: return Color.fromRGB(255, 255, 85);
            default: return Color.fromRGB(255, 255, 255);
        }
    }
}
