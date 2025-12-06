package org.macrohard.engin;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.physics.box2d.joints.DistanceJoint;
import com.badlogic.gdx.physics.box2d.joints.DistanceJointDef;
import org.macrohard.engin.render.ShapeRender;
import org.macrohard.engin.serialization.BasicPrefab;
import org.macrohard.engin.serialization.prefabs.BasicCircle;
import org.macrohard.engin.serialization.prefabs.BasicPlatform;
import org.macrohard.engin.serialization.prefabs.generators.BasicGenerator;
import org.macrohard.engin.serialization.prefabs.ship.EnemyShip;
import org.macrohard.engin.serialization.prefabs.ship.PlayerShip;
import org.macrohard.engin.system.Control;
import org.macrohard.engin.system.Entity;
import org.macrohard.engin.system.EntitySpawnData;
import org.macrohard.engin.system.base.control.PlayerKeyPressEvent;
import org.macrohard.engin.system.base.projectiles.ProjectileHitEvent;

import java.util.HashMap;

import static org.macrohard.engin.serialization.EntitySerializer.serialize;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    public static World world;

    public static Control control = new Control();
    Box2DDebugRenderer debugRenderer;
    OrthographicCamera camera;
    ShapeRender shapeRender;
    Entity circle;

    public static int vX = 960;
    public static int vY = 540;

    public static HashMap<String, BasicPrefab> prefabs = new HashMap<>(); // Same shit as entities, but not initialized. They also wont be affected by update


    @Override
    public void create() {
        debugRenderer = new Box2DDebugRenderer();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, vX, vY);

        world = new World(new Vector2(0,0), true);

        control.loadPrefabs();
        control.loadEvents();
        control.loadSystems();
        System.out.println(prefabs.keySet());
        control.spawnEntity(BasicGenerator.class, 250, 250);

        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {
                control.triggerEvent(new ProjectileHitEvent(contact.getFixtureA().getBody(), contact.getFixtureB().getBody()));
            }

            @Override
            public void endContact(Contact contact) {

            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {

            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {

            }
        });
    }
    @Override
    public void render() {
        while (!control.entityToSpawn.isEmpty()){
            EntitySpawnData data = control.entityToSpawn.poll();
            control.spawnEntity(data);
        }
        while (!control.entityToDelete.isEmpty()){
            control.disposeEntity(control.entityToDelete.poll());
        }

        control.updateSystems();
        world.step(Gdx.graphics.getDeltaTime(), 6, 2);
        Gdx.gl.glClearColor(0,0,0,125);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        debugRenderer.render(world,camera.combined);
        camera.update();
    }

    @Override
    public void dispose() {

    }

    @Override
    public void resize(int width, int height){

    }

    public void connectBodies(Body b1, Body b2){
        DistanceJointDef defJoint = new DistanceJointDef();
        defJoint.length =555;
        defJoint.initialize(b1, b2, new Vector2(b1.getPosition().x,b1.getPosition().y + 10), new Vector2(b2.getPosition().x,b2.getPosition().y));

        DistanceJoint joint = (DistanceJoint) world.createJoint(defJoint);
    }
}
