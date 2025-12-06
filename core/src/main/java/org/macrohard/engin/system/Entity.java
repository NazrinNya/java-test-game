package org.macrohard.engin.system;

import java.util.ArrayList;
import java.util.HashMap;

import static org.macrohard.engin.Main.control;

public class Entity{
    public ArrayList<Component> components = new ArrayList<>();

    public int id;
    public String prefab;

    public Entity(){
        this.id = control.counter;
        control.counter++;
    }
}
