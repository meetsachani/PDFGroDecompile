package com.google.common.collect;

import com.google.common.base.eyd3OXAZgV;
import java.io.Serializable;
import oOOO0O0O.o0Ooo.C5178OooOOo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class Maps$BiMapConverter<A, B> extends eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    private final C5178OooOOo bimap;

    public Maps$BiMapConverter(C5178OooOOo oooOOo) {
        oooOOo.getClass();
        this.bimap = oooOOo;
    }

    private static <X, Y> Y convert(C5178OooOOo oooOOo, X x) {
        Y y = oooOOo.get(x);
        C5505OooOOO0.Oooo0o0(x, "No non-null mapping present for input: %s", y != null);
        return y;
    }

    public A doBackward(B b2) {
        return convert(this.bimap.inverse(), b2);
    }

    public B doForward(A a) {
        return convert(this.bimap, a);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Maps$BiMapConverter) {
            return this.bimap.equals(((Maps$BiMapConverter) obj).bimap);
        }
        return false;
    }

    public int hashCode() {
        return this.bimap.hashCode();
    }

    public String toString() {
        return "Maps.asConverter(" + this.bimap + ")";
    }
}
