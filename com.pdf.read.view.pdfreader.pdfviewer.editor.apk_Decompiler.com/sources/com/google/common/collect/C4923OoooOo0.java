package com.google.common.collect;

import java.util.AbstractList;
import java.util.ListIterator;
import oOOO0O0O.o0Ooo.o0O0ooO;

/* renamed from: com.google.common.collect.OoooOo0  reason: case insensitive filesystem */
public final class C4923OoooOo0 extends o0O0ooO {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ AbstractList o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4923OoooOo0(AbstractList abstractList, ListIterator listIterator, int i) {
        super(listIterator, 0);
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
