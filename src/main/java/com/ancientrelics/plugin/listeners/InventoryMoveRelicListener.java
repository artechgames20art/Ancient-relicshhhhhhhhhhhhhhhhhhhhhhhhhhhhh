package com.ancientrelics.plugin.listeners;

import com.ancientrelics.plugin.AncientRelicsPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.inventory.ItemStack;

public class InventoryMoveRelicListener implements Listener {
    private final AncientRelicsPlugin plugin;
    public InventoryMoveRelicListener(AncientRelicsPlugin plugin) { this.plugin = plugin; }

    @EventHandler
    public void onMove(InventoryMoveItemEvent event) {
        ItemStack stack = event.getItem();
        if (plugin.getRelicManager().getRelicId(stack) != null) {
            event.setCancelled(true);
        }
    }
}
