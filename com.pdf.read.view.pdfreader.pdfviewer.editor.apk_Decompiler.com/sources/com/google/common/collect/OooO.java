package com.google.common.collect;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public final class OooO extends OyIbF7L6XB implements ListIterator {
    public final /* synthetic */ OooOO0 o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(OooOO0 oooOO0) {
        super((C4891OooO0oo) oooOO0);
        this.o0000Oo0 = oooOO0;
    }

    public final ListIterator Wja3o2vx62() {
        HISPj7KHQ7();
        return (ListIterator) this.o0000OO;
    }

    public final void add(Object obj) {
        OooOO0 oooOO0 = this.o0000Oo0;
        boolean isEmpty = oooOO0.isEmpty();
        Wja3o2vx62().add(obj);
        AbstractMapBasedMultimap.access$208(oooOO0.o0000Oo);
        if (isEmpty) {
            oooOO0.HISPj7KHQ7();
        }
    }

    public final boolean hasPrevious() {
        return Wja3o2vx62().hasPrevious();
    }

    public final int nextIndex() {
        return Wja3o2vx62().nextIndex();
    }

    public final Object previous() {
        return Wja3o2vx62().previous();
    }

    public final int previousIndex() {
        return Wja3o2vx62().previousIndex();
    }

    public final void set(Object obj) {
        Wja3o2vx62().set(obj);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(OooOO0 oooOO0, int i) {
        super((C4891OooO0oo) oooOO0, (Iterator) ((List) oooOO0.o0000OO).listIterator(i));
        this.o0000Oo0 = oooOO0;
    }
}
