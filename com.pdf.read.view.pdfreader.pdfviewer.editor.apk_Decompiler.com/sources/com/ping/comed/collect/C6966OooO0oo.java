package com.ping.comed.collect;

import java.util.Collection;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.OooO0oo  reason: case insensitive filesystem */
public final class C6966OooO0oo extends C6964OooO0o0 implements Set {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6966OooO0oo(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Set set) {
        super(abstractMapBasedMultimap, obj, set, (C6964OooO0o0) null);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean OooOOO = C9850o000Ooo.OooOOO((Set) this.o0000OOO, collection);
        if (OooOOO) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo, this.o0000OOO.size() - size);
            DxDJysLV5r();
        }
        return OooOOO;
    }
}
