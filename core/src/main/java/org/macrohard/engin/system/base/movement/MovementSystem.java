package org.macrohard.engin.system.base.movement;

import com.badlogic.gdx.physics.box2d.Body;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;

public class MovementSystem extends EntitySystem {
    @Override
    public void init(Entity entity) {

    }

    public static float formatOmega(float origAngle, float chAngle, Body body, float damping){
        if (chAngle < 0 && origAngle > 1.5){
            if (Math.abs(3.13f - Math.abs(origAngle)) <= 0.01){
                body.setTransform(body.getPosition().x, body.getPosition().y, -3.14f);
                return 1f;
            } else {
                return -(origAngle - 3.5f) * damping;
            }
        }

        if (chAngle > 1.5 && origAngle < 0){
            if (Math.abs(3.13f - Math.abs(origAngle)) <= 0.01){
                body.setTransform(body.getPosition().x, body.getPosition().y, 3.14f);
                return 1f;
            } else {
                return -(origAngle + 3.5f) * damping;
            }
        }

        return -(origAngle - chAngle) * damping;

    }
}
