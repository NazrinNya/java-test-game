package org.macrohard.engin.system.base.projectiles;

import com.badlogic.gdx.physics.box2d.Body;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.Event;

public class ProjectileHitEvent extends Event {
    public Body body1;
    public Body body2;

    public ProjectileHitEvent(Body body1, Body body2){
        this.body1 = body1;
        this.body2 = body2;
    }
}
