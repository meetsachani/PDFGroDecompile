package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.util.Collections;
import java.util.Set;
import oOOO0O0O.oO00O0oo.C7277DxDJysLV5r;
import oOOO0O0O.oO00O0oo.C7279R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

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

    public <V> Optional<V> transform(C7277DxDJysLV5r dxDJysLV5r) {
        dxDJysLV5r.getClass();
        return Optional.absent();
    }

    public T or(T t) {
        C8368OooOo0o.OooOOo(t, "use Optional.orNull() instead of Optional.or(null)");
        return t;
    }

    public T or(C7279R7N8DF4OVS r7n8df4ovs) {
        T t = r7n8df4ovs.get();
        C8368OooOo0o.OooOOo(t, "use Optional.orNull() instead of a Supplier that returns null");
        return t;
    }
}
