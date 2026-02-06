package oOOO0O0O.o0Ooo;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.o0Ooo.o000Ooo  reason: case insensitive filesystem */
public class C5259o000Ooo extends C5234o0000Ooo implements SortedSet {
    /* renamed from: Wja3o2vx62 */
    public SortedMap HISPj7KHQ7() {
        return (SortedMap) ((Map) this.o0000OOO);
    }

    public final Comparator comparator() {
        return HISPj7KHQ7().comparator();
    }

    public final Object first() {
        return HISPj7KHQ7().firstKey();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, oOOO0O0O.o0Ooo.o0000Ooo] */
    public SortedSet headSet(Object obj) {
        return new C5234o0000Ooo((Map) HISPj7KHQ7().headMap(obj));
    }

    public final Object last() {
        return HISPj7KHQ7().lastKey();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, oOOO0O0O.o0Ooo.o0000Ooo] */
    public SortedSet subSet(Object obj, Object obj2) {
        return new C5234o0000Ooo((Map) HISPj7KHQ7().subMap(obj, obj2));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, oOOO0O0O.o0Ooo.o0000Ooo] */
    public SortedSet tailSet(Object obj) {
        return new C5234o0000Ooo((Map) HISPj7KHQ7().tailMap(obj));
    }
}
