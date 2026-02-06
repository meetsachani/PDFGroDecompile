package com.ping.comed.collect;

import java.util.Collection;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9837o000O0o;
import oOOO0O0O.oOo00Oo0.o000;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

/* renamed from: com.ping.comed.collect.Ooooo00  reason: case insensitive filesystem */
public abstract class C7001Ooooo00 {
    private static final C7003OooooO0 DECREASING_COUNT_ORDERING = new C7003OooooO0();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    public static int BsUTWEAMAI(o000 o000) {
        long j = 0;
        for (C9836o0000ooO count : o000.entrySet()) {
            j += (long) count.getCount();
        }
        return C7318Wja3o2vx62.HISPj7KHQ7(j);
    }

    public static C9837o000O0o DxDJysLV5r(o000 o000) {
        return new C9837o000O0o(o000, o000.entrySet().iterator());
    }

    public static boolean HISPj7KHQ7(o000 o000, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        if (collection instanceof o000) {
            for (C9836o0000ooO o0000ooo : ((o000) collection).entrySet()) {
                o000.add(o0000ooo.getElement(), o0000ooo.getCount());
            }
            return true;
        }
        o0OOO0o.HISPj7KHQ7(o000, collection.iterator());
        return true;
    }

    public static boolean Wja3o2vx62(o000 o000, Object obj) {
        if (obj == o000) {
            return true;
        }
        if (obj instanceof o000) {
            o000 o0002 = (o000) obj;
            if (o000.size() == o0002.size() && o000.entrySet().size() == o0002.entrySet().size()) {
                for (C9836o0000ooO o0000ooo : o0002.entrySet()) {
                    if (o000.count(o0000ooo.getElement()) != o0000ooo.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static C9836o0000ooO eyd3OXAZgV(int i, Object obj) {
        return new Multisets$ImmutableEntry(obj, i);
    }
}
