package org.macrohard.engin.serialization.prefabs;

import com.badlogic.gdx.physics.box2d.BodyDef;
import org.macrohard.engin.serialization.BasicPrefab;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.body.BodyShape;
import org.macrohard.engin.system.base.body.bodyType.RectangleBodyShape;
import org.macrohard.engin.system.base.control.ActivePlayerControllerComponent;
import org.macrohard.engin.system.base.movement.MovementSpeedComponent;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;

public class BasicPlatform extends BasicPrefab {
    public BasicPlatform() {
        BodyComponent bodyComponent = new BodyComponent();
        bodyComponent.bodyType = BodyDef.BodyType.StaticBody;
        RectangleBodyShape rectangleBodyShape = new RectangleBodyShape();
        rectangleBodyShape.height = 1;
        rectangleBodyShape.width = 12500f;

        bodyComponent.bodyShape = rectangleBodyShape;

        control.loadComponent(this, bodyComponent);
    }
}
