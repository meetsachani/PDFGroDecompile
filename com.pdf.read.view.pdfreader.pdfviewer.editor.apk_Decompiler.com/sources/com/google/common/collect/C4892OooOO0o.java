package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* renamed from: com.google.common.collect.OooOO0o  reason: case insensitive filesystem */
public final class C4892OooOO0o extends C4891OooO0oo implements Set {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4892OooOO0o(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Set set) {
        super(abstractMapBasedMultimap, obj, set, (C4891OooO0oo) null);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean OooOOOO = C4924OoooOoO.OooOOOO((Set) this.o0000OO, collection);
        if (OooOOOO) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo, this.o0000OO.size() - size);
            DxDJysLV5r();
        }
        return OooOOOO;
    }
}
