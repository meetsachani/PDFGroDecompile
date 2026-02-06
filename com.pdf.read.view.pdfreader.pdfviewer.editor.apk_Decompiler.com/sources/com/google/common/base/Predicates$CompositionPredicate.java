package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$CompositionPredicate<A, B> implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    final C5368OooO0o f;
    final C5380OooOOo0 p;

    public boolean apply(A a) {
        return this.p.apply(this.f.apply(a));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Predicates$CompositionPredicate)) {
            return false;
        }
        Predicates$CompositionPredicate predicates$CompositionPredicate = (Predicates$CompositionPredicate) obj;
        return this.f.equals(predicates$CompositionPredicate.f) && this.p.equals(predicates$CompositionPredicate.p);
    }

    public int hashCode() {
        return this.f.hashCode() ^ this.p.hashCode();
    }

    public String toString() {
        return this.p + "(" + this.f + ")";
    }

    private Predicates$CompositionPredicate(C5380OooOOo0 oooOOo0, C5368OooO0o oooO0o) {
        oooOOo0.getClass();
        this.p = oooOOo0;
        oooO0o.getClass();
        this.f = oooO0o;
    }
}
