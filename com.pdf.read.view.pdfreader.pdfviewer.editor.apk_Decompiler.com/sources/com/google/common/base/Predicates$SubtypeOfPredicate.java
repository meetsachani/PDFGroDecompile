package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$SubtypeOfPredicate implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    public boolean equals(Object obj) {
        return (obj instanceof Predicates$SubtypeOfPredicate) && this.clazz == ((Predicates$SubtypeOfPredicate) obj).clazz;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    public String toString() {
        return "Predicates.subtypeOf(" + this.clazz.getName() + ")";
    }

    private Predicates$SubtypeOfPredicate(Class<?> cls) {
        cls.getClass();
        this.clazz = cls;
    }

    public boolean apply(Class<?> cls) {
        return this.clazz.isAssignableFrom(cls);
    }
}
