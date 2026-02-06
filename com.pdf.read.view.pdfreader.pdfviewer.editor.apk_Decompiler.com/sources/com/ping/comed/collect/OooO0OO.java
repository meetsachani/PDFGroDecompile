package com.ping.comed.collect;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;

public final class OooO0OO extends OyIbF7L6XB implements SortedMap {
    public C6963OooO0Oo o0000OOO;
    public final /* synthetic */ AbstractMapBasedMultimap o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(AbstractMapBasedMultimap abstractMapBasedMultimap, SortedMap sortedMap) {
        super(abstractMapBasedMultimap, sortedMap);
        this.o0000OOo = abstractMapBasedMultimap;
    }

    public final Set DxDJysLV5r() {
        return new C6963OooO0Oo(this.o0000OOo, (SortedMap) this.o0000OO0);
    }

    public final Comparator comparator() {
        return ((SortedMap) this.o0000OO0).comparator();
    }

    public final Object firstKey() {
        return ((SortedMap) this.o0000OO0).firstKey();
    }

    public final SortedMap headMap(Object obj) {
        return new OooO0OO(this.o0000OOo, ((SortedMap) this.o0000OO0).headMap(obj));
    }

    public final Set keySet() {
        C6963OooO0Oo oooO0Oo = this.o0000OOO;
        if (oooO0Oo != null) {
            return oooO0Oo;
        }
        C6963OooO0Oo oooO0Oo2 = new C6963OooO0Oo(this.o0000OOo, (SortedMap) this.o0000OO0);
        this.o0000OOO = oooO0Oo2;
        return oooO0Oo2;
    }

    public final Object lastKey() {
        return ((SortedMap) this.o0000OO0).lastKey();
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        return new OooO0OO(this.o0000OOo, ((SortedMap) this.o0000OO0).subMap(obj, obj2));
    }

    public final SortedMap tailMap(Object obj) {
        return new OooO0OO(this.o0000OOo, ((SortedMap) this.o0000OO0).tailMap(obj));
    }
}
