package org.macrohard.engin.serialization.prefabs.ship;

import com.badlogic.gdx.physics.box2d.BodyDef;
import org.macrohard.engin.serialization.prefabs.BasicEntity;
import org.macrohard.engin.system.base.body.BodyComponent;
import org.macrohard.engin.system.base.body.bodyType.RectangleBodyShape;
import org.macrohard.engin.system.base.projectiles.GunComponent;

import static org.macrohard.engin.Main.control;
import static org.macrohard.engin.Main.prefabs;

public class BasicShip extends BasicEntity {
    public BasicShip(){
        BodyComponent bodyComponent = new BodyComponent();
        bodyComponent.bodyType = BodyDef.BodyType.DynamicBody;
        RectangleBodyShape rectangleBodyShape = new RectangleBodyShape();
        rectangleBodyShape.height = 2.5f;
        rectangleBodyShape.width = 5f;

        bodyComponent.bodyShape = rectangleBodyShape;

        GunComponent gunComponent = new GunComponent();
        gunComponent.projectile = "BasicBullet";
        gunComponent.offset = 15f;


        control.loadComponent(this, bodyComponent, gunComponent);
    }
}
