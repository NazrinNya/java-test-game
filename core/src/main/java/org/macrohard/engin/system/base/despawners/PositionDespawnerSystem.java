package org.macrohard.engin.system.base.despawners;

import com.badlogic.gdx.Gdx;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.body.BodyComponent;

import static org.macrohard.engin.Main.control;

public class PositionDespawnerSystem extends EntitySystem {


    @Override
    public void init(Entity entity) {

    }

    @Override
    public void update(Entity entity){
        PositionDespawnerComponent posDes = control.extractComponent(entity, PositionDespawnerComponent.class);
        BodyComponent body = control.extractComponent(entity, BodyComponent.class);
        if (posDes == null) return;

        posDes.currentDespawn -= Gdx.graphics.getDeltaTime();

        if (posDes.currentDespawn > 0) return;
        posDes.currentDespawn = posDes.nextDespawn;

        if (body.body.getPosition().x >= posDes.maxPos.x || body.body.getPosition().y >= posDes.maxPos.y){
            control.entityToDelete.add(entity);
        }
    }
}
