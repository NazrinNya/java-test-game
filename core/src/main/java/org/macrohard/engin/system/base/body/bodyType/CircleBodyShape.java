package org.macrohard.engin.system.base.body.bodyType;

import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import org.macrohard.engin.serialization.annotations.UseClassName;
import org.macrohard.engin.system.base.body.BodyShape;

public class CircleBodyShape implements BodyShape {
    @UseClassName
    public CircleShape shape = new CircleShape();

    public int radius = 10;

    @Override
    public FixtureDef makeFixture() {
        shape.setRadius(10);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1;

        return fixtureDef;
    }
}
