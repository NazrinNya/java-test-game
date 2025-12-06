package org.macrohard.engin.system;

public interface Listener<T extends Event> {
    void exec(T event);
}
