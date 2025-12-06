package org.macrohard.engin.serialization.prefabs.ship;

import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import static org.macrohard.engin.Main.control;

public class PlayerShip extends BasicShip {
    public PlayerShip(){
        MovementSpeedComponent speedComponent = new MovementSpeedComponent();
        ActivePlayerControllerComponent playerController = new ActivePlayerControllerComponent();

        playerController.respawnOnDispose = true;

        GunComponent gunComponent = control.extractComponent(this, GunComponent.class);
        gunComponent.projectileSpeed = 125f;
        gunComponent.cooldown = 0.25f;

        speedComponent.speed = 75;

        control.loadComponent(this, speedComponent, playerController);
    }
}
