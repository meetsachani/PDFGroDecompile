package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6996OoooOOO;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000o0  reason: case insensitive filesystem */
public final class C9827o0000o0 extends C6996OoooOOO implements SortedSet {
    public final Map HISPj7KHQ7() {
        return (SortedMap) this.o0000OOO;
    }

    public final Comparator comparator() {
        return ((SortedMap) this.o0000OOO).comparator();
    }

    public final Object first() {
        return ((SortedMap) this.o0000OOO).firstKey();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, com.ping.comed.collect.OoooOOO] */
    public final SortedSet headSet(Object obj) {
        return new C6996OoooOOO((Map) ((SortedMap) this.o0000OOO).headMap(obj));
    }

    public final Object last() {
        return ((SortedMap) this.o0000OOO).lastKey();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, com.ping.comed.collect.OoooOOO] */
    public final SortedSet subSet(Object obj, Object obj2) {
        return new C6996OoooOOO((Map) ((SortedMap) this.o0000OOO).subMap(obj, obj2));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, com.ping.comed.collect.OoooOOO] */
    public final SortedSet tailSet(Object obj) {
        return new C6996OoooOOO((Map) ((SortedMap) this.o0000OOO).tailMap(obj));
    }
}
