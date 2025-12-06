package org.macrohard.engin.serialization;

import org.macrohard.engin.serialization.annotations.ExtractFields;
import org.macrohard.engin.serialization.annotations.UseClassName;
import org.macrohard.engin.system.Component;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

public class EntitySerializer {
    public static HashMap<String, Object> serialize(String name, Component... components) throws IllegalAccessException {
        HashMap<String, Object> data = new HashMap<>();
        data.put("name", name);
        for (Component component : components){
            String componentName = component.getClass().getSimpleName();
            data.put(name + "." + componentName, component.getClass().getName());
            data.putAll(getFields(component, componentName + "."));
        }
        return data;
    }

    public static HashMap<String, Object> serialize(String name, List<Component> components) throws IllegalAccessException {
        HashMap<String, Object> data = new HashMap<>();
        data.put("name", name);
        for (Component component : components){
            String componentName = component.getClass().getSimpleName();
            data.put(name + "." + componentName, component.getClass().getName());
            data.putAll(getFields(component, componentName + "."));
        }
        return data;
    }

    public static HashMap<String, Object> getFields(Object component, String keyName) throws IllegalAccessException { // yeah no this gotta be fucking KILLER tho.
        HashMap<String, Object> hmap = new HashMap<>();
        for (Field field: component.getClass().getFields()){
            if (field.isAnnotationPresent(ExtractFields.class)){
                field.setAccessible(true);
                hmap.put(keyName + field.getName(), field.get(component));
                hmap.putAll(getFields(field.get(component),  keyName + field.get(component).getClass().getSimpleName() + "."));
                continue;
            }
            hmap.put(keyName + field.getName(), field.isAnnotationPresent(UseClassName.class) ? field.get(component).getClass().getName(): field.get(component));
        }
        return hmap;
    }

    public static <T> void writeFields(T component, HashMap<String, Object> data, String keyName) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException, InstantiationException {
        for (Field field: component.getClass().getFields()){
            Object fieldData = data.get(keyName + "." + field.getName());
            field.set(component, field.isAnnotationPresent(UseClassName.class) ? Class.forName((String) fieldData).getConstructors()[0].newInstance() : fieldData);
            if (field.isAnnotationPresent(ExtractFields.class)){
                field.set(component, fieldData);
                writeFields(field.get(component), data, keyName + "." + field.get(component).getClass().getSimpleName());
            }
        }
    }



}
