package com.ancientrelics.plugin.listeners;

import com.ancientrelics.plugin.AncientRelicsPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class PlayerInteractListener implements Listener {
    private final AncientRelicsPlugin plugin;
    public PlayerInteractListener(AncientRelicsPlugin plugin) { this.plugin = plugin; }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = false)
    public void onInteract(PlayerInteractEvent event) {
        if (plugin.getRelicManager().getRelicId(event.getItem()) != null) {
            // Prevent vanilla placement/use (e.g. Shadow's WITHER_ROSE being placed).
            event.setCancelled(true);
        }
    }
}
