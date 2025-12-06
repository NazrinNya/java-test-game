package org.macrohard.engin.system;

import org.macrohard.engin.serialization.BasicPrefab;

public class EntitySpawnData {
    Class<BasicPrefab> prefab;
    float x = 0;
    float y = 0;

    public Executor loader;

    public EntitySpawnData(Class<BasicPrefab> prefab, float x, float y){
        this.prefab = prefab;
        this.x = x;
        this.y = y;
    }

    public EntitySpawnData(Class<BasicPrefab> prefab, float x, float y, Executor loader){
        this.prefab = prefab;
        this.x = x;
        this.y = y;
        this.loader = loader;
    }

    public EntitySpawnData(Class<BasicPrefab> prefab){
        this.prefab = prefab;
    }
}
