package org.macrohard.engin.system.base.generator;

import com.badlogic.gdx.Gdx;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySystem;

import static com.badlogic.gdx.math.MathUtils.clamp;
import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;

public class EntityGeneratorSystem extends EntitySystem {
    @Override
    public void init(Entity entity) {

    }

    @Override
    public void update(Entity entity){
        EntityGeneratorComponent generator = control.extractComponent(entity, EntityGeneratorComponent.class);
        if (generator == null) return;

        generator.currentCooldown -= Gdx.graphics.getDeltaTime();
        if (generator.currentCooldown > 0) return;

        control.queueEntitySpawn(
            prefabs.get(generator.entity).getClass(),
            (float) (Math.random() * generator.rad2.x),
            (float) (Math.random() * generator.rad2.y)
        );

        generator.currentCooldown = generator.cooldown;
    }
}
