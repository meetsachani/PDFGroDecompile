package oOOO0O0O.o0Ooo;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.SortedMap;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo.OooooO0  reason: case insensitive filesystem */
public abstract class C5212OooooO0 extends C5205OoooOOO implements SortedMap {
    public static int unsafeCompare(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator == null ? ((Comparable) obj).compareTo(obj2) : comparator.compare(obj, obj2);
    }

    public Comparator<Object> comparator() {
        return delegate().comparator();
    }

    public abstract SortedMap delegate();

    public Object firstKey() {
        return delegate().firstKey();
    }

    public Object lastKey() {
        return delegate().lastKey();
    }

    public boolean standardContainsKey(Object obj) {
        try {
            return unsafeCompare(comparator(), tailMap(obj).firstKey(), obj) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    public SortedMap<Object, Object> standardSubMap(Object obj, Object obj2) {
        C5505OooOOO0.Oooo0oO(unsafeCompare(comparator(), obj, obj2) <= 0, "fromKey must be <= toKey");
        return tailMap(obj).headMap(obj2);
    }
}
