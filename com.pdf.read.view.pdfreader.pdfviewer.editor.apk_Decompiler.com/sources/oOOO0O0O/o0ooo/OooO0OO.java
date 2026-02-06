package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

public abstract class OooO0OO extends C5256o000OoO implements NavigableMap {
    public abstract Iterator DxDJysLV5r();

    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    public final Object ceilingKey(Object obj) {
        return C4924OoooOoO.OooO(ceilingEntry(obj));
    }

    public final NavigableSet descendingKeySet() {
        return ((o000) descendingMap()).navigableKeySet();
    }

    public final NavigableMap descendingMap() {
        return new OooO0O0(this);
    }

    public final Map.Entry firstEntry() {
        return (Map.Entry) C6887OooO0oo.Oooo000(HISPj7KHQ7(), (String) null);
    }

    public final Object firstKey() {
        Map.Entry firstEntry = firstEntry();
        if (firstEntry != null) {
            return firstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    public final Object floorKey(Object obj) {
        return C4924OoooOoO.OooO(floorEntry(obj));
    }

    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    public final Object higherKey(Object obj) {
        return C4924OoooOoO.OooO(higherEntry(obj));
    }

    public final Set keySet() {
        return new C5234o0000Ooo((Map) this);
    }

    public final Map.Entry lastEntry() {
        return (Map.Entry) C6887OooO0oo.Oooo000(DxDJysLV5r(), (String) null);
    }

    public final Object lastKey() {
        Map.Entry lastEntry = lastEntry();
        if (lastEntry != null) {
            return lastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    public final Object lowerKey(Object obj) {
        return C4924OoooOoO.OooO(lowerEntry(obj));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo.o0000Ooo, java.util.NavigableSet] */
    public final NavigableSet navigableKeySet() {
        return new C5234o0000Ooo((Map) this);
    }

    public final Map.Entry pollFirstEntry() {
        return (Map.Entry) C6887OooO0oo.Oooo0oO(HISPj7KHQ7());
    }

    public final Map.Entry pollLastEntry() {
        return (Map.Entry) C6887OooO0oo.Oooo0oO(DxDJysLV5r());
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
