package com.google.common.base;

import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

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

    public final C5380OooOOo0 equivalentTo(Object obj) {
        return new Equivalence$EquivalentToPredicate(this, obj);
    }

    public final int hash(Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> DxDJysLV5r onResultOf(C5368OooO0o oooO0o) {
        return new FunctionalEquivalence(oooO0o, this);
    }

    public final <S> DxDJysLV5r pairwise() {
        return new PairwiseEquivalence(this);
    }

    public final <S> Equivalence$Wrapper<S> wrap(S s) {
        return new Equivalence$Wrapper<>(this, s);
    }
}
