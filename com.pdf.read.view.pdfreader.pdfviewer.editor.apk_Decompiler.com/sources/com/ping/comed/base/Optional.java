package com.ping.comed.base;

import java.io.Serializable;
import java.util.Set;
import oOOO0O0O.o0Ooo0oO.C5377OooOOOO;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOOOO;

public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t) {
        return t == null ? absent() : new Present(t);
    }

    public static <T> Optional<T> of(T t) {
        t.getClass();
        return new Present(t);
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        iterable.getClass();
        return new C5377OooOOOO(iterable, 2);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(T t);

    public abstract T or(OooOOOO oooOOOO);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(OooO0OO oooO0OO);
}
