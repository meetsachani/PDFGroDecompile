package com.ping.comed.base;

import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOO0O;

public abstract class DxDJysLV5r {
    public static DxDJysLV5r equals() {
        return Equivalence$Equals.INSTANCE;
    }

    public static DxDJysLV5r identity() {
        return Equivalence$Identity.INSTANCE;
    }

    public abstract boolean doEquivalent(Object obj, Object obj2);

    public abstract int doHash(Object obj);

    public final boolean equivalent(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return doEquivalent(obj, obj2);
    }

    public final OooOO0O equivalentTo(Object obj) {
        return new Equivalence$EquivalentToPredicate(this, obj);
    }

    public final int hash(Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> DxDJysLV5r onResultOf(OooO0OO oooO0OO) {
        return new FunctionalEquivalence(oooO0OO, this);
    }

    public final <S> DxDJysLV5r pairwise() {
        return new PairwiseEquivalence(this);
    }

    public final <S> Equivalence$Wrapper<S> wrap(S s) {
        return new Equivalence$Wrapper<>(this, s);
    }
}
