package io.github.hsdhdxhhx.anticreeper;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Ghast;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public final class GriefListener implements Listener {

    private final AntiCreeperGriefPlugin plugin;

    public GriefListener(AntiCreeperGriefPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        GriefConfig config = plugin.getGriefConfig();
        if (config.isWorldDisabled(event.getLocation().getWorld())) {
            return;
        }

        EntityType type = event.getEntityType();

        if (type == EntityType.CREEPER && config.isPreventCreeperBlockDamage()) {
            event.blockList().clear();
            return;
        }

        if (type == EntityType.FIREBALL
                && config.isPreventGhastBlockDamage()
                && event.getEntity() instanceof Fireball fireball
                && fireball.getShooter() instanceof Ghast) {
            event.blockList().clear();
            return;
        }

        if ((type == EntityType.WITHER || type == EntityType.WITHER_SKULL)
                && config.isPreventWitherBlockDamage()) {
            event.blockList().clear();
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        GriefConfig config = plugin.getGriefConfig();
        if (config.isKeepCreeperEntityDamage()) {
            return;
        }
        if (config.isWorldDisabled(event.getEntity().getWorld())) {
            return;
        }

        if (event.getCause() == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION
                && event.getDamager() instanceof Creeper) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBlockIgnite(BlockIgniteEvent event) {
        GriefConfig config = plugin.getGriefConfig();
        if (!config.isPreventGhastBlockDamage()) {
            return;
        }
        if (config.isWorldDisabled(event.getBlock().getWorld())) {
            return;
        }

        if (event.getCause() == BlockIgniteEvent.IgniteCause.FIREBALL
                && event.getIgnitingEntity() instanceof Fireball fireball
                && fireball.getShooter() instanceof Ghast) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityChangeBlock(EntityChangeBlockEvent event) {
        GriefConfig config = plugin.getGriefConfig();
        if (config.isWorldDisabled(event.getBlock().getWorld())) {
            return;
        }

        EntityType type = event.getEntityType();

        if (type == EntityType.ENDERMAN && config.isPreventEndermanPickup()) {
            event.setCancelled(true);
            return;
        }

        if (type == EntityType.WITHER && config.isPreventWitherBlockDamage()) {
            event.setCancelled(true);
            return;
        }

        if (type == EntityType.RAVAGER && config.isPreventRavagerBlockBreak()) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityInteract(EntityInteractEvent event) {
        GriefConfig config = plugin.getGriefConfig();
        if (!config.isPreventFarmlandTrampleMobs()) {
            return;
        }
        if (event.getEntity() instanceof Player) {
            return;
        }
        Block block = event.getBlock();
        if (config.isWorldDisabled(block.getWorld())) {
            return;
        }
        if (block.getType() == Material.FARMLAND) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlayerInteract(PlayerInteractEvent event) {
        GriefConfig config = plugin.getGriefConfig();
        if (!config.isPreventFarmlandTramplePlayers()) {
            return;
        }
        if (event.getAction() != Action.PHYSICAL) {
            return;
        }
        Block block = event.getClickedBlock();
        if (block == null || config.isWorldDisabled(block.getWorld())) {
            return;
        }
        if (block.getType() == Material.FARMLAND) {
            event.setCancelled(true);
        }
    }
}
