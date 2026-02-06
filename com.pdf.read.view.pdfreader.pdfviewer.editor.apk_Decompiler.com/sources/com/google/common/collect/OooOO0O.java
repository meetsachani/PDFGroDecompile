package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

public final class OooOO0O extends OooOOO0 implements NavigableSet {
    public final /* synthetic */ AbstractMapBasedMultimap o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0O(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, NavigableSet navigableSet, C4891OooO0oo oooO0oo) {
        super(abstractMapBasedMultimap, obj, navigableSet, oooO0oo);
        this.o0000OoO = abstractMapBasedMultimap;
    }

    /* renamed from: R7N8DF4OVS */
    public final NavigableSet BsUTWEAMAI() {
        return (NavigableSet) ((SortedSet) this.o0000OO);
    }

    public final OooOO0O cWbN6pumKk(NavigableSet navigableSet) {
        C4891OooO0oo oooO0oo = this.o0000OOO;
        if (oooO0oo == null) {
            oooO0oo = this;
        }
        return new OooOO0O(this.o0000OoO, this.o0000OO0, navigableSet, oooO0oo);
    }

    public final Object ceiling(Object obj) {
        return BsUTWEAMAI().ceiling(obj);
    }

    public final Iterator descendingIterator() {
        return new OyIbF7L6XB((C4891OooO0oo) this, BsUTWEAMAI().descendingIterator());
    }

    public final NavigableSet descendingSet() {
        return cWbN6pumKk(BsUTWEAMAI().descendingSet());
    }

    public final Object floor(Object obj) {
        return BsUTWEAMAI().floor(obj);
    }

    public final NavigableSet headSet(Object obj, boolean z) {
        return cWbN6pumKk(BsUTWEAMAI().headSet(obj, z));
    }

    public final Object higher(Object obj) {
        return BsUTWEAMAI().higher(obj);
    }

    public final Object lower(Object obj) {
        return BsUTWEAMAI().lower(obj);
    }

    public final Object pollFirst() {
        return C6887OooO0oo.Oooo0oO(iterator());
    }

    public final Object pollLast() {
        return C6887OooO0oo.Oooo0oO(descendingIterator());
    }

    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return cWbN6pumKk(BsUTWEAMAI().subSet(obj, z, obj2, z2));
    }

    public final NavigableSet tailSet(Object obj, boolean z) {
        return cWbN6pumKk(BsUTWEAMAI().tailSet(obj, z));
    }
}
