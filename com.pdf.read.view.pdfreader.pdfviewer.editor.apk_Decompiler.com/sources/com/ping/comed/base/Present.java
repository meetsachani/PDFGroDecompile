package com.ping.comed.base;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collections;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOOOO;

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

    public <V> Optional<V> transform(OooO0OO oooO0OO) {
        Object apply = oooO0OO.apply(this.reference);
        C6887OooO0oo.OooOOO(apply, "the Function passed to Optional.transform() must not return null.");
        return new Present(apply);
    }

    public T or(T t) {
        C6887OooO0oo.OooOOO(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    public T or(OooOOOO oooOOOO) {
        oooOOOO.getClass();
        return this.reference;
    }
}
