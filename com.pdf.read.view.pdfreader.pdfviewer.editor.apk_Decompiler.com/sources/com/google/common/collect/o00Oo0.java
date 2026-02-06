package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import oOOO0O0O.o0Ooo.C5231o0000Oo;
import oOOO0O0O.o0Ooo.C5233o0000OoO;
import oOOO0O0O.o0Ooo.o0000OO;

public final class o00Oo0 implements C4928OooooO0 {
    private static final o00Oo0 INSTANCE = new Object();

    public static o00Oo0 cWbN6pumKk() {
        return INSTANCE;
    }

    public final o0000OO BsUTWEAMAI(MapMakerInternalMap.Segment segment, Object obj, int i, o0000OO o0000oo) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        C5233o0000OoO o0000ooo = (C5233o0000OoO) o0000oo;
        return o0000ooo == null ? new C5233o0000OoO(weakKeyStrongValueSegment.queueForKeys, obj, i) : new C5231o0000Oo(weakKeyStrongValueSegment.queueForKeys, obj, i, o0000ooo);
    }

    public final MapMakerInternalMap.Strength DxDJysLV5r() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    public final MapMakerInternalMap.Segment HISPj7KHQ7(MapMakerInternalMap mapMakerInternalMap, int i) {
        return new MapMakerInternalMap.WeakKeyStrongValueSegment(mapMakerInternalMap, i);
    }

    public final o0000OO R7N8DF4OVS(MapMakerInternalMap.Segment segment, o0000OO o0000oo, o0000OO o0000oo2) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        C5233o0000OoO o0000ooo = (C5233o0000OoO) o0000oo;
        C5233o0000OoO o0000ooo2 = (C5233o0000OoO) o0000oo2;
        Object obj = o0000ooo.get();
        if (obj == null) {
            return null;
        }
        int i = o0000ooo.o0000OO0;
        C5231o0000Oo o0000ooo3 = o0000ooo2 == null ? new C5233o0000OoO(weakKeyStrongValueSegment.queueForKeys, obj, i) : new C5231o0000Oo(weakKeyStrongValueSegment.queueForKeys, obj, i, o0000ooo2);
        o0000ooo3.value = o0000ooo.value;
        return o0000ooo3;
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final void eyd3OXAZgV(MapMakerInternalMap.Segment segment, o0000OO o0000oo, Object obj) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        ((C5233o0000OoO) o0000oo).value = obj;
    }
}
