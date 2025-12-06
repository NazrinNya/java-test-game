package org.macrohard.engin.system.base.projectiles;

import com.badlogic.gdx.math.Vector2;
import org.macrohard.engin.system.Component;

import java.util.Vector;

public class ProjectileComponent implements Component {
    public float speed;
    public float angle;

    public float lifetime = 10f;

    public Vector2 pos;
}
