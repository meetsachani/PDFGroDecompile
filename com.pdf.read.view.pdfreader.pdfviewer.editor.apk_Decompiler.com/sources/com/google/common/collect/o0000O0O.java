package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5225o000000o;
import oOOO0O0O.o0Ooo.OooO0OO;
import oOOO0O0O.o0Ooo.o00000O0;

public final class o0000O0O extends OooO0OO {
    /* access modifiers changed from: private */
    public final Range<Cut<Comparable<?>>> complementLowerBoundWindow;
    private final NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> positiveRangesByLowerBound;
    private final NavigableMap<Cut<Comparable<?>>, Range<Comparable<?>>> positiveRangesByUpperBound;

    public o0000O0O(NavigableMap navigableMap, Range range) {
        this.positiveRangesByLowerBound = navigableMap;
        this.positiveRangesByUpperBound = new o000OO(navigableMap);
        this.complementLowerBoundWindow = range;
    }

    public final Iterator DxDJysLV5r() {
        Cut<C> cut;
        o00000O0 Oooo0o = C6887OooO0oo.Oooo0o(this.positiveRangesByUpperBound.headMap(this.complementLowerBoundWindow.hasUpperBound() ? this.complementLowerBoundWindow.upperEndpoint() : Cut.aboveAll(), this.complementLowerBoundWindow.hasUpperBound() && this.complementLowerBoundWindow.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
        if (Oooo0o.hasNext()) {
            cut = ((Range) Oooo0o.HISPj7KHQ7()).upperBound == Cut.aboveAll() ? ((Range) Oooo0o.next()).lowerBound : this.positiveRangesByLowerBound.higherKey(((Range) Oooo0o.HISPj7KHQ7()).upperBound);
        } else if (!this.complementLowerBoundWindow.contains(Cut.belowAll()) || this.positiveRangesByLowerBound.containsKey(Cut.belowAll())) {
            return C5225o000000o.o0000OO0;
        } else {
            cut = this.positiveRangesByLowerBound.higherKey(Cut.belowAll());
        }
        return new o0000O0(this, (Cut) C3595DxDJysLV5r.OooOo(cut, Cut.aboveAll()), Oooo0o, 1);
    }

    public final Iterator HISPj7KHQ7() {
        Collection<Range<Comparable<?>>> collection;
        Cut<C> cut;
        if (this.complementLowerBoundWindow.hasLowerBound()) {
            collection = this.positiveRangesByUpperBound.tailMap(this.complementLowerBoundWindow.lowerEndpoint(), this.complementLowerBoundWindow.lowerBoundType() == BoundType.CLOSED).values();
        } else {
            collection = this.positiveRangesByUpperBound.values();
        }
        o00000O0 Oooo0o = C6887OooO0oo.Oooo0o(collection.iterator());
        if (this.complementLowerBoundWindow.contains(Cut.belowAll()) && (!Oooo0o.hasNext() || ((Range) Oooo0o.HISPj7KHQ7()).lowerBound != Cut.belowAll())) {
            cut = Cut.belowAll();
        } else if (!Oooo0o.hasNext()) {
            return C5225o000000o.o0000OO0;
        } else {
            cut = ((Range) Oooo0o.next()).upperBound;
        }
        return new o0000O0(this, cut, Oooo0o, 0);
    }

    /* renamed from: R7N8DF4OVS */
    public final Range get(Object obj) {
        if (obj instanceof Cut) {
            try {
                Cut cut = (Cut) obj;
                Map.Entry firstEntry = cWbN6pumKk(Range.downTo(cut, BoundType.forBoolean(true))).firstEntry();
                if (firstEntry != null && ((Cut) firstEntry.getKey()).equals(cut)) {
                    return (Range) firstEntry.getValue();
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final NavigableMap cWbN6pumKk(Range range) {
        if (!this.complementLowerBoundWindow.isConnected(range)) {
            return ImmutableSortedMap.of();
        }
        return new o0000O0O(this.positiveRangesByLowerBound, range.intersection(this.complementLowerBoundWindow));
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

    public final int size() {
        return C6887OooO0oo.OoooO(HISPj7KHQ7());
    }

    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return cWbN6pumKk(Range.range((Cut) obj, BoundType.forBoolean(z), (Cut) obj2, BoundType.forBoolean(z2)));
    }

    public final NavigableMap tailMap(Object obj, boolean z) {
        return cWbN6pumKk(Range.downTo((Cut) obj, BoundType.forBoolean(z)));
    }
}
