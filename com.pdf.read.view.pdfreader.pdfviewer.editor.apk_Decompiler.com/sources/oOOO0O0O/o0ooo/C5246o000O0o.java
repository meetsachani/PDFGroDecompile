package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.o0Ooo.o000O0o  reason: case insensitive filesystem */
public final class C5246o000O0o extends C5259o000Ooo implements NavigableSet {
    public final Map HISPj7KHQ7() {
        return (NavigableMap) ((Map) this.o0000OOO);
    }

    public final SortedMap Wja3o2vx62() {
        return (NavigableMap) ((Map) this.o0000OOO);
    }

    public final Object ceiling(Object obj) {
        return ((NavigableMap) ((Map) this.o0000OOO)).ceilingKey(obj);
    }

    public final Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    public final NavigableSet descendingSet() {
        return ((NavigableMap) ((Map) this.o0000OOO)).descendingKeySet();
    }

    public final Object floor(Object obj) {
        return ((NavigableMap) ((Map) this.o0000OOO)).floorKey(obj);
    }

    public final NavigableSet headSet(Object obj, boolean z) {
        return ((NavigableMap) ((Map) this.o0000OOO)).headMap(obj, z).navigableKeySet();
    }

    public final Object higher(Object obj) {
        return ((NavigableMap) ((Map) this.o0000OOO)).higherKey(obj);
    }

    public final Object lower(Object obj) {
        return ((NavigableMap) ((Map) this.o0000OOO)).lowerKey(obj);
    }

    public final Object pollFirst() {
        return C4924OoooOoO.OooO(((NavigableMap) ((Map) this.o0000OOO)).pollFirstEntry());
    }

    public final Object pollLast() {
        return C4924OoooOoO.OooO(((NavigableMap) ((Map) this.o0000OOO)).pollLastEntry());
    }

    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return ((NavigableMap) ((Map) this.o0000OOO)).subMap(obj, z, obj2, z2).navigableKeySet();
    }

    public final NavigableSet tailSet(Object obj, boolean z) {
        return ((NavigableMap) ((Map) this.o0000OOO)).tailMap(obj, z).navigableKeySet();
    }

    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }
}
