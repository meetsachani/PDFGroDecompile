package com.google.common.collect;

import oOOO0O0O.o0Ooo.C5173OooO0o0;

public final class o0O0O00 extends C5173OooO0o0 {
    public final /* synthetic */ RegularContiguousSet o0000OO;
    public final Comparable o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0O0O00(RegularContiguousSet regularContiguousSet, Comparable comparable) {
        super(comparable);
        this.o0000OO = regularContiguousSet;
        this.o0000OO0 = regularContiguousSet.first();
    }

    public final Object HISPj7KHQ7(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (RegularContiguousSet.equalsOrThrow(comparable, this.o0000OO0)) {
            return null;
        }
        return this.o0000OO.domain.previous(comparable);
    }
}
