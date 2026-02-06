package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

public class OooOO0 extends C4891OooO0oo implements List {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, C4891OooO0oo oooO0oo) {
        super(abstractMapBasedMultimap, obj, list, oooO0oo);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public final void add(int i, Object obj) {
        Wja3o2vx62();
        boolean isEmpty = this.o0000OO.isEmpty();
        ((List) this.o0000OO).add(i, obj);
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
        boolean addAll = ((List) this.o0000OO).addAll(i, collection);
        if (addAll) {
            AbstractMapBasedMultimap.access$212(this.o0000Oo, this.o0000OO.size() - size);
            if (size == 0) {
                HISPj7KHQ7();
            }
        }
        return addAll;
    }

    public final Object get(int i) {
        Wja3o2vx62();
        return ((List) this.o0000OO).get(i);
    }

    public final int indexOf(Object obj) {
        Wja3o2vx62();
        return ((List) this.o0000OO).indexOf(obj);
    }

    public final int lastIndexOf(Object obj) {
        Wja3o2vx62();
        return ((List) this.o0000OO).lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        Wja3o2vx62();
        return new OooO(this);
    }

    public final Object remove(int i) {
        Wja3o2vx62();
        Object remove = ((List) this.o0000OO).remove(i);
        AbstractMapBasedMultimap.access$210(this.o0000Oo);
        DxDJysLV5r();
        return remove;
    }

    public final Object set(int i, Object obj) {
        Wja3o2vx62();
        return ((List) this.o0000OO).set(i, obj);
    }

    public final List subList(int i, int i2) {
        Wja3o2vx62();
        List subList = ((List) this.o0000OO).subList(i, i2);
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo == null) {
            oooO0oo = this;
        }
        return this.o0000Oo.wrapList(this.o0000OO0, subList, oooO0oo);
    }

    public final ListIterator listIterator(int i) {
        Wja3o2vx62();
        return new OooO(this, i);
    }
}
