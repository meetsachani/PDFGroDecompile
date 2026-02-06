package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.oO00OOO.OooO0OO;

final class ByFunctionOrdering<F, T> extends C7003OooooO0 implements Serializable {
    private static final long serialVersionUID = 0;
    final OooO0OO function;
    final C7003OooooO0 ordering;

    public ByFunctionOrdering(OooO0OO oooO0OO, C7003OooooO0 oooooO0) {
        oooO0OO.getClass();
        this.function = oooO0OO;
        oooooO0.getClass();
        this.ordering = oooooO0;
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
