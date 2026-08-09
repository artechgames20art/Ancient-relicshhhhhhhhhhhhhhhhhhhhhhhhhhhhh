package com.ancientrelics.plugin.abilities.impl;

import com.ancientrelics.plugin.abilities.AbstractAbility;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import java.util.UUID;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

/**
 * Earth Relic ability: bonus max health, knockback resistance and
 * faster mining (haste).
 */
public class EarthAbility extends AbstractAbility {

    public static final String KEY = "EarthAbility";
    private static final double BONUS_HEALTH = 4.0D;
    private static final double KNOCKBACK_RESISTANCE = 0.5D;
    private static final UUID HEALTH_MODIFIER_UUID = UUID.fromString("9f6b6c7e-3c5a-4f15-8d3a-2a9e7c4b1d10");
    private static final UUID KNOCKBACK_MODIFIER_UUID = UUID.fromString("3a0f9c2e-7d4b-4c8a-9e11-5b6f2d8c0a33");

    @Override
    public String getKey() {
        return KEY;
    }

    @Override
    public void onBind(Player player) {
        AttributeInstance health = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (health != null) {
            health.removeModifier(HEALTH_MODIFIER_UUID);
            health.addModifier(new AttributeModifier(HEALTH_MODIFIER_UUID, "ancientrelics_earth_health", BONUS_HEALTH, AttributeModifier.Operation.ADD_NUMBER));
            double max = health.getValue();
            if (player.getHealth() > max) player.setHealth(max);
        }
        AttributeInstance kb = player.getAttribute(Attribute.GENERIC_KNOCKBACK_RESISTANCE);
        if (kb != null) {
            kb.removeModifier(KNOCKBACK_MODIFIER_UUID);
            kb.addModifier(new AttributeModifier(KNOCKBACK_MODIFIER_UUID, "ancientrelics_earth_knockback", KNOCKBACK_RESISTANCE, AttributeModifier.Operation.ADD_NUMBER));
        }
    }

    @Override
    public void onUnbind(Player player) {
        AttributeInstance health = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (health != null) {
            health.removeModifier(HEALTH_MODIFIER_UUID);
            double max = health.getValue();
            if (player.getHealth() > max) player.setHealth(max);
        }
        AttributeInstance kb = player.getAttribute(Attribute.GENERIC_KNOCKBACK_RESISTANCE);
        if (kb != null) {
            kb.removeModifier(KNOCKBACK_MODIFIER_UUID);
        }
        clear(player, PotionEffectType.HASTE);
    }

    @Override
    public void onTick(Player player) {
        apply(player, PotionEffectType.HASTE, 1, 60);
    }

    @Override
    public Particle getParticle() {
        return Particle.HAPPY_VILLAGER;
    }
}
