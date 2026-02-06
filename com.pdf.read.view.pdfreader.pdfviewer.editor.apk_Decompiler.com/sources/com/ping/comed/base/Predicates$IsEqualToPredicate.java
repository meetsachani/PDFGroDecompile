package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$IsEqualToPredicate<T> implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    private final T target;

    private Predicates$IsEqualToPredicate(T t) {
        this.target = t;
    }

    public boolean apply(T t) {
        return this.target.equals(t);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$IsEqualToPredicate) {
            return this.target.equals(((Predicates$IsEqualToPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return C0810OooO0o.OooOO0(new StringBuilder("Predicates.equalTo("), this.target, ")");
    }
}
