package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;

final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    private final transient int[] counts;
    private final transient long[] cumulativeCounts;
    private final transient RegularImmutableSortedSet<E> elementSet;
    private final transient int length;
    private final transient int offset;

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet<E> regularImmutableSortedSet, int[] iArr, long[] jArr, int i, int i2) {
        this.elementSet = regularImmutableSortedSet;
        this.counts = iArr;
        this.cumulativeCounts = jArr;
        this.offset = i;
        this.length = i2;
    }

    public int count(Object obj) {
        int indexOf = this.elementSet.indexOf(obj);
        if (indexOf == -1) {
            return 0;
        }
        return this.counts[indexOf + this.offset];
    }

    public ImmutableSortedSet<E> elementSet() {
        return this.elementSet;
    }

    public C9836o0000ooO firstEntry() {
        return getEntry(0);
    }

    public C9836o0000ooO getEntry(int i) {
        return C7001Ooooo00.eyd3OXAZgV(this.counts[this.offset + i], this.elementSet.asList().get(i));
    }

    public ImmutableSortedMultiset<E> getSubMultiset(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, this.length);
        return i == i2 ? ImmutableSortedMultiset.emptyMultiset(comparator()) : (i == 0 && i2 == this.length) ? this : new RegularImmutableSortedMultiset((RegularImmutableSortedSet) this.elementSet.getSubSet(i, i2), this.counts, this.cumulativeCounts, this.offset + i, i2 - i);
    }

    public ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.elementSet;
        boundType.getClass();
        return getSubMultiset(0, regularImmutableSortedSet.headIndex(e, boundType == BoundType.CLOSED));
    }

    public boolean isPartialView() {
        return this.offset > 0 || this.length < this.counts.length;
    }

    public C9836o0000ooO lastEntry() {
        return getEntry(this.length - 1);
    }

    public int size() {
        long[] jArr = this.cumulativeCounts;
        int i = this.offset;
        return C7318Wja3o2vx62.HISPj7KHQ7(jArr[this.length + i] - jArr[i]);
    }

    public ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.elementSet;
        boundType.getClass();
        return getSubMultiset(regularImmutableSortedSet.tailIndex(e, boundType == BoundType.CLOSED), this.length);
    }
}
