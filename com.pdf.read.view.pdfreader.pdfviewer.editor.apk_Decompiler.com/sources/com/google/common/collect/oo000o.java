package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.o00O0000;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

public final class oo000o extends o00O0000 {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oo000o(Synchronized$SynchronizedCollection synchronized$SynchronizedCollection, Iterator it2, int i) {
        super(it2, 0);
        this.o0000OOO = i;
        this.o0000OOo = synchronized$SynchronizedCollection;
    }

    public final Object HISPj7KHQ7(Object obj) {
        switch (this.o0000OOO) {
            case 0:
                return new ImmutableEntry(obj, ((C5368OooO0o) this.o0000OOo).apply(obj));
            case 1:
                return new C4939o00000oo(this, (Map.Entry) obj);
            default:
                return C4924OoooOoO.Wja3o2vx62(((Synchronized$SynchronizedAsMapValues) this.o0000OOo).mutex, (Collection) obj);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public oo000o(Iterator it2, C5368OooO0o oooO0o) {
        super(it2, 0);
        this.o0000OOO = 0;
        this.o0000OOo = oooO0o;
    }
}
