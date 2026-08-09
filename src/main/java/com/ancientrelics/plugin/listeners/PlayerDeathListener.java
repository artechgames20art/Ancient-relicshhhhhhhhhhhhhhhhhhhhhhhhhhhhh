package com.ancientrelics.plugin.listeners;

import com.ancientrelics.plugin.AncientRelicsPlugin;
import com.ancientrelics.plugin.relics.Relic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Optional;

/**
 * Relics drop only for a real player-vs-player kill.
 * Environmental/mob/TNT/etc. deaths never create a ground relic.
 */
public class PlayerDeathListener implements Listener {

    private final AncientRelicsPlugin plugin;

    public PlayerDeathListener(AncientRelicsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        Optional<Relic> relicOpt = plugin.getRelicManager().getOwnedRelic(player);
        if (relicOpt.isEmpty()) return;

        Relic relic = relicOpt.get();
        String relicId = relic.getId();

        // Always remove the relic from vanilla death drops so it can never duplicate.
        plugin.getRelicManager().removeRelicFromDeathDrops(event.getDrops(), relicId);

        Player killer = player.getKiller();
        if (killer != null && killer != player) {
            plugin.getRelicManager().dropOnDeath(player, relicId, player.getLocation());
        } else {
            // Ownership remains with the player. The physical item is restored on respawn
            // if vanilla death removed it. Powers are not active while dead.
            relic.getAbility().onUnbind(player);
        }
    }
}
