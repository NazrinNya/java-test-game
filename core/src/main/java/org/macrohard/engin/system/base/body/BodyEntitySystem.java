package org.macrohard.engin.system.base.body;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.*;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.control.PlayerClickEvent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import static org.macrohard.engin.Main.*;
import static org.macrohard.engin.system.base.movement.MovementSystem.formatOmega;
import static org.macrohard.engin.system.base.projectiles.ProjectileSystem.spawnProjectile;

public class BodyEntitySystem extends EntitySystem {
    @Override
    public void init(Entity entity) {
        BodyComponent comp = control.extractComponent(entity, BodyComponent.class);
        if (comp == null) return;

        BodyDef bodyDef = new BodyDef();
        bodyDef.position.set(comp.x, comp.y);
        bodyDef.type = comp.bodyType;

        comp.body = world.createBody(bodyDef);

        comp.body.createFixture(comp.bodyShape.makeFixture());
        control.triggerEvent(new BodyInitializedEvent(entity));
    }

    @Override
    public void dispose(Entity entity){
        BodyComponent comp = control.extractComponent(entity, BodyComponent.class);
        if (comp == null) return;
        if (!world.isLocked()){
            world.destroyBody(comp.body);
        }
        control.removeComponent(entity, comp);
        System.out.println("Disposed");
    }

    @Override
    public void update(Entity ent){
        if (control.extractComponent(ent, ActivePlayerControllerComponent.class) == null) return;
        MovementSpeedComponent speedComp = control.extractComponent(ent, MovementSpeedComponent.class);
        BodyComponent comp = control.extractComponent(ent, BodyComponent.class);

        if (comp == null || speedComp == null) return;

        moveToMouse(comp, speedComp);
    }

    public static void moveToMouse(BodyComponent comp, MovementSpeedComponent speedComp){
        int mouseY = (int) (Math.abs(Gdx.input.getY() - Gdx.graphics.getHeight()) / ( (float) Gdx.graphics.getHeight() / vY));
        int mouseX = (int) (Gdx.input.getX() / ( (float) Gdx.graphics.getWidth() / vX));

        float angle = (float) (Math.atan2(mouseY - comp.body.getPosition().y, mouseX - comp.body.getPosition().x));
        comp.body.setAngularVelocity(formatOmega(comp.body.getAngle(), angle, comp.body, speedComp.damping));

        comp.body.setLinearVelocity((float) (speedComp.speed * Math.cos(comp.body.getAngle())), (float) (speedComp.speed * Math.sin(comp.body.getAngle())));
    }

    public static void move(BodyComponent comp, MovementSpeedComponent speedComp, BodyComponent target){
        float targetY = target.body.getPosition().y;
        float targetX = target.body.getPosition().x;

        float angle = (float) (Math.atan2(targetY - comp.body.getPosition().y, targetX - comp.body.getPosition().x));
        comp.body.setAngularVelocity(formatOmega(comp.body.getAngle(), angle, comp.body, speedComp.damping));

        comp.body.setLinearVelocity((float) (speedComp.speed * Math.cos(comp.body.getAngle())), (float) (speedComp.speed * Math.sin(comp.body.getAngle())));
    }

    public static Entity findEntityByBody(Body body){
        for (Entity ent : control.entities){
            BodyComponent comp = control.extractComponent(ent, BodyComponent.class);
            if (comp == null) continue;

            if (body == comp.body) return ent;
        }
        return null;
    }
}
