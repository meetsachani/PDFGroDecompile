package com.ping.comed.base;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collections;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOOOO;

final class Absent<T> extends Optional<T> {
    static final Absent<Object> INSTANCE = new Absent<>();
    private static final long serialVersionUID = 0;

    private Absent() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> Optional<T> withType() {
        return INSTANCE;
    }

    public Set<T> asSet() {
        return Collections.emptySet();
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public T get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public int hashCode() {
        return 1502476572;
    }

    public boolean isPresent() {
        return false;
    }

    public Optional<T> or(Optional<? extends T> optional) {
        optional.getClass();
        return optional;
    }

    public T orNull() {
        return null;
    }

    public String toString() {
        return "Optional.absent()";
    }

    public <V> Optional<V> transform(OooO0OO oooO0OO) {
        oooO0OO.getClass();
        return Optional.absent();
    }

    public T or(T t) {
        C6887OooO0oo.OooOOO(t, "use Optional.orNull() instead of Optional.or(null)");
        return t;
    }

    public T or(OooOOOO oooOOOO) {
        T t = oooOOOO.get();
        C6887OooO0oo.OooOOO(t, "use Optional.orNull() instead of a Supplier that returns null");
        return t;
    }
}
