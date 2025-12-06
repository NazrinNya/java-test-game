package org.macrohard.engin.system.base.control;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import java.util.ArrayList;
import java.util.List;

import static org.macrohard.engin.Main.*;
import static org.macrohard.engin.system.base.projectiles.ProjectileSystem.spawnProjectile;

public class PlayerControllerSystem extends EntitySystem {

    public List<Entity> currentlyControlledEntities = new ArrayList<>();

    @Override
    public void init(Entity entity) {
        ActivePlayerControllerComponent comp = control.extractComponent(entity, ActivePlayerControllerComponent.class);
        if (comp == null) return;

        currentlyControlledEntities.add(entity);
    }

    @Override
    public void update(Entity ent) {
        updateMovement(ent);
        GunComponent gun = control.extractComponent(ent, GunComponent.class);
        if (gun == null) return;

        gun.currentCooldown -= Gdx.graphics.getDeltaTime();
    }

    private void updateMovement(Entity ent){
        if (Gdx.input.isKeyPressed(Input.Keys.D)){
            control.triggerEvent(new PlayerKeyPressEvent(Input.Keys.D, ent));
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)){
            control.triggerEvent(new PlayerKeyPressEvent(Input.Keys.A, ent));
        }
        if (Gdx.input.isKeyPressed(Input.Keys.W)){
            control.triggerEvent(new PlayerKeyPressEvent(Input.Keys.W, ent));
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)){
            control.triggerEvent(new PlayerKeyPressEvent(Input.Keys.S, ent));
        }
        if (Gdx.input.isButtonPressed(Input.Buttons.LEFT)){
            control.triggerEvent(new PlayerClickEvent(ent));
        }
    }

    @Override
    public void dispose(Entity entity){
        ActivePlayerControllerComponent playerC = control.extractComponent(entity, ActivePlayerControllerComponent.class);
        if (playerC == null) return;
        if (!playerC.respawnOnDispose) return;

        control.queueEntitySpawn(prefabs.get(entity.prefab).getClass(), (float) (Math.random() * vX), (float) (Math.random() * vY));
    }

    public void registerEvents(){

        control.subscribeEvent(PlayerClickEvent.class, (event -> {


            if (control.extractComponent(event.ent, ActivePlayerControllerComponent.class) == null) return;
            BodyComponent comp = control.extractComponent(event.ent, BodyComponent.class);
            GunComponent gun = control.extractComponent(event.ent, GunComponent.class);
            if (comp == null || gun == null) return;

            shoot(comp, gun);
        }));
    }
    public static void shoot(BodyComponent comp, GunComponent gun){
        if (gun.currentCooldown > 0) return;

        spawnProjectile(new Vector2((float) (comp.body.getPosition().x + gun.offset * Math.cos(comp.body.getAngle())),
                (float) (comp.body.getPosition().y + gun.offset * Math.sin(comp.body.getAngle()))),
            comp.body.getAngle(),
            gun.projectileSpeed,
            prefabs.get(gun.projectile).getClass());

        gun.currentCooldown = gun.cooldown;
    }
}
