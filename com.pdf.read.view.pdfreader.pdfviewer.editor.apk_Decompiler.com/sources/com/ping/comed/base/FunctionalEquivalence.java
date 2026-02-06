package com.ping.comed.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.oO00OOO.OooO0OO;

final class FunctionalEquivalence<F, T> extends DxDJysLV5r implements Serializable {
    private static final long serialVersionUID = 0;
    private final OooO0OO function;
    private final DxDJysLV5r resultEquivalence;

    public FunctionalEquivalence(OooO0OO oooO0OO, DxDJysLV5r dxDJysLV5r) {
        oooO0OO.getClass();
        this.function = oooO0OO;
        dxDJysLV5r.getClass();
        this.resultEquivalence = dxDJysLV5r;
    }

    public boolean doEquivalent(F f, F f2) {
        return this.resultEquivalence.equivalent(this.function.apply(f), this.function.apply(f2));
    }

    public int doHash(F f) {
        return this.resultEquivalence.hash(this.function.apply(f));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FunctionalEquivalence)) {
            return false;
        }
        FunctionalEquivalence functionalEquivalence = (FunctionalEquivalence) obj;
        return this.function.equals(functionalEquivalence.function) && this.resultEquivalence.equals(functionalEquivalence.resultEquivalence);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.function, this.resultEquivalence});
    }

    public String toString() {
        return this.resultEquivalence + ".onResultOf(" + this.function + ")";
    }
}
