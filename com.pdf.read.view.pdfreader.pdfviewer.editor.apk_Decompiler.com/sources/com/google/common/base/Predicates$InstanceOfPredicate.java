package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$InstanceOfPredicate<T> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    private final Class<?> clazz;

    public boolean apply(T t) {
        return this.clazz.isInstance(t);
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

    private Predicates$InstanceOfPredicate(Class<?> cls) {
        cls.getClass();
        this.clazz = cls;
    }
}
