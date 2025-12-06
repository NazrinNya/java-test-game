package org.macrohard.engin.serialization;

import org.macrohard.engin.system.Component;
import org.macrohard.engin.system.Entity;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;
import static org.macrohard.engin.serialization.EntitySerializer.writeFields;

public abstract class BasicPrefab extends Entity
{
    public HashMap<String, Object> data;

    public void loadPrefab() {
        prefabs.put(this.getClass().getSimpleName(), this);
    }

    public Entity loadEntity(){
        Entity entity = new Entity();
        entity.prefab = this.getClass().getSimpleName();
        makeComponents(entity);
        try {
            writeEntity(entity);
        } catch (ClassNotFoundException | InvocationTargetException | IllegalAccessException | InstantiationException e) {
            throw new RuntimeException(e);
        }

        return entity;
    }

    public Entity makeComponents(Entity entity){
        for (String componentName : this.data.keySet().stream().filter(k -> k.contains((CharSequence) data.get("name"))).toList()){
            try {
                control.loadComponent(entity, (Component) Class.forName((String) data.get(componentName)).getDeclaredConstructors()[0].newInstance());
            } catch (ClassNotFoundException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        return entity;
    }

    public Entity writeEntity(Entity entity) throws ClassNotFoundException, InvocationTargetException, IllegalAccessException, InstantiationException {
        for (Component component : entity.components){
            writeFields(component, this.data, component.getClass().getSimpleName());
        }
        return entity;
    }
}
