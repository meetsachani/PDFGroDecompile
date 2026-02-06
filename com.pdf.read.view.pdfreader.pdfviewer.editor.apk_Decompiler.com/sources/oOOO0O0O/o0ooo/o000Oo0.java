package oOOO0O0O.o0Ooo;

import java.util.Comparator;
import java.util.SortedMap;

public final class o000Oo0 extends o000O0O implements SortedMap {
    public final Comparator comparator() {
        return ((SortedMap) this.o0000OO0).comparator();
    }

    public final Object firstKey() {
        return ((SortedMap) this.o0000OO0).firstKey();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0Ooo.o000O0O, java.util.SortedMap] */
    public final SortedMap headMap(Object obj) {
        return new o000O0O(((SortedMap) this.o0000OO0).headMap(obj), this.o0000OO);
    }

    public final Object lastKey() {
        return ((SortedMap) this.o0000OO0).lastKey();
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o0Ooo.o000O0O, java.util.SortedMap] */
    public final SortedMap subMap(Object obj, Object obj2) {
        return new o000O0O(((SortedMap) this.o0000OO0).subMap(obj, obj2), this.o0000OO);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0Ooo.o000O0O, java.util.SortedMap] */
    public final SortedMap tailMap(Object obj) {
        return new o000O0O(((SortedMap) this.o0000OO0).tailMap(obj), this.o0000OO);
    }
}
