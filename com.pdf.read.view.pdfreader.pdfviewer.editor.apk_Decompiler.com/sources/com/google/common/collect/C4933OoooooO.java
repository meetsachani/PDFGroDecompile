package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import oOOO0O0O.o0Ooo.C5232o0000Oo0;
import oOOO0O0O.o0Ooo.C5235o0000o;
import oOOO0O0O.o0Ooo.C5238o0000o0o;
import oOOO0O0O.o0Ooo.o0000OO;

/* renamed from: com.google.common.collect.OoooooO  reason: case insensitive filesystem */
public final class C4933OoooooO implements C4928OooooO0 {
    private static final C4933OoooooO INSTANCE = new Object();

    public static C4933OoooooO cWbN6pumKk() {
        return INSTANCE;
    }

    public final o0000OO BsUTWEAMAI(MapMakerInternalMap.Segment segment, Object obj, int i, o0000OO o0000oo) {
        MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
        C4934Ooooooo ooooooo = (C4934Ooooooo) o0000oo;
        return ooooooo == null ? new C4934Ooooooo(obj, i) : new C5232o0000Oo0(obj, i, ooooooo);
    }

    public final MapMakerInternalMap.Strength DxDJysLV5r() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final MapMakerInternalMap.Segment HISPj7KHQ7(MapMakerInternalMap mapMakerInternalMap, int i) {
        return new MapMakerInternalMap.StrongKeyWeakValueSegment(mapMakerInternalMap, i);
    }

    public final o0000OO R7N8DF4OVS(MapMakerInternalMap.Segment segment, o0000OO o0000oo, o0000OO o0000oo2) {
        MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
        C4934Ooooooo ooooooo = (C4934Ooooooo) o0000oo;
        C4934Ooooooo ooooooo2 = (C4934Ooooooo) o0000oo2;
        if (MapMakerInternalMap.Segment.isCollected(ooooooo)) {
            return null;
        }
        Object obj = ooooooo.o0000OO0;
        int i = ooooooo.o0000OO;
        C4934Ooooooo ooooooo3 = ooooooo2 == null ? new C4934Ooooooo(obj, i) : new C5232o0000Oo0(obj, i, ooooooo2);
        ooooooo3.valueReference = ooooooo.valueReference.Wja3o2vx62(strongKeyWeakValueSegment.queueForValues, ooooooo3);
        return ooooooo3;
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    public final void eyd3OXAZgV(MapMakerInternalMap.Segment segment, o0000OO o0000oo, Object obj) {
        C4934Ooooooo ooooooo = (C4934Ooooooo) o0000oo;
        C5238o0000o0o HISPj7KHQ7 = ooooooo.valueReference;
        ooooooo.valueReference = new C5235o0000o(((MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues, obj, ooooooo);
        HISPj7KHQ7.clear();
    }
}
