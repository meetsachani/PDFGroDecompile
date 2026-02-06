package com.ping.comed.collect;

import oOOO0O0O.oO00OOO.OooO0OO;

/* renamed from: com.ping.comed.collect.OooooOO  reason: case insensitive filesystem */
public final class C7004OooooOO implements OooO0OO {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7004OooooOO(int i) {
        this.o0000OO0 = i;
    }

    public final Object apply(Object obj) {
        Range range = (Range) obj;
        switch (this.o0000OO0) {
            case 0:
                return range.lowerBound;
            default:
                return range.upperBound;
        }
    }
}
