package com.esdevelopment.hubcore.tablist.extra;

import lombok.Getter;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public class TablistSkin {

    public static final Map<UUID, TablistSkin> SKIN_CACHE = new ConcurrentHashMap<>();

    private final String value;
    private final String signature;

    public TablistSkin(String value, String signature) {
        this.value = value;
        this.signature = signature;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TablistSkin skin = (TablistSkin) o;
        return Objects.equals(value, skin.value) && Objects.equals(signature, skin.signature);
    }
}