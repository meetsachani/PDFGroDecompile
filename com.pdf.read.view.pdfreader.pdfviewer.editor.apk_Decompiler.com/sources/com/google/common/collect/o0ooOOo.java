package com.google.common.collect;

import java.util.Iterator;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;

public final class o0ooOOo extends C5270o000o0Oo {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ Multimaps$MapMultimap o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0ooOOo(Multimaps$MapMultimap multimaps$MapMultimap, Object obj) {
        super(0);
        this.o0000OOO = multimaps$MapMultimap;
        this.o0000OO = obj;
    }

    public final Iterator iterator() {
        return new C4944o0ooOO0(this);
    }

    public final int size() {
        return this.o0000OOO.map.containsKey(this.o0000OO) ? 1 : 0;
    }
}
