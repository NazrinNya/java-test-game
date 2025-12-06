package org.macrohard.engin.system.base.control;

import com.badlogic.gdx.Gdx;
import org.macrohard.engin.system.Component;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.system.base.body.BodyEntitySystem.move;
import static org.macrohard.engin.system.base.control.PlayerControllerSystem.shoot;

public class SimpleHostileAISystem extends EntitySystem
{
    @Override
    public void init(Entity entity) {

    }

    @Override
    public void update(Entity entity){
        SimpleHostileAIComponent ai = control.extractComponent(entity, SimpleHostileAIComponent.class);
        if (ai == null) return;

        MovementSpeedComponent move = control.extractComponent(entity, MovementSpeedComponent.class);
        BodyComponent body = control.extractComponent(entity, BodyComponent.class);
        GunComponent gun = control.extractComponent(entity, GunComponent.class);

        if (body == null || move == null) return;

        Entity target = findPlayerTarget(ai.targetComp, body.body.getPosition().x, body.body.getPosition().y);
        System.out.println(target);
        if (target == null) return;
        BodyComponent bodyTarget = control.extractComponent(target, BodyComponent.class);

        move(body, move, bodyTarget);
        if (gun == null) return;

        shoot(body, gun);

        gun.currentCooldown -= Gdx.graphics.getDeltaTime();
    }

    public static Entity findPlayerTarget(Class<? extends Component> comp, float posX, float posY){
        return control.closestEntity(control.findEntitiesByComp(comp), posX, posY);
    }
}
