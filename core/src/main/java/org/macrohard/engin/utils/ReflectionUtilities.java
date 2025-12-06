package org.macrohard.engin.utils;

import org.reflections.Reflections;
import org.reflections.scanners.SubTypesScanner;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ReflectionUtilities {
    public static <T> Set<Class<? extends T>> exportClasses(String packageName, Class<T> subClass) {
        Reflections reflections = new Reflections(packageName, new SubTypesScanner(false));
        return reflections.getSubTypesOf(subClass);
    }
}
