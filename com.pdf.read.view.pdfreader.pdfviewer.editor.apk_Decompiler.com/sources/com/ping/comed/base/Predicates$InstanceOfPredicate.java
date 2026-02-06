package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$InstanceOfPredicate implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    private Predicates$InstanceOfPredicate(Class<?> cls) {
        cls.getClass();
        this.clazz = cls;
    }

    public boolean apply(Object obj) {
        return this.clazz.isInstance(obj);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Predicates$InstanceOfPredicate) && this.clazz == ((Predicates$InstanceOfPredicate) obj).clazz;
    }

    public int hashCode() {
        return this.clazz.hashCode();
    }

    public String toString() {
        return "Predicates.instanceOf(" + this.clazz.getName() + ")";
    }
}
