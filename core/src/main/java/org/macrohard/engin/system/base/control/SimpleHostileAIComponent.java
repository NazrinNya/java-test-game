package org.macrohard.engin.system.base.control;

import org.macrohard.engin.system.Component;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.system.base.body.BodyEntitySystem.move;

public class SimpleHostileAIComponent implements Component
{
    public Class<? extends Component> targetComp = ActivePlayerControllerComponent.class;

}
