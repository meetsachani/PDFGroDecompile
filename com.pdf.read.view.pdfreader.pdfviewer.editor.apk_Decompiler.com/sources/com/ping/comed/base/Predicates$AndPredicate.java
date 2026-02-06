package com.ping.comed.base;

import java.io.Serializable;
import java.util.List;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$AndPredicate<T> implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends OooOO0O> components;

    private Predicates$AndPredicate(List<? extends OooOO0O> list) {
        this.components = list;
    }

    public boolean apply(T t) {
        for (int i = 0; i < this.components.size(); i++) {
            if (!((OooOO0O) this.components.get(i)).apply(t)) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$AndPredicate) {
            return this.components.equals(((Predicates$AndPredicate) obj).components);
        }
        return false;
    }

    public int hashCode() {
        return this.components.hashCode() + 306654252;
    }

    public String toString() {
        return "Predicates.and(" + BsUTWEAMAI.COMMA_JOINER.eyd3OXAZgV(this.components) + ")";
    }
}
