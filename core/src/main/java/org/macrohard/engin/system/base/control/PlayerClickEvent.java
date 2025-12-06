package org.macrohard.engin.system.base.control;

import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.Event;

public class PlayerClickEvent extends Event {
    public Entity ent;

    public PlayerClickEvent(Entity ent){
        this.ent = ent;
    }
}
