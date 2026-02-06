package com.ping.abis.client.repackaged.com.ping.comed.base;

import java.util.Collections;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00O0oo.C7277DxDJysLV5r;
import oOOO0O0O.oO00O0oo.C7279R7N8DF4OVS;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class Present<T> extends Optional<T> {
    private static final long serialVersionUID = 0;
    private final T reference;

    public Present(T t) {
        this.reference = t;
    }

    public Set<T> asSet() {
        return Collections.singleton(this.reference);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Present) {
            return this.reference.equals(((Present) obj).reference);
        }
        return false;
    }

    public T get() {
        return this.reference;
    }

    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    public boolean isPresent() {
        return true;
    }

    public Optional<T> or(Optional<? extends T> optional) {
        optional.getClass();
        return this;
    }

    public T orNull() {
        return this.reference;
    }

    public String toString() {
        return C0810OooO0o.OooOO0(new StringBuilder("Optional.of("), this.reference, ")");
    }

    public <V> Optional<V> transform(C7277DxDJysLV5r dxDJysLV5r) {
        Object apply = dxDJysLV5r.apply(this.reference);
        C8368OooOo0o.OooOOo(apply, "the Function passed to Optional.transform() must not return null.");
        return new Present(apply);
    }

    public T or(T t) {
        C8368OooOo0o.OooOOo(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    public T or(C7279R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.getClass();
        return this.reference;
    }
}
