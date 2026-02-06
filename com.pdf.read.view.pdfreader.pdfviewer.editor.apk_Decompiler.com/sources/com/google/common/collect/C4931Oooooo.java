package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import oOOO0O0O.o0Ooo.C5230o0000OOo;
import oOOO0O0O.o0Ooo.o0000OO;
import oOOO0O0O.o0Ooo.o0000OOO;

/* renamed from: com.google.common.collect.Oooooo  reason: case insensitive filesystem */
public final class C4931Oooooo implements C4928OooooO0 {
    private static final C4931Oooooo INSTANCE = new Object();

    public static C4931Oooooo cWbN6pumKk() {
        return INSTANCE;
    }

    public final o0000OO BsUTWEAMAI(MapMakerInternalMap.Segment segment, Object obj, int i, o0000OO o0000oo) {
        MapMakerInternalMap.StrongKeyStrongValueSegment strongKeyStrongValueSegment = (MapMakerInternalMap.StrongKeyStrongValueSegment) segment;
        C5230o0000OOo o0000ooo = (C5230o0000OOo) o0000oo;
        return o0000ooo == null ? new C5230o0000OOo(obj, i) : new o0000OOO(obj, i, o0000ooo);
    }

    public final MapMakerInternalMap.Strength DxDJysLV5r() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final MapMakerInternalMap.Segment HISPj7KHQ7(MapMakerInternalMap mapMakerInternalMap, int i) {
        return new MapMakerInternalMap.StrongKeyStrongValueSegment(mapMakerInternalMap, i);
    }

    public final o0000OO R7N8DF4OVS(MapMakerInternalMap.Segment segment, o0000OO o0000oo, o0000OO o0000oo2) {
        MapMakerInternalMap.StrongKeyStrongValueSegment strongKeyStrongValueSegment = (MapMakerInternalMap.StrongKeyStrongValueSegment) segment;
        C5230o0000OOo o0000ooo = (C5230o0000OOo) o0000oo;
        C5230o0000OOo o0000ooo2 = (C5230o0000OOo) o0000oo2;
        Object obj = o0000ooo.o0000OO0;
        int i = o0000ooo.o0000OO;
        C5230o0000OOo o0000ooo3 = o0000ooo2 == null ? new C5230o0000OOo(obj, i) : new o0000OOO(obj, i, o0000ooo2);
        o0000ooo3.value = o0000ooo.value;
        return o0000ooo3;
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final void eyd3OXAZgV(MapMakerInternalMap.Segment segment, o0000OO o0000oo, Object obj) {
        MapMakerInternalMap.StrongKeyStrongValueSegment strongKeyStrongValueSegment = (MapMakerInternalMap.StrongKeyStrongValueSegment) segment;
        ((C5230o0000OOo) o0000oo).value = obj;
    }
}
