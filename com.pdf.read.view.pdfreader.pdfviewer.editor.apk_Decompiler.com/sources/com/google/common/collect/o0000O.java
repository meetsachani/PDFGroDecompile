package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import oOOO0O0O.o0Ooo.C5225o000000o;
import oOOO0O0O.o0Ooo.OooO0OO;

public final class o0000O extends OooO0OO {
    /* access modifiers changed from: private */
    public final Range<Cut<Comparable<?>>> lowerBoundWindow;
    private final NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> rangesByLowerBound;
    private final NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> rangesByUpperBound;
    /* access modifiers changed from: private */
    public final Range<Comparable<?>> restriction;

    public o0000O(Range range, Range range2, NavigableMap navigableMap) {
        range.getClass();
        this.lowerBoundWindow = range;
        range2.getClass();
        this.restriction = range2;
        navigableMap.getClass();
        this.rangesByLowerBound = navigableMap;
        this.rangesByUpperBound = new o000OO(navigableMap);
    }

    public final Iterator DxDJysLV5r() {
        if (this.restriction.isEmpty()) {
            return C5225o000000o.o0000OO0;
        }
        Cut cut = (Cut) o0Oo0oo.natural().min(this.lowerBoundWindow.upperBound, Cut.belowValue(this.restriction.upperBound));
        return new C4935o000000o(this, this.rangesByLowerBound.headMap((Cut) cut.endpoint(), cut.typeAsUpperBound() == BoundType.CLOSED).descendingMap().values().iterator(), 3);
    }

    public final Iterator HISPj7KHQ7() {
        Iterator<Range<Comparable<?>>> it2;
        if (this.restriction.isEmpty()) {
            return C5225o000000o.o0000OO0;
        }
        if (this.lowerBoundWindow.upperBound.isLessThan(this.restriction.lowerBound)) {
            return C5225o000000o.o0000OO0;
        }
        boolean z = false;
        if (this.lowerBoundWindow.lowerBound.isLessThan(this.restriction.lowerBound)) {
            it2 = this.rangesByUpperBound.tailMap(this.restriction.lowerBound, false).values().iterator();
        } else {
            NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> navigableMap = this.rangesByLowerBound;
            Cut cut = (Cut) this.lowerBoundWindow.lowerBound.endpoint();
            if (this.lowerBoundWindow.lowerBoundType() == BoundType.CLOSED) {
                z = true;
            }
            it2 = navigableMap.tailMap(cut, z).values().iterator();
        }
        return new o00000O(this, it2, (Cut) o0Oo0oo.natural().min(this.lowerBoundWindow.upperBound, Cut.belowValue(this.restriction.upperBound)));
    }

    public final NavigableMap SJowARcXwM(Range range) {
        return !range.isConnected(this.lowerBoundWindow) ? ImmutableSortedMap.of() : new o0000O(this.lowerBoundWindow.intersection(range), this.restriction, this.rangesByLowerBound);
    }

    /* renamed from: cWbN6pumKk */
    public final Range get(Object obj) {
        if (obj instanceof Cut) {
            try {
                Cut cut = (Cut) obj;
                if (this.lowerBoundWindow.contains(cut) && cut.compareTo(this.restriction.lowerBound) >= 0) {
                    if (cut.compareTo(this.restriction.upperBound) < 0) {
                        if (cut.equals(this.restriction.lowerBound)) {
                            Map.Entry<Cut<Comparable<?>>, Range<Comparable<?>>> floorEntry = this.rangesByLowerBound.floorEntry(cut);
                            Range value = floorEntry == null ? null : floorEntry.getValue();
                            if (value != null && value.upperBound.compareTo(this.restriction.lowerBound) > 0) {
                                return value.intersection(this.restriction);
                            }
                        } else {
                            Range range = this.rangesByLowerBound.get(cut);
                            if (range != null) {
                                return range.intersection(this.restriction);
                            }
                        }
                    }
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final Comparator comparator() {
        return o0Oo0oo.natural();
    }

    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final NavigableMap headMap(Object obj, boolean z) {
        return SJowARcXwM(Range.upTo((Cut) obj, BoundType.forBoolean(z)));
    }

    public final int size() {
        return C6887OooO0oo.OoooO(HISPj7KHQ7());
    }

    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return SJowARcXwM(Range.range((Cut) obj, BoundType.forBoolean(z), (Cut) obj2, BoundType.forBoolean(z2)));
    }

    public final NavigableMap tailMap(Object obj, boolean z) {
        return SJowARcXwM(Range.downTo((Cut) obj, BoundType.forBoolean(z)));
    }
}
