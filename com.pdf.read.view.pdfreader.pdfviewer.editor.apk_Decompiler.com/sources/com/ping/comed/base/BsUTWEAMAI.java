package com.ping.comed.base;

import java.util.Collection;
import oOOO0O0O.oO00OOO.C7290OooO0oO;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooOO0O;

public abstract class BsUTWEAMAI {
    /* access modifiers changed from: private */
    public static final C7290OooO0oO COMMA_JOINER = new C7290OooO0oO(String.valueOf(','));

    public static OooOO0O BsUTWEAMAI(Collection collection) {
        return new Predicates$InPredicate(collection);
    }

    public static OooOO0O DxDJysLV5r(Object obj) {
        return obj == null ? Predicates$ObjectPredicate.IS_NULL.withNarrowedType() : new Predicates$IsEqualToPredicate(obj);
    }

    public static OooOO0O R7N8DF4OVS(OooOO0O oooOO0O) {
        return new Predicates$NotPredicate(oooOO0O);
    }

    public static OooOO0O Wja3o2vx62() {
        return Predicates$ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static OooOO0O eyd3OXAZgV(OooOO0O oooOO0O, OooO0OO oooO0OO) {
        return new Predicates$CompositionPredicate(oooOO0O, oooO0OO);
    }
}
