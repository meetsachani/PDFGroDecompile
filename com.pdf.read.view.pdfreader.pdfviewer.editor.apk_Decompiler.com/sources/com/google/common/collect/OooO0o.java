package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

public class OooO0o extends OooO00o implements SortedMap {
    public SortedSet o0000OOO;
    public final /* synthetic */ AbstractMapBasedMultimap o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0o(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.o0000OOo = abstractMapBasedMultimap;
    }

    public SortedMap OyIbF7L6XB() {
        return (SortedMap) this.o0000OO0;
    }

    /* renamed from: SJowARcXwM */
    public SortedSet keySet() {
        SortedSet sortedSet = this.o0000OOO;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet cWbN6pumKk = DxDJysLV5r();
        this.o0000OOO = cWbN6pumKk;
        return cWbN6pumKk;
    }

    /* renamed from: cWbN6pumKk */
    public SortedSet DxDJysLV5r() {
        return new C4890OooO0oO(this.o0000OOo, OyIbF7L6XB());
    }

    public final Comparator comparator() {
        return OyIbF7L6XB().comparator();
    }

    public final Object firstKey() {
        return OyIbF7L6XB().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new OooO0o(this.o0000OOo, OyIbF7L6XB().headMap(obj));
    }

    public final Object lastKey() {
        return OyIbF7L6XB().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new OooO0o(this.o0000OOo, OyIbF7L6XB().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new OooO0o(this.o0000OOo, OyIbF7L6XB().tailMap(obj));
    }
}
