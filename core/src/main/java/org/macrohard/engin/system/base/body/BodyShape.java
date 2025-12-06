package org.macrohard.engin.system.base.body;

import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.Shape;
import org.macrohard.engin.system.DataField;

public interface BodyShape extends DataField {
    public FixtureDef makeFixture();

}
