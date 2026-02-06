package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

final class ByFunctionOrdering<F, T> extends o0Oo0oo implements Serializable {
    private static final long serialVersionUID = 0;
    final C5368OooO0o function;
    final o0Oo0oo ordering;

    public ByFunctionOrdering(C5368OooO0o oooO0o, o0Oo0oo o0oo0oo) {
        oooO0o.getClass();
        this.function = oooO0o;
        o0oo0oo.getClass();
        this.ordering = o0oo0oo;
    }

    public int compare(F f, F f2) {
        return this.ordering.compare(this.function.apply(f), this.function.apply(f2));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByFunctionOrdering)) {
            return false;
        }
        ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
        return this.function.equals(byFunctionOrdering.function) && this.ordering.equals(byFunctionOrdering.ordering);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.function, this.ordering});
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
