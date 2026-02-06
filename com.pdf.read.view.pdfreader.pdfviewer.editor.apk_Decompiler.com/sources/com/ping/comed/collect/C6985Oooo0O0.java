package com.ping.comed.collect;

import java.util.AbstractList;
import java.util.ListIterator;
import oOOO0O0O.oOo00Oo0.C9846o000Oo0o;

/* renamed from: com.ping.comed.collect.Oooo0O0  reason: case insensitive filesystem */
public final class C6985Oooo0O0 extends C9846o000Oo0o {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ AbstractList o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6985Oooo0O0(AbstractList abstractList, ListIterator listIterator, int i) {
        super(listIterator, 1);
        this.o0000OOO = i;
        this.o0000OOo = abstractList;
    }

    public final Object HISPj7KHQ7(Object obj) {
        switch (this.o0000OOO) {
            case 0:
                return ((Lists$TransformingRandomAccessList) this.o0000OOo).function.apply(obj);
            default:
                return ((Lists$TransformingSequentialList) this.o0000OOo).function.apply(obj);
        }
    }
}
