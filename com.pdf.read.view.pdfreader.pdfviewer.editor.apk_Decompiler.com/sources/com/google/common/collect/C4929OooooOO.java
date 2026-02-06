package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap;
import oOOO0O0O.o0Ooo.o0000OO;
import oOOO0O0O.o0Ooo.o000OO;

/* renamed from: com.google.common.collect.OooooOO  reason: case insensitive filesystem */
public final class C4929OooooOO implements C4928OooooO0 {
    private static final C4929OooooOO INSTANCE = new Object();

    public static C4929OooooOO cWbN6pumKk() {
        return INSTANCE;
    }

    public final o0000OO BsUTWEAMAI(MapMakerInternalMap.Segment segment, Object obj, int i, o0000OO o0000oo) {
        MapMakerInternalMap.StrongKeyDummyValueSegment strongKeyDummyValueSegment = (MapMakerInternalMap.StrongKeyDummyValueSegment) segment;
        C4932Oooooo0 oooooo0 = (C4932Oooooo0) o0000oo;
        return oooooo0 == null ? new o000OO(obj, i) : new C4930OooooOo(obj, i, oooooo0);
    }

    public final MapMakerInternalMap.Strength DxDJysLV5r() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final MapMakerInternalMap.Segment HISPj7KHQ7(MapMakerInternalMap mapMakerInternalMap, int i) {
        return new MapMakerInternalMap.StrongKeyDummyValueSegment(mapMakerInternalMap, i);
    }

    public final o0000OO R7N8DF4OVS(MapMakerInternalMap.Segment segment, o0000OO o0000oo, o0000OO o0000oo2) {
        MapMakerInternalMap.StrongKeyDummyValueSegment strongKeyDummyValueSegment = (MapMakerInternalMap.StrongKeyDummyValueSegment) segment;
        C4932Oooooo0 oooooo0 = (C4932Oooooo0) o0000oo;
        C4932Oooooo0 oooooo02 = (C4932Oooooo0) o0000oo2;
        Object obj = oooooo0.o0000OO0;
        int i = oooooo0.o0000OO;
        return oooooo02 == null ? new o000OO(obj, i) : new C4930OooooOo(obj, i, oooooo02);
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    public final /* bridge */ /* synthetic */ void eyd3OXAZgV(MapMakerInternalMap.Segment segment, o0000OO o0000oo, Object obj) {
        MapMakerInternalMap.StrongKeyDummyValueSegment strongKeyDummyValueSegment = (MapMakerInternalMap.StrongKeyDummyValueSegment) segment;
        C4932Oooooo0 oooooo0 = (C4932Oooooo0) o0000oo;
        MapMaker$Dummy mapMaker$Dummy = (MapMaker$Dummy) obj;
    }
}
