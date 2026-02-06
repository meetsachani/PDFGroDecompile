package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collector;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.C5260o000Ooo0;
import oOOO0O0O.o0Ooo.OooOo;
import oOOO0O0O.o0Ooo.OooOo00;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public class ImmutableRangeMap<K extends Comparable<?>, V> implements C5260o000Ooo0, Serializable {
    private static final ImmutableRangeMap<Comparable<?>, Object> EMPTY = new ImmutableRangeMap<>(ImmutableList.of(), ImmutableList.of());
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public final transient ImmutableList<Range<K>> ranges;
    private final transient ImmutableList<V> values;

    public static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final ImmutableMap<Range<K>, V> mapOfRanges;

        public SerializedForm(ImmutableMap<Range<K>, V> immutableMap) {
            this.mapOfRanges = immutableMap;
        }

        public Object createRangeMap() {
            C4914Oooo0oO oooo0oO = new C4914Oooo0oO();
            oOO00O it2 = this.mapOfRanges.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                oooo0oO.eyd3OXAZgV((Range) entry.getKey(), entry.getValue());
            }
            return oooo0oO.HISPj7KHQ7();
        }

        public Object readResolve() {
            return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.of() : createRangeMap();
        }
    }

    public ImmutableRangeMap(ImmutableList<Range<K>> immutableList, ImmutableList<V> immutableList2) {
        this.ranges = immutableList;
        this.values = immutableList2;
    }

    public static <K extends Comparable<?>, V> C4914Oooo0oO builder() {
        return new C4914Oooo0oO();
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> copyOf(C5260o000Ooo0 o000ooo0) {
        if (o000ooo0 instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap) o000ooo0;
        }
        Map asMapOfRanges = o000ooo0.asMapOfRanges();
        int size = asMapOfRanges.size();
        C8275HISPj7KHQ7.OooO(size, "initialCapacity");
        Object[] objArr = new Object[size];
        int size2 = asMapOfRanges.size();
        C8275HISPj7KHQ7.OooO(size2, "initialCapacity");
        Object[] objArr2 = new Object[size2];
        int i = 0;
        int i2 = 0;
        for (Map.Entry entry : asMapOfRanges.entrySet()) {
            Range range = (Range) entry.getKey();
            range.getClass();
            int i3 = i + 1;
            if (objArr.length < i3) {
                objArr = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i3));
            }
            objArr[i] = range;
            Object value = entry.getValue();
            value.getClass();
            int i4 = i2 + 1;
            if (objArr2.length < i4) {
                objArr2 = Arrays.copyOf(objArr2, Wja3o2vx62.OooOOo(objArr2.length, i4));
            }
            objArr2[i2] = value;
            i2 = i4;
            i = i3;
        }
        return new ImmutableRangeMap<>(ImmutableList.asImmutableList(objArr, i), ImmutableList.asImmutableList(objArr2, i2));
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of() {
        return EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> toImmutableRangeMap(Function<? super T, Range<K>> function, Function<? super T, ? extends V> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        function.getClass();
        function2.getClass();
        return Collector.of(new OooOo00(0), new OooOo(function, function2, 0), new C5181OooOo0(4), new C5182OooOo0O(8), new Collector.Characteristics[0]);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C5260o000Ooo0) {
            return asMapOfRanges().equals(((C5260o000Ooo0) obj).asMapOfRanges());
        }
        return false;
    }

    public V get(K k) {
        int cWbN6pumKk = C4924OoooOoO.cWbN6pumKk(this.ranges, Range.lowerBoundFn(), Cut.belowValue(k), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        if (cWbN6pumKk != -1 && this.ranges.get(cWbN6pumKk).contains(k)) {
            return this.values.get(cWbN6pumKk);
        }
        return null;
    }

    public Map.Entry<Range<K>, V> getEntry(K k) {
        int cWbN6pumKk = C4924OoooOoO.cWbN6pumKk(this.ranges, Range.lowerBoundFn(), Cut.belowValue(k), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        if (cWbN6pumKk == -1) {
            return null;
        }
        Range range = this.ranges.get(cWbN6pumKk);
        if (range.contains(k)) {
            return new ImmutableEntry(range, this.values.get(cWbN6pumKk));
        }
        return null;
    }

    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Deprecated
    public final void put(Range<K> range, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(C5260o000Ooo0 o000ooo0) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putCoalescing(Range<K> range, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void remove(Range<K> range) {
        throw new UnsupportedOperationException();
    }

    public Range<K> span() {
        if (!this.ranges.isEmpty()) {
            ImmutableList<Range<K>> immutableList = this.ranges;
            return Range.create(this.ranges.get(0).lowerBound, immutableList.get(immutableList.size() - 1).upperBound);
        }
        throw new NoSuchElementException();
    }

    public String toString() {
        return asMapOfRanges().toString();
    }

    public Object writeReplace() {
        return new SerializedForm(asMapOfRanges());
    }

    public static <K extends Comparable<?>, V> ImmutableRangeMap<K, V> of(Range<K> range, V v) {
        return new ImmutableRangeMap<>(ImmutableList.of(range), ImmutableList.of(v));
    }

    public ImmutableMap<Range<K>, V> asDescendingMapOfRanges() {
        if (this.ranges.isEmpty()) {
            return ImmutableMap.of();
        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse()), this.values.reverse());
    }

    public ImmutableMap<Range<K>, V> asMapOfRanges() {
        if (this.ranges.isEmpty()) {
            return ImmutableMap.of();
        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering()), this.values);
    }

    public ImmutableRangeMap<K, V> subRangeMap(final Range<K> range) {
        range.getClass();
        if (range.isEmpty()) {
            return of();
        }
        if (this.ranges.isEmpty() || range.encloses(span())) {
            return this;
        }
        ImmutableList<Range<K>> immutableList = this.ranges;
        C5368OooO0o upperBoundFn = Range.upperBoundFn();
        Cut<C> cut = range.lowerBound;
        SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior = SortedLists$KeyPresentBehavior.FIRST_AFTER;
        SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior = SortedLists$KeyAbsentBehavior.NEXT_HIGHER;
        final int cWbN6pumKk = C4924OoooOoO.cWbN6pumKk(immutableList, upperBoundFn, cut, sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
        int cWbN6pumKk2 = C4924OoooOoO.cWbN6pumKk(this.ranges, Range.lowerBoundFn(), range.upperBound, SortedLists$KeyPresentBehavior.ANY_PRESENT, sortedLists$KeyAbsentBehavior);
        if (cWbN6pumKk >= cWbN6pumKk2) {
            return of();
        }
        final int i = cWbN6pumKk2 - cWbN6pumKk;
        final Range<K> range2 = range;
        return new ImmutableRangeMap<K, V>(this, new ImmutableList<Range<K>>() {
            public boolean isPartialView() {
                return true;
            }

            public int size() {
                return i;
            }

            public Object writeReplace() {
                return super.writeReplace();
            }

            public Range<K> get(int i) {
                C5505OooOOO0.OoooO0(i, i);
                if (i == 0 || i == i - 1) {
                    return ((Range) ImmutableRangeMap.this.ranges.get(i + cWbN6pumKk)).intersection(range);
                }
                return (Range) ImmutableRangeMap.this.ranges.get(i + cWbN6pumKk);
            }
        }, this.values.subList(cWbN6pumKk, cWbN6pumKk2)) {
            public /* bridge */ /* synthetic */ Map asDescendingMapOfRanges() {
                return ImmutableRangeMap.super.asDescendingMapOfRanges();
            }

            public /* bridge */ /* synthetic */ Map asMapOfRanges() {
                return ImmutableRangeMap.super.asMapOfRanges();
            }

            public Object writeReplace() {
                return ImmutableRangeMap.super.writeReplace();
            }

            public ImmutableRangeMap<K, V> subRangeMap(Range<K> range) {
                if (range2.isConnected(range)) {
                    return this.subRangeMap(range.intersection(range2));
                }
                return ImmutableRangeMap.of();
            }
        };
    }
}
