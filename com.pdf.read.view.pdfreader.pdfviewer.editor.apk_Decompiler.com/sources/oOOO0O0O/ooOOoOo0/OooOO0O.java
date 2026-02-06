package oOOO0O0O.oOOOOoO0;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface OooOO0O {
    boolean encoded() default false;

    String value();
}
