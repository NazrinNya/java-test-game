package org.macrohard.engin.serialization.prefabs.generators;

import org.macrohard.engin.serialization.prefabs.BasicEntity;
import org.macrohard.engin.system.base.generator.EntityGeneratorComponent;

import static org.macrohard.engin.Main.control;

public class BasicGenerator extends BasicEntity {
    public BasicGenerator(){
        EntityGeneratorComponent entityGeneratorComponent = new EntityGeneratorComponent();
        entityGeneratorComponent.cooldown = 0.3f;
        control.loadComponent(this, entityGeneratorComponent);
    }
}
