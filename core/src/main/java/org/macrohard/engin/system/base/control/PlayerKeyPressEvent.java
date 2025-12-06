package org.macrohard.engin.system.base.control;

import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.Event;

public class PlayerKeyPressEvent extends Event {
    public int key;

    public Entity ent;

    public PlayerKeyPressEvent(int key, Entity ent){
        this.key = key;
        this.ent = ent;
    }
}
