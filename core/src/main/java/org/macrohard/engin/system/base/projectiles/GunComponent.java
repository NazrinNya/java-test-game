package org.macrohard.engin.system.base.projectiles;

import org.macrohard.engin.serialization.BasicPrefab;
import org.macrohard.engin.system.Component;

public class GunComponent implements Component {

    public float projectileSpeed = 1f;
    public float offset = 35f;

    public float cooldown = 0.5f;

    public float currentCooldown = 0f;

    public String projectile = "BasicBullet";

}
