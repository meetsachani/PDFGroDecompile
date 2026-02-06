package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$NotPredicate<T> implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    final OooOO0O predicate;

    public Predicates$NotPredicate(OooOO0O oooOO0O) {
        oooOO0O.getClass();
        this.predicate = oooOO0O;
    }

    public boolean apply(T t) {
        return !this.predicate.apply(t);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$NotPredicate) {
            return this.predicate.equals(((Predicates$NotPredicate) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        return "Predicates.not(" + this.predicate.toString() + ")";
    }
}
