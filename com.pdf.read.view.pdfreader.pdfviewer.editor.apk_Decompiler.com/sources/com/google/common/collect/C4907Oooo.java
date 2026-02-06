package com.google.common.collect;

import com.google.common.collect.ImmutableRangeSet;
import oOOO0O0O.o0Ooo.C5225o000000o;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: com.google.common.collect.Oooo  reason: case insensitive filesystem */
public final class C4907Oooo extends R7N8DF4OVS {
    public oOO00O o0000OO = C5225o000000o.o0000OO0;
    public final oOO00O o0000OO0;
    public final /* synthetic */ ImmutableRangeSet.AsSet o0000OOO;

    public C4907Oooo(ImmutableRangeSet.AsSet asSet) {
        this.o0000OOO = asSet;
        this.o0000OO0 = ImmutableRangeSet.this.ranges.reverse().iterator();
    }

    public final Object HISPj7KHQ7() {
        while (!this.o0000OO.hasNext()) {
            oOO00O ooo00o = this.o0000OO0;
            if (ooo00o.hasNext()) {
                this.o0000OO = ContiguousSet.create((Range) ooo00o.next(), this.o0000OOO.domain).descendingIterator();
            } else {
                Wja3o2vx62();
                return null;
            }
        }
        return (Comparable) this.o0000OO.next();
    }
}
