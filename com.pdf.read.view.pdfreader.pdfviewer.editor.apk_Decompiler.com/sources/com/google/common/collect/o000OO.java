package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import oOOO0O0O.o0Ooo.OooO0OO;
import oOOO0O0O.o0Ooo.o00000O0;

public final class o000OO extends OooO0OO {
    private final NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> rangesByLowerBound;
    /* access modifiers changed from: private */
    public final Range<Cut<Comparable<?>>> upperBoundWindow;

    public o000OO(NavigableMap navigableMap) {
        this.rangesByLowerBound = navigableMap;
        this.upperBoundWindow = Range.all();
    }

    public final Iterator DxDJysLV5r() {
        o00000O0 Oooo0o = C6887OooO0oo.Oooo0o((this.upperBoundWindow.hasUpperBound() ? this.rangesByLowerBound.headMap(this.upperBoundWindow.upperEndpoint(), false).descendingMap().values() : this.rangesByLowerBound.descendingMap().values()).iterator());
        if (Oooo0o.hasNext() && this.upperBoundWindow.upperBound.isLessThan(((Range) Oooo0o.HISPj7KHQ7()).upperBound)) {
            Oooo0o.next();
        }
        return new C4935o000000o(this, Oooo0o, 2);
    }

    public final Iterator HISPj7KHQ7() {
        Iterator<Range<Comparable<?>>> it2;
        if (!this.upperBoundWindow.hasLowerBound()) {
            it2 = this.rangesByLowerBound.values().iterator();
        } else {
            Map.Entry<Cut<Comparable<?>>, Range<Comparable<?>>> lowerEntry = this.rangesByLowerBound.lowerEntry(this.upperBoundWindow.lowerEndpoint());
            it2 = lowerEntry == null ? this.rangesByLowerBound.values().iterator() : this.upperBoundWindow.lowerBound.isLessThan(lowerEntry.getValue().upperBound) ? this.rangesByLowerBound.tailMap(lowerEntry.getKey(), true).values().iterator() : this.rangesByLowerBound.tailMap(this.upperBoundWindow.lowerEndpoint(), true).values().iterator();
        }
        return new C4935o000000o(this, it2, 1);
    }

    /* renamed from: R7N8DF4OVS */
    public final Range get(Object obj) {
        Map.Entry<Cut<Comparable<?>>, Range<Comparable<?>>> lowerEntry;
        if (obj instanceof Cut) {
            try {
                Cut cut = (Cut) obj;
                if (this.upperBoundWindow.contains(cut) && (lowerEntry = this.rangesByLowerBound.lowerEntry(cut)) != null && lowerEntry.getValue().upperBound.equals(cut)) {
                    return lowerEntry.getValue();
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final NavigableMap cWbN6pumKk(Range range) {
        return range.isConnected(this.upperBoundWindow) ? new o000OO(this.rangesByLowerBound, range.intersection(this.upperBoundWindow)) : ImmutableSortedMap.of();
    }

    public final Comparator comparator() {
        return o0Oo0oo.natural();
    }

    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final NavigableMap headMap(Object obj, boolean z) {
        return cWbN6pumKk(Range.upTo((Cut) obj, BoundType.forBoolean(z)));
    }

    public final boolean isEmpty() {
        return this.upperBoundWindow.equals(Range.all()) ? this.rangesByLowerBound.isEmpty() : !((R7N8DF4OVS) HISPj7KHQ7()).hasNext();
    }

    public final int size() {
        return this.upperBoundWindow.equals(Range.all()) ? this.rangesByLowerBound.size() : C6887OooO0oo.OoooO(HISPj7KHQ7());
    }

    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return cWbN6pumKk(Range.range((Cut) obj, BoundType.forBoolean(z), (Cut) obj2, BoundType.forBoolean(z2)));
    }

    public final NavigableMap tailMap(Object obj, boolean z) {
        return cWbN6pumKk(Range.downTo((Cut) obj, BoundType.forBoolean(z)));
    }

    public o000OO(NavigableMap navigableMap, Range range) {
        this.rangesByLowerBound = navigableMap;
        this.upperBoundWindow = range;
    }
}
