package org.macrohard.engin.system.base;

import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;

import static org.macrohard.engin.Main.control;

public class TransformSystem extends EntitySystem {
    @Override
    public void init(Entity entity) {

    }

    public static void setPosition(Entity ent, float x, float y){
        if (control.extractComponent(ent, BodyComponent.class) != null){
            BodyComponent bodyComponent = control.extractComponent(ent, BodyComponent.class);
            bodyComponent.body.setTransform(x, y, 0);
        }

        if (control.extractComponent(ent, TransformComponent.class) != null){
            TransformComponent transformComponent = control.extractComponent(ent, TransformComponent.class);
            transformComponent.pos.set(x, y);
        }
    }
}
