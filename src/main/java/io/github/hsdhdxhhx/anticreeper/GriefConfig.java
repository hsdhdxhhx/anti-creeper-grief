package io.github.hsdhdxhhx.anticreeper;

import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class GriefConfig {

    private final boolean preventCreeperBlockDamage;
    private final boolean keepCreeperEntityDamage;
    private final boolean preventEndermanPickup;
    private final boolean preventGhastBlockDamage;
    private final boolean preventWitherBlockDamage;
    private final boolean preventRavagerBlockBreak;
    private final boolean preventFarmlandTrampleMobs;
    private final boolean preventFarmlandTramplePlayers;
    private final Set<String> disabledWorldsLower;
    private final List<String> disabledWorldsDisplay;

    private GriefConfig(
            boolean preventCreeperBlockDamage,
            boolean keepCreeperEntityDamage,
            boolean preventEndermanPickup,
            boolean preventGhastBlockDamage,
            boolean preventWitherBlockDamage,
            boolean preventRavagerBlockBreak,
            boolean preventFarmlandTrampleMobs,
            boolean preventFarmlandTramplePlayers,
            Set<String> disabledWorldsLower,
            List<String> disabledWorldsDisplay
    ) {
        this.preventCreeperBlockDamage = preventCreeperBlockDamage;
        this.keepCreeperEntityDamage = keepCreeperEntityDamage;
        this.preventEndermanPickup = preventEndermanPickup;
        this.preventGhastBlockDamage = preventGhastBlockDamage;
        this.preventWitherBlockDamage = preventWitherBlockDamage;
        this.preventRavagerBlockBreak = preventRavagerBlockBreak;
        this.preventFarmlandTrampleMobs = preventFarmlandTrampleMobs;
        this.preventFarmlandTramplePlayers = preventFarmlandTramplePlayers;
        this.disabledWorldsLower = disabledWorldsLower;
        this.disabledWorldsDisplay = disabledWorldsDisplay;
    }

    public static GriefConfig from(FileConfiguration config) {
        List<String> rawWorlds = config.getStringList("disabled-worlds");
        Set<String> lowerWorlds = new HashSet<>();
        for (String world : rawWorlds) {
            if (world != null && !world.isBlank()) {
                lowerWorlds.add(world.trim().toLowerCase(Locale.ROOT));
            }
        }
        return new GriefConfig(
                config.getBoolean("prevent-creeper-block-damage", true),
                config.getBoolean("keep-creeper-entity-damage", true),
                config.getBoolean("prevent-enderman-pickup", true),
                config.getBoolean("prevent-ghast-block-damage", true),
                config.getBoolean("prevent-wither-block-damage", true),
                config.getBoolean("prevent-ravager-block-break", true),
                config.getBoolean("prevent-farmland-trample-mobs", true),
                config.getBoolean("prevent-farmland-trample-players", false),
                Collections.unmodifiableSet(lowerWorlds),
                List.copyOf(rawWorlds)
        );
    }

    public boolean isWorldDisabled(World world) {
        return world != null && disabledWorldsLower.contains(world.getName().toLowerCase(Locale.ROOT));
    }

    public boolean isPreventCreeperBlockDamage() {
        return preventCreeperBlockDamage;
    }

    public boolean isKeepCreeperEntityDamage() {
        return keepCreeperEntityDamage;
    }

    public boolean isPreventEndermanPickup() {
        return preventEndermanPickup;
    }

    public boolean isPreventGhastBlockDamage() {
        return preventGhastBlockDamage;
    }

    public boolean isPreventWitherBlockDamage() {
        return preventWitherBlockDamage;
    }

    public boolean isPreventRavagerBlockBreak() {
        return preventRavagerBlockBreak;
    }

    public boolean isPreventFarmlandTrampleMobs() {
        return preventFarmlandTrampleMobs;
    }

    public boolean isPreventFarmlandTramplePlayers() {
        return preventFarmlandTramplePlayers;
    }

    public List<String> getDisabledWorlds() {
        return disabledWorldsDisplay;
    }
}
