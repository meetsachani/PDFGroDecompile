package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import oOOO0O0O.o0Ooo.o0000O;
import oOOO0O0O.o0Ooo.o0000OO;

public final class o0OoOo0 implements C4928OooooO0 {
    private static final o0OoOo0 INSTANCE = new Object();

    public static o0OoOo0 cWbN6pumKk() {
        return INSTANCE;
    }

    public final o0000OO BsUTWEAMAI(MapMakerInternalMap.Segment segment, Object obj, int i, o0000OO o0000oo) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        o00O0O o00o0o = (o00O0O) o0000oo;
        return o00o0o == null ? new o0000O(weakKeyDummyValueSegment.queueForKeys, obj, i) : new C4946ooOO(weakKeyDummyValueSegment.queueForKeys, obj, i, o00o0o);
    }

    public final MapMakerInternalMap.Strength DxDJysLV5r() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    public final MapMakerInternalMap.Segment HISPj7KHQ7(MapMakerInternalMap mapMakerInternalMap, int i) {
        return new MapMakerInternalMap.WeakKeyDummyValueSegment(mapMakerInternalMap, i);
    }

    public final o0000OO R7N8DF4OVS(MapMakerInternalMap.Segment segment, o0000OO o0000oo, o0000OO o0000oo2) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        o00O0O o00o0o = (o00O0O) o0000oo;
        o00O0O o00o0o2 = (o00O0O) o0000oo2;
        Object obj = o00o0o.get();
        if (obj == null) {
            return null;
        }
        int i = o00o0o.o0000OO0;
        return o00o0o2 == null ? new o0000O(weakKeyDummyValueSegment.queueForKeys, obj, i) : new C4946ooOO(weakKeyDummyValueSegment.queueForKeys, obj, i, o00o0o2);
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final /* bridge */ /* synthetic */ void eyd3OXAZgV(MapMakerInternalMap.Segment segment, o0000OO o0000oo, Object obj) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        o00O0O o00o0o = (o00O0O) o0000oo;
        MapMaker$Dummy mapMaker$Dummy = (MapMaker$Dummy) obj;
    }
}
