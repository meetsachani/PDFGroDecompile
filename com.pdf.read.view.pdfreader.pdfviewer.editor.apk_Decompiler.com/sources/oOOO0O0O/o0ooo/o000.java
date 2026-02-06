package oOOO0O0O.o0Ooo;

import com.google.common.collect.o0Oo0oo;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

public abstract class o000 extends C5205OoooOOO implements NavigableMap {
    private transient Comparator<Object> comparator;
    private transient Set<Map.Entry<Object, Object>> entrySet;
    private transient NavigableSet<Object> navigableKeySet;

    public final Map.Entry ceilingEntry(Object obj) {
        return ((OooO0O0) this).o0000OO0.floorEntry(obj);
    }

    public final Object ceilingKey(Object obj) {
        return ((OooO0O0) this).o0000OO0.floorKey(obj);
    }

    public final Comparator comparator() {
        Comparator<Object> comparator2 = this.comparator;
        if (comparator2 != null) {
            return comparator2;
        }
        Comparator comparator3 = ((OooO0O0) this).o0000OO0.comparator();
        if (comparator3 == null) {
            comparator3 = o0Oo0oo.natural();
        }
        o0Oo0oo reverse = o0Oo0oo.from(comparator3).reverse();
        this.comparator = reverse;
        return reverse;
    }

    public final Object delegate() {
        return ((OooO0O0) this).o0000OO0;
    }

    public final NavigableSet descendingKeySet() {
        return ((OooO0O0) this).o0000OO0.navigableKeySet();
    }

    public final NavigableMap descendingMap() {
        return ((OooO0O0) this).o0000OO0;
    }

    public final Set entrySet() {
        Set<Map.Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C5245o0000ooO o0000ooo = new C5245o0000ooO(this, 0);
        this.entrySet = o0000ooo;
        return o0000ooo;
    }

    public final Map.Entry firstEntry() {
        return ((OooO0O0) this).o0000OO0.lastEntry();
    }

    public final Object firstKey() {
        return ((OooO0O0) this).o0000OO0.lastKey();
    }

    public final Map.Entry floorEntry(Object obj) {
        return ((OooO0O0) this).o0000OO0.ceilingEntry(obj);
    }

    public final Object floorKey(Object obj) {
        return ((OooO0O0) this).o0000OO0.ceilingKey(obj);
    }

    public final NavigableMap headMap(Object obj, boolean z) {
        return ((OooO0O0) this).o0000OO0.tailMap(obj, z).descendingMap();
    }

    public final Map.Entry higherEntry(Object obj) {
        return ((OooO0O0) this).o0000OO0.lowerEntry(obj);
    }

    public final Object higherKey(Object obj) {
        return ((OooO0O0) this).o0000OO0.lowerKey(obj);
    }

    public final Set keySet() {
        return navigableKeySet();
    }

    public final Map.Entry lastEntry() {
        return ((OooO0O0) this).o0000OO0.firstEntry();
    }

    public final Object lastKey() {
        return ((OooO0O0) this).o0000OO0.firstKey();
    }

    public final Map.Entry lowerEntry(Object obj) {
        return ((OooO0O0) this).o0000OO0.higherEntry(obj);
    }

    public final Object lowerKey(Object obj) {
        return ((OooO0O0) this).o0000OO0.higherKey(obj);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.NavigableSet<java.lang.Object>, oOOO0O0O.o0Ooo.o0000Ooo, java.util.NavigableSet] */
    public final NavigableSet navigableKeySet() {
        NavigableSet<Object> navigableSet = this.navigableKeySet;
        if (navigableSet != null) {
            return navigableSet;
        }
        ? o0000ooo = new C5234o0000Ooo((Map) this);
        this.navigableKeySet = o0000ooo;
        return o0000ooo;
    }

    public final Map.Entry pollFirstEntry() {
        return ((OooO0O0) this).o0000OO0.pollLastEntry();
    }

    public final Map.Entry pollLastEntry() {
        return ((OooO0O0) this).o0000OO0.pollFirstEntry();
    }

    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return ((OooO0O0) this).o0000OO0.subMap(obj2, z2, obj, z).descendingMap();
    }

    public final NavigableMap tailMap(Object obj, boolean z) {
        return ((OooO0O0) this).o0000OO0.headMap(obj, z).descendingMap();
    }

    public final String toString() {
        return standardToString();
    }

    public final Collection values() {
        return new o000O0((Map) this);
    }

    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Map m266delegate() {
        return ((OooO0O0) this).o0000OO0;
    }
}
