package com.ping.comed.base;

import java.io.Serializable;
import java.util.List;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$OrPredicate<T> implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends OooOO0O> components;

    private Predicates$OrPredicate(List<? extends OooOO0O> list) {
        this.components = list;
    }

    public boolean apply(T t) {
        for (int i = 0; i < this.components.size(); i++) {
            if (((OooOO0O) this.components.get(i)).apply(t)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$OrPredicate) {
            return this.components.equals(((Predicates$OrPredicate) obj).components);
        }
        return false;
    }

    public int hashCode() {
        return this.components.hashCode() + 87855567;
    }

    public String toString() {
        return "Predicates.or(" + BsUTWEAMAI.COMMA_JOINER.eyd3OXAZgV(this.components) + ")";
    }
}
