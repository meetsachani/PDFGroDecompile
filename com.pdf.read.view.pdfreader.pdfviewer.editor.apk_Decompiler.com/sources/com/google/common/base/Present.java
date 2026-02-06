package com.google.common.base;

import java.util.Collections;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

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

    public T or(T t) {
        C5505OooOOO0.OoooO0O(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    public T orNull() {
        return this.reference;
    }

    public String toString() {
        return C0810OooO0o.OooOO0(new StringBuilder("Optional.of("), this.reference, ")");
    }

    public <V> Optional<V> transform(C5368OooO0o oooO0o) {
        Object apply = oooO0o.apply(this.reference);
        C5505OooOOO0.OoooO0O(apply, "the Function passed to Optional.transform() must not return null.");
        return new Present(apply);
    }

    public Optional<T> or(Optional<? extends T> optional) {
        optional.getClass();
        return this;
    }

    public T or(C5382OooOo oooOo) {
        oooOo.getClass();
        return this.reference;
    }
}
