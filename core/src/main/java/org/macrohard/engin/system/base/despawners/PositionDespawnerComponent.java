package org.macrohard.engin.system.base.despawners;

import com.badlogic.gdx.math.Vector2;
import org.macrohard.engin.system.Component;

public class PositionDespawnerComponent implements Component {
    public Vector2 maxPos = new Vector2(1150, 690);

    public float nextDespawn = 5f;
    public float currentDespawn = 5f;
}
