package com.ping.comed.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: com.ping.comed.collect.OooO0Oo  reason: case insensitive filesystem */
public final class C6963OooO0Oo extends OooO0O0 implements SortedSet {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6963OooO0Oo(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, (Map) sortedMap);
        this.o0000Oo = abstractMapBasedMultimap;
    }

    public final Comparator comparator() {
        return ((SortedMap) this.o0000OOO).comparator();
    }

    public final Object first() {
        return ((SortedMap) this.o0000OOO).firstKey();
    }

    public final SortedSet headSet(Object obj) {
        return new C6963OooO0Oo(this.o0000Oo, ((SortedMap) this.o0000OOO).headMap(obj));
    }

    public final Object last() {
        return ((SortedMap) this.o0000OOO).lastKey();
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        return new C6963OooO0Oo(this.o0000Oo, ((SortedMap) this.o0000OOO).subMap(obj, obj2));
    }

    public final SortedSet tailSet(Object obj) {
        return new C6963OooO0Oo(this.o0000Oo, ((SortedMap) this.o0000OOO).tailMap(obj));
    }
}
