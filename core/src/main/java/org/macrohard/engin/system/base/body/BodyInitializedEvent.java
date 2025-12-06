package org.macrohard.engin.system.base.body;

import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.Event;

public class BodyInitializedEvent extends Event {
    public Entity ent;

    public BodyInitializedEvent(Entity ent){
        this.ent = ent;
    }
}
