package org.macrohard.engin.system.base.projectiles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import org.macrohard.engin.serialization.prefabs.BasicEntity;
import org.macrohard.engin.serialization.prefabs.bullets.BasicBullet;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.body.BodyEntitySystem;
import org.macrohard.engin.system.base.body.BodyInitializedEvent;
import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.control.PlayerClickEvent;
import org.macrohard.engin.system.base.control.PlayerKeyPressEvent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.world;

public class ProjectileSystem extends EntitySystem {
    @Override
    public void init(Entity entity) {
    }

    @Override
    public void update(Entity entity){
        ProjectileComponent projectile = control.extractComponent(entity, ProjectileComponent.class);
        if (projectile == null) return;

        if (projectile.lifetime < 0){
            control.entityToDelete.add(entity);

            control.removeComponent(entity, projectile);
            return;
        }

        projectile.lifetime -= Gdx.graphics.getDeltaTime();
    }

    public static <T> void spawnProjectile(Vector2 pos, float angle, float speed, Class<T> projPrefab){
        control.queueEntitySpawn(projPrefab, pos.x, pos.y, (entity) -> {
            ProjectileComponent proj = new ProjectileComponent();
            proj.speed = speed;
            proj.angle = angle;
            proj.pos = pos;

            control.loadComponent(entity, proj);
        });
    }

    public void registerEvents(){
        control.subscribeEvent(ProjectileHitEvent.class, (event -> {
            Entity first = BodyEntitySystem.findEntityByBody(event.body1);
            Entity second = BodyEntitySystem.findEntityByBody(event.body2);
            if (first == null || second == null) return;

            control.entityToDelete.add(first);
            control.entityToDelete.add(second);
        }));

        control.subscribeEvent(BodyInitializedEvent.class, (event -> {
            BodyComponent body = control.extractComponent(event.ent, BodyComponent.class);
            ProjectileComponent projectile = control.extractComponent(event.ent, ProjectileComponent.class);
            if (body.body == null || projectile == null) {
                System.out.println(projectile);
                return;
            }
            body.body.setBullet(true);
            body.body.setLinearVelocity((float) (projectile.speed* Math.cos(projectile.angle)), (float) (projectile.speed * Math.sin(projectile.angle)));
            body.body.setAngularVelocity(5);
            body.body.setTransform(projectile.pos, projectile.angle);
        }));
    }
}
