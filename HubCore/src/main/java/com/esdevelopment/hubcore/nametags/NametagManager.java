package com.esdevelopment.hubcore.nametags;

import com.esdevelopment.hubcore.nametags.listener.NametagListener;
import com.esdevelopment.hubcore.nametags.task.NametagTask;
import lombok.Getter;
import lombok.SneakyThrows;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Getter
public class NametagManager {

    //private final ProfileHandler profileManager;

    private final Map<UUID, Nametag> nametags;
    private final NametagAdapter adapter;
    private final ScheduledExecutorService executor;

    public NametagManager(Hub plugin) {
        //this.profileManager = SharedAPI.getInstance().getProfileHandler();

        this.nametags = new ConcurrentHashMap<>();
        this.adapter = new NametagsProvider(this);
        this.executor = Executors.newScheduledThreadPool(1, new NameThreadFactory("Azurite - NametagThread"));
        this.executor.scheduleAtFixedRate(new NametagTask(this), 0L, 300L, TimeUnit.MILLISECONDS);

        Bukkit.getPluginManager().registerEvents(new NametagListener(this), plugin);
    }

    public void onDisable() {
        for (Nametag nametag : nametags.values()) {
            nametag.delete();
        }

        executor.shutdown();
    }

    public void handleUpdate(Player viewer, Player target) {
        if (viewer == null || target == null) return;

        String prefix = getAdapter().getAndUpdate(viewer, target);
        updateLunarTags(viewer, target, prefix);
    }

    public void updateLunarTags(Player viewer, Player target, String prefix) {
        if (!nametags.containsKey(viewer.getUniqueId())) return;

        List<String> format = new ArrayList<>();
        //Profile profile = profileManager.getProfile(target.getUniqueId());

//        if (profile.isBanned()) {
//            format.add(ChatColor.DARK_GRAY + target.getName());
//            format.add(ChatColor.RED + "[Banned]");
//        } else {
            format.add(prefix + target.getName());

            if (!RankManager.isDefaultRank(target)) {
                format.add(RankManager.getColoredRankName(target));
            }
        //}

        ApolloManager.overrideNametags(viewer, target, ColorUtil.translate(format));
    }

    @SneakyThrows
    public NametagPacket createPacket(Player player) {
        return new NametagPacketV1_8_R3(player);
    }
}