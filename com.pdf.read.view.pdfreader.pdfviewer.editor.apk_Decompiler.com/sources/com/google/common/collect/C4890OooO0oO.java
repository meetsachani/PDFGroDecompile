package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.google.common.collect.OooO0oO  reason: case insensitive filesystem */
public class C4890OooO0oO extends OooO0OO implements SortedSet {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4890OooO0oO(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public SortedMap Wja3o2vx62() {
        return (SortedMap) ((Map) this.o0000OOO);
    }

    public final Comparator comparator() {
        return Wja3o2vx62().comparator();
    }

    public final Object first() {
        return Wja3o2vx62().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C4890OooO0oO(this.o0000Oo, Wja3o2vx62().headMap(obj));
    }

    public final Object last() {
        return Wja3o2vx62().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C4890OooO0oO(this.o0000Oo, Wja3o2vx62().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C4890OooO0oO(this.o0000Oo, Wja3o2vx62().tailMap(obj));
    }
}
