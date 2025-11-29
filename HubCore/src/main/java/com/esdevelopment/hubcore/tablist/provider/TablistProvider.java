package com.esdevelopment.hubcore.tablist.provider;

import com.esdevelopment.hubcore.tablist.Tablist;
import com.esdevelopment.hubcore.tablist.TablistAdapter;
import com.esdevelopment.hubcore.tablist.TablistManager;
import com.esdevelopment.hubcore.util.PlayerUtil;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class TablistProvider implements TablistAdapter {

    private final TablistManager manager;

    @Override
    public String[] getHeader(Player player) {
        return PlayerUtil.placeholder(player,
                "",
                "&b&lSea Network &7| &e%bungee_total%/2000",
                "&c❤&f Thanks for play with us &c❤",
                ""
        );
    }

    @Override
    public String[] getFooter(Player player) {
        return PlayerUtil.placeholder(player,
                "",
                "&fYou´re currently playing &bHub-01 &fwith &b%server_online% players",
                ""
        );
    }

    @Override
    public Tablist getInfo(Player player) {
        Tablist tablist = manager.getTablists().get(player.getUniqueId());

        // LEFT
        tablist.add(0, 5, manager.getSkins().get("KITSUHC"), "&e&lKits-UHC");
        tablist.add(0, 6, PlayerUtil.placeholder(player, "&7• &fStatus&7: %aqua_server_status_Kits-UHC%"));
        tablist.add(0, 7, PlayerUtil.placeholder(player, "&7• &fOnline&7: &b%bungee_kits-uhc%/500"));

        tablist.add(0, 11, manager.getSkins().get("HCF"), "&6&lHCFactions &7(Season I)");
        tablist.add(0, 12, PlayerUtil.placeholder(player, "&7• &fStatus&7: %aqua_server_status_HCFactions%"));
        tablist.add(0, 13, PlayerUtil.placeholder(player, "&7• &fOnline&7: &b%bungee_HCFactions%/500"));

        tablist.add(0, 18, manager.getSkins().get("STORE"), "&eStore");
        tablist.add(0, 19, "&7» &fstore.seapvp.com");

        // MIDDLE

        tablist.add(1, 5, manager.getSkins().get("KITSPOTS"), "&d&lKits-Pots");
        tablist.add(1, 6, PlayerUtil.placeholder(player, "&7• &fStatus&7: %aqua_server_status_Kits-Pots%"));
        tablist.add(1, 7, PlayerUtil.placeholder(player, "&7• &fOnline&7: &b%bungee_Kits-Pots%/500"));

        tablist.add(1, 11, manager.getSkins().get("UHC"), "&a&lHosted Events");
        tablist.add(1, 12, PlayerUtil.placeholder(player, "&7• &fStatus&7: %aqua_server_status_UHC%"));
        tablist.add(1, 13, PlayerUtil.placeholder(player, "&7• &fOnline&7: &b%bungee_HCFactions%/500"));

        tablist.add(1, 18, manager.getSkins().get("TWITTER"), "&bTwitter");
        tablist.add(1, 19, "&7» &f@SeaNetworkUS");

        // RIGHT
        tablist.add(2, 5, manager.getSkins().get("PRACTICE"), "&c&lPractice");
        tablist.add(2, 6, PlayerUtil.placeholder(player, "&7• &b&fStatus&7: %aqua_server_status_Practice%"));
        tablist.add(2, 7, PlayerUtil.placeholder(player, "&7• &fOnline&7: &b%bungee_Practice%/500"));

        tablist.add(2, 18, manager.getSkins().get("DISCORD"), "&9Discord");
        tablist.add(2, 19, "&7» &fdiscord.seapvp.com");

        // LAST RIGHT
        tablist.add(3, 7, PlayerUtil.placeholder(player, "&bYou &7(%player_name%)"));
        tablist.add(3, 8, PlayerUtil.placeholder(player, "&7• &fRank&7: %aqua_player_rank%"));
        tablist.add(3, 9, PlayerUtil.placeholder(player, "&7• &fExpires&7: &7%aqua_player_rank_duration%"));
        tablist.add(3, 10, PlayerUtil.placeholder(player, "&7• &fCoins&7: &6%aqua_player_coins% ⛁"));
        tablist.add(3, 11, PlayerUtil.placeholder(player, "&7• &fPing&7: &a%player_ping%ms"));

        return tablist;
    }
}