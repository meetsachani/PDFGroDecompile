package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$NotPredicate<T> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    final C5380OooOOo0 predicate;

    public Predicates$NotPredicate(C5380OooOOo0 oooOOo0) {
        oooOOo0.getClass();
        this.predicate = oooOOo0;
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
        return ~this.predicate.hashCode();
    }

    public String toString() {
        return "Predicates.not(" + this.predicate + ")";
    }
}
