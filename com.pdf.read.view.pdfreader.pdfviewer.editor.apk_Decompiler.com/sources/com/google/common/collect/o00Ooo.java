package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import oOOO0O0O.o0Ooo.C5235o0000o;
import oOOO0O0O.o0Ooo.C5236o0000o0;
import oOOO0O0O.o0Ooo.C5238o0000o0o;
import oOOO0O0O.o0Ooo.o0000OO;

public final class o00Ooo implements C4928OooooO0 {
    private static final o00Ooo INSTANCE = new Object();

    public static o00Ooo cWbN6pumKk() {
        return INSTANCE;
    }

    public final o0000OO BsUTWEAMAI(MapMakerInternalMap.Segment segment, Object obj, int i, o0000OO o0000oo) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        C4941o00o0O o00o0o = (C4941o00o0O) o0000oo;
        return o00o0o == null ? new C4941o00o0O(weakKeyWeakValueSegment.queueForKeys, obj, i) : new C5236o0000o0(weakKeyWeakValueSegment.queueForKeys, obj, i, o00o0o);
    }

    public final MapMakerInternalMap.Strength DxDJysLV5r() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    public final MapMakerInternalMap.Segment HISPj7KHQ7(MapMakerInternalMap mapMakerInternalMap, int i) {
        return new MapMakerInternalMap.WeakKeyWeakValueSegment(mapMakerInternalMap, i);
    }

    public final o0000OO R7N8DF4OVS(MapMakerInternalMap.Segment segment, o0000OO o0000oo, o0000OO o0000oo2) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        C4941o00o0O o00o0o = (C4941o00o0O) o0000oo;
        C4941o00o0O o00o0o2 = (C4941o00o0O) o0000oo2;
        Object obj = o00o0o.get();
        C5236o0000o0 o0000o0 = null;
        if (obj != null && !MapMakerInternalMap.Segment.isCollected(o00o0o)) {
            int i = o00o0o.o0000OO0;
            o0000o0 = o00o0o2 == null ? new C4941o00o0O(weakKeyWeakValueSegment.queueForKeys, obj, i) : new C5236o0000o0(weakKeyWeakValueSegment.queueForKeys, obj, i, o00o0o2);
            o0000o0.valueReference = o00o0o.valueReference.Wja3o2vx62(weakKeyWeakValueSegment.queueForValues, o0000o0);
        }
        return o0000o0;
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    public final void eyd3OXAZgV(MapMakerInternalMap.Segment segment, o0000OO o0000oo, Object obj) {
        C4941o00o0O o00o0o = (C4941o00o0O) o0000oo;
        C5238o0000o0o HISPj7KHQ7 = o00o0o.valueReference;
        o00o0o.valueReference = new C5235o0000o(((MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues, obj, o00o0o);
        HISPj7KHQ7.clear();
    }
}
