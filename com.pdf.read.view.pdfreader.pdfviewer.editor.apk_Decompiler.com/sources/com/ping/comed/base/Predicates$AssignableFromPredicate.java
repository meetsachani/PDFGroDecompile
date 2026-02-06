package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$AssignableFromPredicate implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    private Predicates$AssignableFromPredicate(Class<?> cls) {
        cls.getClass();
        this.clazz = cls;
    }

    public boolean apply(Class<?> cls) {
        return this.clazz.isAssignableFrom(cls);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Predicates$AssignableFromPredicate) && this.clazz == ((Predicates$AssignableFromPredicate) obj).clazz;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    public String toString() {
        return "Predicates.assignableFrom(" + this.clazz.getName() + ")";
    }
}
