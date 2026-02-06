package com.google.common.base;

import java.io.Serializable;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

class Functions$FunctionComposition<A, B, C> implements C5368OooO0o, Serializable {
    private static final long serialVersionUID = 0;
    private final C5368OooO0o f;
    private final C5368OooO0o g;

    public Functions$FunctionComposition(C5368OooO0o oooO0o, C5368OooO0o oooO0o2) {
        oooO0o.getClass();
        this.g = oooO0o;
        oooO0o2.getClass();
        this.f = oooO0o2;
    }

    public C apply(A a) {
        return this.g.apply(this.f.apply(a));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Functions$FunctionComposition)) {
            return false;
        }
        Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
        return this.f.equals(functions$FunctionComposition.f) && this.g.equals(functions$FunctionComposition.g);
    }

    public int hashCode() {
        return this.f.hashCode() ^ this.g.hashCode();
    }

    public String toString() {
        return this.g + "(" + this.f + ")";
    }
}
