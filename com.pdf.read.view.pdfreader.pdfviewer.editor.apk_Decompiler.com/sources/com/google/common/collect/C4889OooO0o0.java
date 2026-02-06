package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.OooO0o0  reason: case insensitive filesystem */
public final class C4889OooO0o0 extends C4890OooO0oO implements NavigableSet {
    public final /* synthetic */ AbstractMapBasedMultimap o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4889OooO0o0(AbstractMapBasedMultimap abstractMapBasedMultimap, NavigableMap navigableMap) {
        super(abstractMapBasedMultimap, navigableMap);
        this.o0000OoO = abstractMapBasedMultimap;
    }

    /* renamed from: DxDJysLV5r */
    public final NavigableMap Wja3o2vx62() {
        return (NavigableMap) ((SortedMap) ((Map) this.o0000OOO));
    }

    public final Object ceiling(Object obj) {
        return Wja3o2vx62().ceilingKey(obj);
    }

    public final Iterator descendingIterator() {
        return ((OooO0OO) descendingSet()).iterator();
    }

    public final NavigableSet descendingSet() {
        return new C4889OooO0o0(this.o0000OoO, Wja3o2vx62().descendingMap());
    }

    public final Object floor(Object obj) {
        return Wja3o2vx62().floorKey(obj);
    }

    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    public final Object higher(Object obj) {
        return Wja3o2vx62().higherKey(obj);
    }

    public final Object lower(Object obj) {
        return Wja3o2vx62().lowerKey(obj);
    }

    public final Object pollFirst() {
        return C6887OooO0oo.Oooo0oO(iterator());
    }

    public final Object pollLast() {
        return C6887OooO0oo.Oooo0oO(descendingIterator());
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    public final NavigableSet headSet(Object obj, boolean z) {
        return new C4889OooO0o0(this.o0000OoO, Wja3o2vx62().headMap(obj, z));
    }

    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new C4889OooO0o0(this.o0000OoO, Wja3o2vx62().subMap(obj, z, obj2, z2));
    }

    public final NavigableSet tailSet(Object obj, boolean z) {
        return new C4889OooO0o0(this.o0000OoO, Wja3o2vx62().tailMap(obj, z));
    }
}
