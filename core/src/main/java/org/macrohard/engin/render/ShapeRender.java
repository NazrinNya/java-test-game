package org.macrohard.engin.render;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.PolygonShape;

public class ShapeRender {
    ShapeRenderer shapeRenderer;
    Camera camera;

    public ShapeRender(Camera camera){
        this.camera = camera;
        shapeRenderer = new ShapeRenderer();
    }

    public void drawCircle(Body body, float radius){
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.identity();
        shapeRenderer.translate(body.getPosition().x,body.getPosition().y,0);
        shapeRenderer.rotate(0,0,1,(float) (body.getAngle() * 180/Math.PI));
        shapeRenderer.circle(0,0, radius, 15);
        shapeRenderer.end();
    }

    public void drawRectangle(Body body, float w, float h){
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.setColor(Color.GRAY);

        shapeRenderer.identity();

        shapeRenderer.rect(body.getPosition().x-w/2, body.getPosition().y, w,h);

        shapeRenderer.end();
    }
}
