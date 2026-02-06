package com.ping.comed.collect;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public final class OooO0o extends Wja3o2vx62 implements ListIterator {
    public final /* synthetic */ C6965OooO0oO o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0o(C6965OooO0oO oooO0oO) {
        super((C6964OooO0o0) oooO0oO);
        this.o0000Oo0 = oooO0oO;
    }

    public final ListIterator Wja3o2vx62() {
        HISPj7KHQ7();
        return (ListIterator) ((Iterator) this.o0000OO);
    }

    public final void add(Object obj) {
        C6965OooO0oO oooO0oO = this.o0000Oo0;
        boolean isEmpty = oooO0oO.isEmpty();
        Wja3o2vx62().add(obj);
        AbstractMapBasedMultimap.access$208(oooO0oO.o0000Oo);
        if (isEmpty) {
            oooO0oO.HISPj7KHQ7();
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
    public OooO0o(C6965OooO0oO oooO0oO, int i) {
        super(oooO0oO, ((List) oooO0oO.o0000OOO).listIterator(i));
        this.o0000Oo0 = oooO0oO;
    }
}
