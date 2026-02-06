package com.google.common.base;

import java.io.Serializable;
import java.util.List;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$OrPredicate<T> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends C5380OooOOo0> components;

    public boolean apply(T t) {
        for (int i = 0; i < this.components.size(); i++) {
            if (((C5380OooOOo0) this.components.get(i)).apply(t)) {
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
        return R7N8DF4OVS.HISPj7KHQ7(this.components, "or");
    }

    private Predicates$OrPredicate(List<? extends C5380OooOOo0> list) {
        this.components = list;
    }
}
