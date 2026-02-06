package com.ping.comed.collect;

import java.util.Iterator;
import oOOO0O0O.o0Ooo.C5270o000o0Oo;

/* renamed from: com.ping.comed.collect.OoooOoo  reason: case insensitive filesystem */
public final class C7000OoooOoo extends C5270o000o0Oo {
    public final /* synthetic */ Multimaps$MapMultimap o0000OO;
    public final /* synthetic */ Object o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7000OoooOoo(Multimaps$MapMultimap multimaps$MapMultimap, Object obj) {
        super(2);
        this.o0000OO = multimaps$MapMultimap;
        this.o0000OOO = obj;
    }

    public final Iterator iterator() {
        return new C6999OoooOoO(this);
    }

    public final int size() {
        return this.o0000OO.map.containsKey(this.o0000OOO) ? 1 : 0;
    }
}
