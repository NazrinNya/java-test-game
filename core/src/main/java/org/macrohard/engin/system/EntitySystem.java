package org.macrohard.engin.system;

public abstract class EntitySystem {
    public abstract void init(Entity entity);

    public void registerEvents() {}

    public void update() {}

    public void update(Entity ent){};

    public void dispose(Entity entity){

    }
}
