package com.esdevelopment.hubcore.tablist;

import com.esdevelopment.hubcore.tablist.extra.TablistEntry;
import com.esdevelopment.hubcore.tablist.extra.TablistSkin;
import com.esdevelopment.hubcore.tablist.packet.TablistPacket;
import javafx.util.Pair;
import lombok.Getter;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.esdevelopment.hubcore.util.PlayerUtil;

@Getter
public class Tablist {

    public static final TablistEntry EMPTY_ENTRY = new TablistEntry("", -1);

    private final Map<Pair<Integer, Integer>, TablistEntry> entries;
    private final TablistPacket packet;

    public Tablist(TablistManager manager, Player player) {
        this.entries = new ConcurrentHashMap<>();
        this.packet = manager.createPacket(player);

        manager.getTablists().put(player.getUniqueId(), this);
    }

    public void update() {
        packet.update(); // Updating will get the entries again.
    }

    public TablistEntry getEntry(int col, int row) {
        TablistEntry entry = entries.get(new Pair<>(col, row));

        if (entry == null) {
            return EMPTY_ENTRY;
        }

        return entry;
    }

    public void remove(int col, int row) {
        entries.remove(new Pair<>(col, row));
    }

    public void add(int col, int row, String text) {
        text = PlayerUtil.placeholder(packet.getPlayer(), text);
        entries.put(new Pair<>(col, row), new TablistEntry(text, -1));
    }

    public void add(int col, int row, String text, int ping) {
        text = PlayerUtil.placeholder(packet.getPlayer(), text);
        entries.put(new Pair<>(col, row), new TablistEntry(text, ping));
    }

    public void add(int col, int row, TablistSkin skin, String text) {
        text = PlayerUtil.placeholder(packet.getPlayer(), text);
        entries.put(new Pair<>(col, row), new TablistEntry(text, skin, -1));
    }

    public void add(int col, int row, TablistSkin skin, String text, int ping) {
        text = PlayerUtil.placeholder(packet.getPlayer(), text);
        entries.put(new Pair<>(col, row), new TablistEntry(text, skin, ping));
    }
}