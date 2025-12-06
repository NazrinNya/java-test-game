package org.macrohard.engin.serialization.prefabs.bullets;

import com.badlogic.gdx.physics.box2d.BodyDef;
import org.macrohard.engin.serialization.prefabs.BasicCircle;
import org.macrohard.engin.serialization.prefabs.BasicEntity;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.body.bodyType.RectangleBodyShape;

import static org.macrohard.engin.Main.control;

public class BasicBullet extends BasicEntity {
    public BasicBullet(){
        BodyComponent bodyComponent = new BodyComponent();
        bodyComponent.bodyType = BodyDef.BodyType.KinematicBody;
        RectangleBodyShape rectangleBodyShape = new RectangleBodyShape();
        rectangleBodyShape.height = 1;
        rectangleBodyShape.width = 5f;

        bodyComponent.bodyShape = rectangleBodyShape;

        control.loadComponent(this, bodyComponent);
    }
}
