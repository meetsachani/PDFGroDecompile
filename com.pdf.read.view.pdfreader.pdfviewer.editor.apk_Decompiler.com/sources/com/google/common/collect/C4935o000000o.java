package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5240o0000oO0;
import oOOO0O0O.o0Ooo.OooO0OO;
import oOOO0O0O.o0Ooo.o00000O0;

/* renamed from: com.google.common.collect.o000000o  reason: case insensitive filesystem */
public final class C4935o000000o extends R7N8DF4OVS {
    public final Iterator o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AbstractMap o0000OOO;

    public /* synthetic */ C4935o000000o(OooO0OO oooO0OO, Iterator it2, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooO0OO;
        this.o0000OO = it2;
    }

    public final Object HISPj7KHQ7() {
        Map.Entry entry;
        switch (this.o0000OO0) {
            case 0:
                break;
            case 1:
                Iterator it2 = this.o0000OO;
                if (!it2.hasNext()) {
                    Wja3o2vx62();
                    return null;
                }
                Range range = (Range) it2.next();
                if (!((o000OO) this.o0000OOO).upperBoundWindow.upperBound.isLessThan(range.upperBound)) {
                    return new ImmutableEntry(range.upperBound, range);
                }
                Wja3o2vx62();
                return null;
            case 2:
                o00000O0 o00000o0 = (o00000O0) this.o0000OO;
                if (!o00000o0.hasNext()) {
                    Wja3o2vx62();
                    return null;
                }
                Range range2 = (Range) o00000o0.next();
                if (((o000OO) this.o0000OOO).upperBoundWindow.lowerBound.isLessThan(range2.upperBound)) {
                    return new ImmutableEntry(range2.upperBound, range2);
                }
                Wja3o2vx62();
                return null;
            default:
                Iterator it3 = this.o0000OO;
                if (!it3.hasNext()) {
                    Wja3o2vx62();
                    return null;
                }
                Range range3 = (Range) it3.next();
                o0000O o0000o = (o0000O) this.o0000OOO;
                if (o0000o.restriction.lowerBound.compareTo(range3.upperBound) >= 0) {
                    Wja3o2vx62();
                    return null;
                }
                Range intersection = range3.intersection(o0000o.restriction);
                if (o0000o.lowerBoundWindow.contains(intersection.lowerBound)) {
                    return new ImmutableEntry(intersection.lowerBound, intersection);
                }
                Wja3o2vx62();
                return null;
        }
        do {
            Iterator it4 = this.o0000OO;
            if (it4.hasNext()) {
                entry = (Map.Entry) it4.next();
            } else {
                Wja3o2vx62();
                return null;
            }
        } while (!((Map) entry.getValue()).containsKey(((o00000O0) this.o0000OOO).o0000OO0));
        return new C5240o0000oO0(this, entry);
    }

    public C4935o000000o(o00000O0 o00000o0) {
        this.o0000OO0 = 0;
        this.o0000OOO = o00000o0;
        this.o0000OO = o00000o0.o0000OO.backingMap.entrySet().iterator();
    }
}
