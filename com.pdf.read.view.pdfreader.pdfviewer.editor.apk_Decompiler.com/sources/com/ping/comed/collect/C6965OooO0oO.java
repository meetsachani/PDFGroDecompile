package com.ping.comed.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.ping.comed.collect.OooO0oO  reason: case insensitive filesystem */
public class C6965OooO0oO extends C6964OooO0o0 implements List {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6965OooO0oO(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, C6964OooO0o0 oooO0o0) {
        super(abstractMapBasedMultimap, obj, list, oooO0o0);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public final void add(int i, Object obj) {
        Wja3o2vx62();
        boolean isEmpty = this.o0000OOO.isEmpty();
        ((List) this.o0000OOO).add(i, obj);
        AbstractMapBasedMultimap.access$208(this.o0000Oo);
        if (isEmpty) {
            HISPj7KHQ7();
        }
    }

    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.o0000OOO).addAll(i, collection);
        if (addAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo, this.o0000OOO.size() - size);
            if (size == 0) {
                HISPj7KHQ7();
            }
        }
        return addAll;
    }

    public final Object get(int i) {
        Wja3o2vx62();
        return ((List) this.o0000OOO).get(i);
    }

    public final int indexOf(Object obj) {
        Wja3o2vx62();
        return ((List) this.o0000OOO).indexOf(obj);
    }

    public final int lastIndexOf(Object obj) {
        Wja3o2vx62();
        return ((List) this.o0000OOO).lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        Wja3o2vx62();
        return new OooO0o(this);
    }

    public final Object remove(int i) {
        Wja3o2vx62();
        Object remove = ((List) this.o0000OOO).remove(i);
        AbstractMapBasedMultimap.access$210(this.o0000Oo);
        DxDJysLV5r();
        return remove;
    }

    public final Object set(int i, Object obj) {
        Wja3o2vx62();
        return ((List) this.o0000OOO).set(i, obj);
    }

    public final List subList(int i, int i2) {
        Wja3o2vx62();
        List subList = ((List) this.o0000OOO).subList(i, i2);
        C6964OooO0o0 oooO0o0 = this.o0000OO0;
        if (oooO0o0 == null) {
            oooO0o0 = this;
        }
        return this.o0000Oo.wrapList(this.o0000OOo, subList, oooO0o0);
    }

    public final ListIterator listIterator(int i) {
        Wja3o2vx62();
        return new OooO0o(this, i);
    }
}
