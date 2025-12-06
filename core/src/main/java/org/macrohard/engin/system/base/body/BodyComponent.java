package org.macrohard.engin.system.base.body;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import org.macrohard.engin.serialization.annotations.ExtractFields;
import org.macrohard.engin.serialization.annotations.SerializeField;
import org.macrohard.engin.system.Component;
import org.macrohard.engin.system.base.body.bodyType.CircleBodyShape;

public class BodyComponent implements Component {
    public Body body;

    @SerializeField(clazz = BodyDef.BodyType.class, type = "enum")
    public BodyDef.BodyType bodyType = BodyDef.BodyType.DynamicBody;

    @ExtractFields
    public BodyShape bodyShape = new CircleBodyShape();

    float x = 0;
    float y = 0;

/*
    public void init(){
        bodyShape.update();

        Shape shape = (Shape) bodyShape.extractData("shape");

        BodyDef bodyDef = new BodyDef();
        bodyDef.type = bodyType;
        bodyDef.position.set(getLinkedEntity().positionX, getLinkedEntity().positionY);

        body = world.createBody(bodyDef);

        body.createFixture(shape, 1);

        bodyShape.dispose();
    }

    @Override
    public void update() {
        getLinkedEntity().positionX = body.getPosition().x;
        getLinkedEntity().positionY = body.getPosition().y;
    }*/


}
