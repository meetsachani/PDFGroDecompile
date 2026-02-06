package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0Ooo0oO.C5388OooOoO0;

public abstract class R7N8DF4OVS {
    public static C5380OooOOo0 BsUTWEAMAI(Object obj) {
        return obj == null ? Predicates$ObjectPredicate.IS_NULL.withNarrowedType() : new Predicates$IsEqualToPredicate(obj).withNarrowedType();
    }

    public static C5380OooOOo0 DxDJysLV5r(C5380OooOOo0 oooOOo0, C5368OooO0o oooO0o) {
        return new Predicates$CompositionPredicate(oooOOo0, oooO0o);
    }

    public static String HISPj7KHQ7(Iterable iterable, String str) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object next : iterable) {
            if (!z) {
                sb.append(',');
            }
            sb.append(next);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    public static C5382OooOo OyIbF7L6XB(Object obj) {
        return new Suppliers$SupplierOfInstance(obj);
    }

    public static C5380OooOOo0 R7N8DF4OVS(Collection collection) {
        return new Predicates$InPredicate(collection);
    }

    public static C5380OooOOo0 SJowARcXwM(C5380OooOOo0 oooOOo0) {
        return new Predicates$NotPredicate(oooOOo0);
    }

    public static C5380OooOOo0 Wja3o2vx62() {
        return Predicates$ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static C5382OooOo cWbN6pumKk(C5382OooOo oooOo) {
        return ((oooOo instanceof C5388OooOoO0) || (oooOo instanceof Suppliers$MemoizingSupplier)) ? oooOo : oooOo instanceof Serializable ? new Suppliers$MemoizingSupplier(oooOo) : new C5388OooOoO0(oooOo);
    }

    public static C5380OooOOo0 eyd3OXAZgV(C5380OooOOo0 oooOOo0, C5380OooOOo0 oooOOo02) {
        oooOOo0.getClass();
        return new Predicates$AndPredicate(Arrays.asList(new C5380OooOOo0[]{oooOOo0, oooOOo02}));
    }
}
