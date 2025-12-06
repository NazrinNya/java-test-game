package org.macrohard.engin.serialization.prefabs;

import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;

public class ControllableEntity extends BasicEntity{
    public ControllableEntity(){
        MovementSpeedComponent speedComponent = new MovementSpeedComponent();
        ActivePlayerControllerComponent playerController = new ActivePlayerControllerComponent();

        speedComponent.speed = 5;

        control.loadComponent(this, speedComponent, playerController);
    }
}
