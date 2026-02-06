package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collector;
import oOOO0O0O.o0Ooo.C5172OooO0Oo;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.C5203OoooO0O;
import oOOO0O0O.o0Ooo.C5261o000OooO;
import oOOO0O0O.o0Ooo.C5293o0ooOO0;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class ImmutableRangeSet<C extends Comparable> extends C5172OooO0Oo implements Serializable {
    private static final ImmutableRangeSet<Comparable<?>> ALL = new ImmutableRangeSet<>(ImmutableList.of(Range.all()));
    private static final ImmutableRangeSet<Comparable<?>> EMPTY = new ImmutableRangeSet<>(ImmutableList.of());
    private transient ImmutableRangeSet<C> complement;
    /* access modifiers changed from: private */
    public final transient ImmutableList<Range<C>> ranges;

    public final class AsSet extends ImmutableSortedSet<C> {
        /* access modifiers changed from: private */
        public final C4901OooOoO0 domain;
        private transient Integer size;

        public AsSet(C4901OooOoO0 oooOoO0) {
            super(o0Oo0oo.natural());
            this.domain = oooOoO0;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        public ImmutableSortedSet<C> createDescendingSet() {
            return new DescendingImmutableSortedSet(this);
        }

        public int indexOf(Object obj) {
            if (!contains(obj)) {
                return -1;
            }
            Objects.requireNonNull(obj);
            Comparable comparable = (Comparable) obj;
            oOO00O it2 = ImmutableRangeSet.this.ranges.iterator();
            long j = 0;
            while (it2.hasNext()) {
                Range range = (Range) it2.next();
                if (range.contains(comparable)) {
                    return HISPj7KHQ7.DxDJysLV5r(j + ((long) ContiguousSet.create(range, this.domain).indexOf(comparable)));
                }
                j += (long) ContiguousSet.create(range, this.domain).size();
            }
            throw new AssertionError("impossible");
        }

        public boolean isPartialView() {
            return ImmutableRangeSet.this.ranges.isPartialView();
        }

        public int size() {
            Integer num = this.size;
            if (num == null) {
                oOO00O it2 = ImmutableRangeSet.this.ranges.iterator();
                long j = 0;
                while (it2.hasNext()) {
                    j += (long) ContiguousSet.create((Range) it2.next(), this.domain).size();
                    if (j >= 2147483647L) {
                        break;
                    }
                }
                num = Integer.valueOf(HISPj7KHQ7.DxDJysLV5r(j));
                this.size = num;
            }
            return num.intValue();
        }

        public ImmutableSortedSet<C> subSet(Range<C> range) {
            return ImmutableRangeSet.this.subRangeSet(range).asSet(this.domain);
        }

        public String toString() {
            return ImmutableRangeSet.this.ranges.toString();
        }

        public Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.ranges, this.domain);
        }

        public oOO00O descendingIterator() {
            return new C4907Oooo(this);
        }

        public ImmutableSortedSet<C> headSetImpl(C c, boolean z) {
            return subSet(Range.upTo(c, BoundType.forBoolean(z)));
        }

        public oOO00O iterator() {
            return new C4915Oooo0oo(this);
        }

        public ImmutableSortedSet<C> subSetImpl(C c, boolean z, C c2, boolean z2) {
            if (z || z2 || Range.compareOrThrow(c, c2) != 0) {
                return subSet(Range.range(c, BoundType.forBoolean(z), c2, BoundType.forBoolean(z2)));
            }
            return ImmutableSortedSet.of();
        }

        public ImmutableSortedSet<C> tailSetImpl(C c, boolean z) {
            return subSet(Range.downTo(c, BoundType.forBoolean(z)));
        }
    }

    public static class AsSetSerializedForm<C extends Comparable> implements Serializable {
        private final C4901OooOoO0 domain;
        private final ImmutableList<Range<C>> ranges;

        public AsSetSerializedForm(ImmutableList<Range<C>> immutableList, C4901OooOoO0 oooOoO0) {
            this.ranges = immutableList;
            this.domain = oooOoO0;
        }

        public Object readResolve() {
            return new ImmutableRangeSet(this.ranges).asSet(this.domain);
        }
    }

    public final class ComplementRanges extends ImmutableList<Range<C>> {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        public ComplementRanges() {
            boolean hasLowerBound = ((Range) ImmutableRangeSet.this.ranges.get(0)).hasLowerBound();
            this.positiveBoundedBelow = hasLowerBound;
            boolean hasUpperBound = ((Range) C9591OooOO0o.OooOOOo(ImmutableRangeSet.this.ranges)).hasUpperBound();
            this.positiveBoundedAbove = hasUpperBound;
            int size2 = ImmutableRangeSet.this.ranges.size();
            size2 = !hasLowerBound ? size2 - 1 : size2;
            this.size = hasUpperBound ? size2 + 1 : size2;
        }

        public boolean isPartialView() {
            return true;
        }

        public int size() {
            return this.size;
        }

        public Object writeReplace() {
            return super.writeReplace();
        }

        public Range<C> get(int i) {
            Cut<C> cut;
            Cut<C> cut2;
            C5505OooOOO0.OoooO0(i, this.size);
            if (this.positiveBoundedBelow) {
                cut = i == 0 ? Cut.belowAll() : ((Range) ImmutableRangeSet.this.ranges.get(i - 1)).upperBound;
            } else {
                cut = ((Range) ImmutableRangeSet.this.ranges.get(i)).upperBound;
            }
            if (!this.positiveBoundedAbove || i != this.size - 1) {
                cut2 = ((Range) ImmutableRangeSet.this.ranges.get(i + (this.positiveBoundedBelow ^ true ? 1 : 0))).lowerBound;
            } else {
                cut2 = Cut.aboveAll();
            }
            return Range.create(cut, cut2);
        }
    }

    public static final class SerializedForm<C extends Comparable> implements Serializable {
        private final ImmutableList<Range<C>> ranges;

        public SerializedForm(ImmutableList<Range<C>> immutableList) {
            this.ranges = immutableList;
        }

        public Object readResolve() {
            return this.ranges.isEmpty() ? ImmutableRangeSet.of() : this.ranges.equals(ImmutableList.of(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(this.ranges);
        }
    }

    public ImmutableRangeSet(ImmutableList<Range<C>> immutableList) {
        this.ranges = immutableList;
    }

    public static <C extends Comparable> ImmutableRangeSet<C> all() {
        return ALL;
    }

    public static <C extends Comparable<?>> C5293o0ooOO0 builder() {
        return new C5293o0ooOO0();
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> copyOf(Iterable<Range<C>> iterable) {
        C5293o0ooOO0 o0oooo0 = new C5293o0ooOO0();
        for (Range<C> HISPj7KHQ7 : iterable) {
            o0oooo0.HISPj7KHQ7(HISPj7KHQ7);
        }
        return o0oooo0.Wja3o2vx62();
    }

    private ImmutableList<Range<C>> intersectRanges(final Range<C> range) {
        if (this.ranges.isEmpty() || range.isEmpty()) {
            return ImmutableList.of();
        }
        if (range.encloses(span())) {
            return this.ranges;
        }
        final int cWbN6pumKk = range.hasLowerBound() ? C4924OoooOoO.cWbN6pumKk(this.ranges, Range.upperBoundFn(), range.lowerBound, SortedLists$KeyPresentBehavior.FIRST_AFTER, SortedLists$KeyAbsentBehavior.NEXT_HIGHER) : 0;
        final int cWbN6pumKk2 = (range.hasUpperBound() ? C4924OoooOoO.cWbN6pumKk(this.ranges, Range.lowerBoundFn(), range.upperBound, SortedLists$KeyPresentBehavior.FIRST_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_HIGHER) : this.ranges.size()) - cWbN6pumKk;
        return cWbN6pumKk2 == 0 ? ImmutableList.of() : new ImmutableList<Range<C>>() {
            public boolean isPartialView() {
                return true;
            }

            public int size() {
                return cWbN6pumKk2;
            }

            public Object writeReplace() {
                return super.writeReplace();
            }

            public Range<C> get(int i) {
                C5505OooOOO0.OoooO0(i, cWbN6pumKk2);
                if (i == 0 || i == cWbN6pumKk2 - 1) {
                    return ((Range) ImmutableRangeSet.this.ranges.get(i + cWbN6pumKk)).intersection(range);
                }
                return (Range) ImmutableRangeSet.this.ranges.get(i + cWbN6pumKk);
            }
        };
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of() {
        return EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> toImmutableRangeSet() {
        return C5189OooOooO.eyd3OXAZgV();
    }

    public static <C extends Comparable<?>> ImmutableRangeSet<C> unionOf(Iterable<Range<C>> iterable) {
        return copyOf((C5261o000OooO) TreeRangeSet.create(iterable));
    }

    @Deprecated
    public void add(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public void addAll(C5261o000OooO o000oooo) {
        throw new UnsupportedOperationException();
    }

    public ImmutableSortedSet<C> asSet(C4901OooOoO0 oooOoO0) {
        oooOoO0.getClass();
        if (isEmpty()) {
            return ImmutableSortedSet.of();
        }
        Range canonical = span().canonical(oooOoO0);
        if (canonical.hasLowerBound()) {
            if (!canonical.hasUpperBound()) {
                try {
                    oooOoO0.maxValue();
                } catch (NoSuchElementException unused) {
                    throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
                }
            }
            return new AsSet(oooOoO0);
        }
        throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
    }

    public void clear() {
        remove(Range.all());
    }

    public boolean contains(Comparable comparable) {
        return rangeContaining(comparable) != null;
    }

    public ImmutableRangeSet<C> difference(C5261o000OooO o000oooo) {
        TreeRangeSet create = TreeRangeSet.create((C5261o000OooO) this);
        create.removeAll(o000oooo);
        return copyOf((C5261o000OooO) create);
    }

    public boolean encloses(Range<C> range) {
        int SJowARcXwM = C4924OoooOoO.SJowARcXwM(this.ranges, Range.lowerBoundFn(), range.lowerBound, o0Oo0oo.natural(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        return SJowARcXwM != -1 && this.ranges.get(SJowARcXwM).encloses(range);
    }

    public boolean enclosesAll(C5261o000OooO o000oooo) {
        return enclosesAll((Iterable) o000oooo.asRanges());
    }

    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public ImmutableRangeSet<C> intersection(C5261o000OooO o000oooo) {
        TreeRangeSet create = TreeRangeSet.create((C5261o000OooO) this);
        create.removeAll(o000oooo.complement());
        return copyOf((C5261o000OooO) create);
    }

    public boolean intersects(Range<C> range) {
        int SJowARcXwM = C4924OoooOoO.SJowARcXwM(this.ranges, Range.lowerBoundFn(), range.lowerBound, o0Oo0oo.natural(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_HIGHER);
        if (SJowARcXwM < this.ranges.size() && this.ranges.get(SJowARcXwM).isConnected(range) && !this.ranges.get(SJowARcXwM).intersection(range).isEmpty()) {
            return true;
        }
        if (SJowARcXwM > 0) {
            int i = SJowARcXwM - 1;
            return this.ranges.get(i).isConnected(range) && !this.ranges.get(i).intersection(range).isEmpty();
        }
    }

    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    public boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    public Range<C> rangeContaining(C c) {
        int SJowARcXwM = C4924OoooOoO.SJowARcXwM(this.ranges, Range.lowerBoundFn(), Cut.belowValue(c), o0Oo0oo.natural(), SortedLists$KeyPresentBehavior.ANY_PRESENT, SortedLists$KeyAbsentBehavior.NEXT_LOWER);
        if (SJowARcXwM == -1) {
            return null;
        }
        Range<C> range = this.ranges.get(SJowARcXwM);
        if (range.contains(c)) {
            return range;
        }
        return null;
    }

    @Deprecated
    public void remove(Range<C> range) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public void removeAll(C5261o000OooO o000oooo) {
        throw new UnsupportedOperationException();
    }

    public Range<C> span() {
        if (!this.ranges.isEmpty()) {
            Cut<C> cut = this.ranges.get(0).lowerBound;
            ImmutableList<Range<C>> immutableList = this.ranges;
            return Range.create(cut, immutableList.get(immutableList.size() - 1).upperBound);
        }
        throw new NoSuchElementException();
    }

    public ImmutableRangeSet<C> union(C5261o000OooO o000oooo) {
        Iterable[] iterableArr = {asRanges(), o000oooo.asRanges()};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return unionOf(new C5203OoooO0O(iterableArr));
    }

    public Object writeReplace() {
        return new SerializedForm(this.ranges);
    }

    public static <C extends Comparable> ImmutableRangeSet<C> of(Range<C> range) {
        range.getClass();
        if (range.isEmpty()) {
            return of();
        }
        if (range.equals(Range.all())) {
            return all();
        }
        return new ImmutableRangeSet<>(ImmutableList.of(range));
    }

    @Deprecated
    public void addAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    public ImmutableSet<Range<C>> asDescendingSetOfRanges() {
        if (this.ranges.isEmpty()) {
            return ImmutableSet.of();
        }
        return new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse());
    }

    public ImmutableSet<Range<C>> asRanges() {
        if (this.ranges.isEmpty()) {
            return ImmutableSet.of();
        }
        return new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering());
    }

    public ImmutableRangeSet<C> complement() {
        ImmutableRangeSet<C> immutableRangeSet = this.complement;
        if (immutableRangeSet != null) {
            return immutableRangeSet;
        }
        if (this.ranges.isEmpty()) {
            ImmutableRangeSet<C> all = all();
            this.complement = all;
            return all;
        } else if (this.ranges.size() != 1 || !this.ranges.get(0).equals(Range.all())) {
            ImmutableRangeSet<C> immutableRangeSet2 = new ImmutableRangeSet<>(new ComplementRanges(), this);
            this.complement = immutableRangeSet2;
            return immutableRangeSet2;
        } else {
            ImmutableRangeSet<C> of = of();
            this.complement = of;
            return of;
        }
    }

    public boolean enclosesAll(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            if (!encloses((Range) it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public void removeAll(Iterable<Range<C>> iterable) {
        throw new UnsupportedOperationException();
    }

    public ImmutableRangeSet<C> subRangeSet(Range<C> range) {
        if (!isEmpty()) {
            Range span = span();
            if (range.encloses(span)) {
                return this;
            }
            if (range.isConnected(span)) {
                return new ImmutableRangeSet<>(intersectRanges(range));
            }
        }
        return of();
    }

    private ImmutableRangeSet(ImmutableList<Range<C>> immutableList, ImmutableRangeSet<C> immutableRangeSet) {
        this.ranges = immutableList;
        this.complement = immutableRangeSet;
    }

    public static <C extends Comparable> ImmutableRangeSet<C> copyOf(C5261o000OooO o000oooo) {
        o000oooo.getClass();
        if (o000oooo.isEmpty()) {
            return of();
        }
        if (o000oooo.encloses(Range.all())) {
            return all();
        }
        if (o000oooo instanceof ImmutableRangeSet) {
            ImmutableRangeSet<C> immutableRangeSet = (ImmutableRangeSet) o000oooo;
            if (!immutableRangeSet.isPartialView()) {
                return immutableRangeSet;
            }
        }
        return new ImmutableRangeSet<>(ImmutableList.copyOf(o000oooo.asRanges()));
    }
}
