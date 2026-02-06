package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOO0O;

class Functions$PredicateFunction<T> implements OooO0OO, Serializable {
    private static final long serialVersionUID = 0;
    private final OooOO0O predicate;

    private Functions$PredicateFunction(OooOO0O oooOO0O) {
        oooOO0O.getClass();
        this.predicate = oooOO0O;
    }

    public Boolean apply(T t) {
        return Boolean.valueOf(this.predicate.apply(t));
    }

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
        return "forPredicate(" + this.predicate + ")";
    }
}
