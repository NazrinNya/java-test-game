package org.macrohard.engin.system.base.body.bodyType;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import org.macrohard.engin.serialization.annotations.UseClassName;
import org.macrohard.engin.system.base.body.BodyShape;

public class RectangleBodyShape implements BodyShape {
    @UseClassName
    public PolygonShape shape = new PolygonShape();;

    public float height = 10;
    public float width = 10;

    @Override
    public FixtureDef makeFixture() {
        shape.setAsBox(width, height);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1;

        return fixtureDef;
    }
}
