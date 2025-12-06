package org.macrohard.engin.serialization.prefabs.ship;

import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.control.SimpleHostileAIComponent;
import org.macrohard.engin.system.base.despawners.PositionDespawnerComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import static org.macrohard.engin.Main.control;

public class EnemyShip extends BasicShip {
    public EnemyShip(){
        MovementSpeedComponent speedComponent = new MovementSpeedComponent();
        SimpleHostileAIComponent aiComp = new SimpleHostileAIComponent();
        PositionDespawnerComponent posDes = new PositionDespawnerComponent();
        aiComp.targetComp = SimpleHostileAIComponent.class;

        GunComponent gunComponent = control.extractComponent(this, GunComponent.class);
        gunComponent.projectileSpeed = 250f;
        gunComponent.cooldown = 5f;

        speedComponent.damping = 0.8f;
        speedComponent.speed = 45;

        control.loadComponent(this, speedComponent, aiComp, posDes);
    }
}
