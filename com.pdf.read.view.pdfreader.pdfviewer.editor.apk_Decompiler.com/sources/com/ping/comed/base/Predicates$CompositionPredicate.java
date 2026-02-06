package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOO0O;

class Predicates$CompositionPredicate<A, B> implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    final OooO0OO f;
    final OooOO0O p;

    private Predicates$CompositionPredicate(OooOO0O oooOO0O, OooO0OO oooO0OO) {
        oooOO0O.getClass();
        this.p = oooOO0O;
        oooO0OO.getClass();
        this.f = oooO0OO;
    }

    public boolean apply(A a) {
        return this.p.apply(this.f.apply(a));
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$CompositionPredicate) {
            Predicates$CompositionPredicate predicates$CompositionPredicate = (Predicates$CompositionPredicate) obj;
            return this.f.equals(predicates$CompositionPredicate.f) && this.p.equals(predicates$CompositionPredicate.p);
        }
    }

    public int hashCode() {
        return this.f.hashCode() ^ this.p.hashCode();
    }

    public String toString() {
        return this.p.toString() + "(" + this.f.toString() + ")";
    }
}
