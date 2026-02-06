package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Functions$PredicateFunction<T> implements C5368OooO0o, Serializable {
    private static final long serialVersionUID = 0;
    private final C5380OooOOo0 predicate;

    public boolean equals(Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        return "Functions.forPredicate(" + this.predicate + ")";
    }

    private Functions$PredicateFunction(C5380OooOOo0 oooOOo0) {
        oooOOo0.getClass();
        this.predicate = oooOOo0;
    }

    public Boolean apply(T t) {
        return Boolean.valueOf(this.predicate.apply(t));
    }
}
