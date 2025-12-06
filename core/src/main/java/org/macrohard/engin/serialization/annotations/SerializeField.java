package org.macrohard.engin.serialization.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface SerializeField {
    public Class<?> clazz();
    public String type() default "";
}
