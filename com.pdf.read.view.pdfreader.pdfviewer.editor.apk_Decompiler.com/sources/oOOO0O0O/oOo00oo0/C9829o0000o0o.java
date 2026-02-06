package oOOO0O0O.oOo00Oo0;

import java.util.Comparator;
import java.util.SortedMap;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000o0o  reason: case insensitive filesystem */
public final class C9829o0000o0o extends C9828o0000o0O implements SortedMap {
    public final Comparator comparator() {
        return ((SortedMap) this.o0000OO0).comparator();
    }

    public final Object firstKey() {
        return ((SortedMap) this.o0000OO0).firstKey();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oOo00Oo0.o0000o0O, java.util.SortedMap] */
    public final SortedMap headMap(Object obj) {
        return new C9828o0000o0O(((SortedMap) this.o0000OO0).headMap(obj), this.o0000OO);
    }

    public final Object lastKey() {
        return ((SortedMap) this.o0000OO0).lastKey();
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.oOo00Oo0.o0000o0O, java.util.SortedMap] */
    public final SortedMap subMap(Object obj, Object obj2) {
        return new C9828o0000o0O(((SortedMap) this.o0000OO0).subMap(obj, obj2), this.o0000OO);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oOo00Oo0.o0000o0O, java.util.SortedMap] */
    public final SortedMap tailMap(Object obj) {
        return new C9828o0000o0O(((SortedMap) this.o0000OO0).tailMap(obj), this.o0000OO);
    }
}
