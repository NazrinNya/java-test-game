package org.macrohard.engin.system.base.generator;

import com.badlogic.gdx.math.Vector2;
import org.macrohard.engin.serialization.BasicPrefab;
import org.macrohard.engin.system.Component;

public class EntityGeneratorComponent implements Component {
    public String entity = "EnemyShip";
    public Vector2 rad1 = new Vector2(1000, 600);
    public Vector2 rad2 = new Vector2(1100, 650);

    public float cooldown = 2f;
    public float currentCooldown = 0f;
}
