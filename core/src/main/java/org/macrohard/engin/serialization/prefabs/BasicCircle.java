package org.macrohard.engin.serialization.prefabs;

import com.badlogic.gdx.physics.box2d.BodyDef;
import org.macrohard.engin.serialization.BasicPrefab;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;

import java.util.ArrayList;
import java.util.HashMap;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;

public class BasicCircle extends BasicEntity {
    public BasicCircle() {
        BodyComponent bodyComponent = new BodyComponent();

        control.loadComponent(this, bodyComponent);
    }
}
