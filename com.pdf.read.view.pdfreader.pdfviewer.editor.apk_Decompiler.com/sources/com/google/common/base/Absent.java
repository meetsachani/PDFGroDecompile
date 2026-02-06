package com.google.common.base;

import java.util.Collections;
import java.util.Set;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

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
        return 2040732332;
    }

    public boolean isPresent() {
        return false;
    }

    public T or(T t) {
        C5505OooOOO0.OoooO0O(t, "use Optional.orNull() instead of Optional.or(null)");
        return t;
    }

    public T orNull() {
        return null;
    }

    public String toString() {
        return "Optional.absent()";
    }

    public <V> Optional<V> transform(C5368OooO0o oooO0o) {
        oooO0o.getClass();
        return Optional.absent();
    }

    public T or(C5382OooOo oooOo) {
        T t = oooOo.get();
        C5505OooOOO0.OoooO0O(t, "use Optional.orNull() instead of a Supplier that returns null");
        return t;
    }

    public Optional<T> or(Optional<? extends T> optional) {
        optional.getClass();
        return optional;
    }
}
