package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$IsEqualToPredicate implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    private final Object target;

    public boolean apply(Object obj) {
        return this.target.equals(obj);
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

    public <T> C5380OooOOo0 withNarrowedType() {
        return this;
    }

    private Predicates$IsEqualToPredicate(Object obj) {
        this.target = obj;
    }
}
