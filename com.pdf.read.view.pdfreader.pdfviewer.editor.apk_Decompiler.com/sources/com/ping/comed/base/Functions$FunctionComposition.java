package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.OooO0OO;

class Functions$FunctionComposition<A, B, C> implements OooO0OO, Serializable {
    private static final long serialVersionUID = 0;
    private final OooO0OO f;
    private final OooO0OO g;

    public Functions$FunctionComposition(OooO0OO oooO0OO, OooO0OO oooO0OO2) {
        oooO0OO.getClass();
        this.g = oooO0OO;
        oooO0OO2.getClass();
        this.f = oooO0OO2;
    }

    public C apply(A a) {
        return this.g.apply(this.f.apply(a));
    }

    public boolean equals(Object obj) {
        if (obj instanceof Functions$FunctionComposition) {
            Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
            return this.f.equals(functions$FunctionComposition.f) && this.g.equals(functions$FunctionComposition.g);
        }
    }

    public int hashCode() {
        return this.f.hashCode() ^ this.g.hashCode();
    }

    public String toString() {
        return this.g + "(" + this.f + ")";
    }
}
