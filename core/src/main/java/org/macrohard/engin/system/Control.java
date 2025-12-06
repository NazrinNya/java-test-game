package org.macrohard.engin.system;

import org.macrohard.engin.serialization.BasicPrefab;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;

import java.lang.reflect.InvocationTargetException;
import java.util.*;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;
import static org.macrohard.engin.serialization.EntitySerializer.serialize;
import static org.macrohard.engin.system.base.TransformSystem.setPosition;
import static org.macrohard.engin.utils.ReflectionUtilities.exportClasses;

public class Control {
    public HashMap<String, EntitySystem> systems = new HashMap<>();
    public HashMap<String, ArrayList<Listener<? extends Event>>> events = new HashMap<>();
    public List<Entity> entities = new ArrayList<>();
    public Queue<EntitySpawnData> entityToSpawn = new ArrayDeque<>();
    public Queue<Entity> entityToDelete = new ArrayDeque<>();
    public int counter = 0;

    public <T extends Component> T extractComponent(Entity entity, Class<T> componentType){
        for (Component component : entity.components){
            if (componentType.isInstance(component)){
                return (T) component;
            }
        }
        return null;
    }

    @SafeVarargs
    public final <T extends Component> void loadComponent(Entity entity, T... component){
        entity.components.addAll(List.of(component));
    }

    public Entity findEntity(int uid){
        return entities.stream().filter(e -> e.id == uid).findAny().orElse(null);
    }

    public <T extends Component> Entity findEntityByComp(Class<T> comp){
        return entities.stream().filter(e -> e.components.stream().anyMatch(c -> c.getClass() == comp)).findAny().orElse(null);
    }

    public <T extends Component> List<Entity> findEntitiesByComp(Class<T> comp){
        return entities.stream().filter(e -> e.components.stream().anyMatch(c -> c.getClass() == comp)).toList();
    }

    public Entity closestEntity(List<Entity> ents, float posX, float posY){
        double closest = Double.MAX_VALUE;
        Entity closestEntity = null;
        for (Entity ent : ents){
            BodyComponent body = control.extractComponent(ent, BodyComponent.class);
            if (body == null) continue;
            double range = Math.sqrt(Math.pow(posX - body.body.getPosition().x, 2) + Math.pow(posY - body.body.getPosition().y, 2));
            if (range == 0) continue;
            if (range < closest){
                closest = range;
                closestEntity = ent;
            }
        }
        return closestEntity;
    }

    @SafeVarargs
    public final <T extends Component> void removeComponent(Entity entity, T... component){
        entity.components.removeAll(List.of(component));
    }

    public void initializeEntity(Entity entity){
        for (EntitySystem entitySystem : systems.values()){
            entitySystem.init(entity);
        }
    }

    public void disposeEntity(Entity entity){
        for (EntitySystem entitySystem : systems.values()){
            entitySystem.dispose(entity);
        }

        entity.components.clear();
        entities.remove(entity);
    }

    public <T extends Event> void subscribeEvent(Class<T> event, Listener<T> listener){
        control.events.get(event.getSimpleName()).add(listener);
    }

    public void triggerEvent(Event event){
        for (Listener listener : control.events.get(event.getClass().getSimpleName())){
            listener.exec(event);
        }
    }

    public void loadEvents(){
        exportClasses("org.macrohard.engin.system", Event.class).forEach(eventClass -> {
            control.events.put(eventClass.getSimpleName(), new ArrayList<>());
            System.out.println("event loaded: " + eventClass.getSimpleName());
        });
    }

    public void loadSystems(){
        exportClasses("org.macrohard.engin.system", EntitySystem.class).forEach(systemClass -> {
            try {
                EntitySystem system = (EntitySystem) systemClass.getDeclaredConstructors()[0].newInstance();
                system.registerEvents();
                control.systems.put(systemClass.getSimpleName(), system);

                System.out.println("system loaded: " + systemClass.getSimpleName());
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void loadPrefabs(){
        exportClasses("org.macrohard.engin.serialization.prefabs", BasicPrefab.class).forEach(prefabClass -> {
                try {
                    BasicPrefab prefab = (BasicPrefab) prefabClass.getDeclaredConstructors()[0].newInstance();
                    prefab.loadPrefab();

                    prefab.data = serialize(prefab.getClass().getSimpleName(), prefab.components);

                    System.out.println("prefab loaded: " + prefab.data);
                } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    public <T> int queueEntitySpawn(Class<T> prefabClass, float x, float y){
        entityToSpawn.add(new EntitySpawnData((Class<BasicPrefab>) prefabClass, x, y));
        return counter;
    }

    public <T> int queueEntitySpawn(Class<T> prefabClass, float x, float y, Executor loader){
        entityToSpawn.add(new EntitySpawnData((Class<BasicPrefab>) prefabClass, x, y, loader));
        return counter;
    }

    public <T> int queueEntitySpawn(Class<T> prefabClass){
        entityToSpawn.add(new EntitySpawnData((Class<BasicPrefab>) prefabClass));
        return counter;
    }

    public <T> Entity spawnEntity(Class<T> prefabClass, float x, float y){
        Entity entity = prefabs.get(prefabClass.getSimpleName()).loadEntity();
        control.initializeEntity(entity);
        setPosition(entity, x, y);

        entities.add(entity);

        return entity;
    }

    public <T> Entity spawnEntity(EntitySpawnData data){
        Entity entity = prefabs.get(data.prefab.getSimpleName()).loadEntity();
        if (data.loader != null) {
            data.loader.exec(entity);
        }
        control.initializeEntity(entity);
        setPosition(entity, data.x, data.y);

        entities.add(entity);

        return entity;
    }

    public <T> Entity spawnEntity(Class<T> prefabClass){
        Entity entity = prefabs.get(prefabClass.getSimpleName());
        control.initializeEntity(entity);

        entities.add(entity);
        return entity;
    }


    public void updateSystems(){
        for (Entity entity : entities){
            for (EntitySystem entitySystem : systems.values()){
                entitySystem.update(entity);
            }
        }
    }
}
