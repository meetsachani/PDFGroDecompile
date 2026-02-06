package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.OooO0O0;

/* renamed from: com.ping.comed.collect.Oooooo0  reason: case insensitive filesystem */
public final class C7007Oooooo0 extends OooO0O0 {
    public final /* synthetic */ RegularContiguousSet o0000OO;
    public final Comparable o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7007Oooooo0(RegularContiguousSet regularContiguousSet, Comparable comparable) {
        super(comparable);
        this.o0000OO = regularContiguousSet;
        this.o0000OO0 = regularContiguousSet.last();
    }

    public final Object HISPj7KHQ7(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (RegularContiguousSet.equalsOrThrow(comparable, this.o0000OO0)) {
            return null;
        }
        return this.o0000OO.domain.next(comparable);
    }
}
