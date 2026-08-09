package com.ancientrelics.plugin.listeners;

import com.ancientrelics.plugin.AncientRelicsPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.ItemStack;

public class InventoryDragRelicListener implements Listener {
    private final AncientRelicsPlugin plugin;
    public InventoryDragRelicListener(AncientRelicsPlugin plugin) { this.plugin = plugin; }

    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        ItemStack old = event.getOldCursor();
        ItemStack newItem = event.getCursor();
        if (plugin.getRelicManager().getRelicId(old) == null &&
                plugin.getRelicManager().getRelicId(newItem) == null) return;

        var top = event.getView().getTopInventory().getType();
        if (top != org.bukkit.event.inventory.InventoryType.CRAFTING &&
                top != org.bukkit.event.inventory.InventoryType.ENDER_CHEST) {
            event.setCancelled(true);
            return;
        }
        if (top == org.bukkit.event.inventory.InventoryType.ENDER_CHEST) {
            String id = plugin.getRelicManager().getRelicId(old);
            if (id == null) id = plugin.getRelicManager().getRelicId(newItem);
            if (id == null || !id.equals(plugin.getRelicManager().getOwnedRelicId(player))) {
                event.setCancelled(true);
                return;
            }
        }
        plugin.getServer().getScheduler().runTask(plugin, () -> {
            plugin.getRelicManager().normalizeOwnedRelic(player);
            plugin.getRelicManager().getOwnedRelic(player).ifPresent(r -> {
                if (plugin.getRelicManager().isPowerActive(player)) r.getAbility().onBind(player);
                else r.getAbility().onUnbind(player);
            });
        });
    }
}
