package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.eyd3OXAZgV;
import java.io.Serializable;
import oOOO0O0O.oOo00Oo0.OooOOO;

final class Maps$BiMapConverter<A, B> extends eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    private final OooOOO bimap;

    public Maps$BiMapConverter(OooOOO oooOOO) {
        oooOOO.getClass();
        this.bimap = oooOOO;
    }

    private static <X, Y> Y convert(OooOOO oooOOO, X x) {
        Y y = oooOOO.get(x);
        C6887OooO0oo.OooOO0O(y != null, "No non-null mapping present for input: %s", x);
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
