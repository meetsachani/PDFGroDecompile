package com.google.common.base;

import java.io.Serializable;
import java.util.Collection;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$InPredicate<T> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    private final Collection<?> target;

    public boolean apply(T t) {
        try {
            return this.target.contains(t);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$InPredicate) {
            return this.target.equals(((Predicates$InPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return "Predicates.in(" + this.target + ")";
    }

    private Predicates$InPredicate(Collection<?> collection) {
        collection.getClass();
        this.target = collection;
    }
}
