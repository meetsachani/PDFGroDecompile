package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.util.Arrays;
import java.util.Comparator;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: com.google.common.collect.OoooO  reason: case insensitive filesystem */
public final class C4916OoooO extends C4912Oooo0o {
    private final Comparator<Object> comparator;
    private int[] counts = new int[4];
    public Object[] eyd3OXAZgV = new Object[4];
    private boolean forceCopyElements;
    private int length;

    public C4916OoooO(Comparator comparator2) {
        this.Wja3o2vx62 = false;
        this.HISPj7KHQ7 = null;
        comparator2.getClass();
        this.comparator = comparator2;
    }

    public final Wja3o2vx62 OooO00o(Object obj) {
        Oooooo(1, obj);
        return this;
    }

    public final C4912Oooo0o Ooooo0o(Object obj) {
        Oooooo(1, obj);
        return this;
    }

    public final C4912Oooo0o OooooO0(Object[] objArr) {
        for (Object Oooooo : objArr) {
            Oooooo(1, Oooooo);
        }
        return this;
    }

    public final /* bridge */ /* synthetic */ C4912Oooo0o OooooOO(int i, Object obj) {
        Oooooo(i, obj);
        return this;
    }

    public final void Oooooo(int i, Object obj) {
        obj.getClass();
        C8275HISPj7KHQ7.OooO(i, "occurrences");
        if (i != 0) {
            int i2 = this.length;
            Object[] objArr = this.eyd3OXAZgV;
            if (i2 == objArr.length) {
                Ooooooo(true);
            } else if (this.forceCopyElements) {
                this.eyd3OXAZgV = Arrays.copyOf(objArr, objArr.length);
            }
            this.forceCopyElements = false;
            Object[] objArr2 = this.eyd3OXAZgV;
            int i3 = this.length;
            objArr2[i3] = obj;
            this.counts[i3] = i;
            this.length = i3 + 1;
        }
    }

    public final void Oooooo0(Iterable iterable) {
        if (iterable instanceof o000OOO) {
            for (C5250o000OO0o o000oo0o : ((o000OOO) iterable).entrySet()) {
                Oooooo(o000oo0o.getCount(), o000oo0o.getElement());
            }
            return;
        }
        for (Object Oooooo : iterable) {
            Oooooo(1, Oooooo);
        }
    }

    /* renamed from: OoooooO */
    public final ImmutableSortedMultiset OooooOo() {
        int i;
        Ooooooo(false);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.counts;
            int i4 = iArr[i2];
            if (i4 > 0) {
                Object[] objArr = this.eyd3OXAZgV;
                objArr[i3] = objArr[i2];
                iArr[i3] = i4;
                i3++;
            }
            i2++;
        }
        Arrays.fill(this.eyd3OXAZgV, i3, i, (Object) null);
        Arrays.fill(this.counts, i3, this.length, 0);
        this.length = i3;
        if (i3 == 0) {
            return ImmutableSortedMultiset.emptyMultiset(this.comparator);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.construct(this.comparator, i3, this.eyd3OXAZgV);
        long[] jArr = new long[(this.length + 1)];
        int i5 = 0;
        while (i5 < this.length) {
            int i6 = i5 + 1;
            jArr[i6] = jArr[i5] + ((long) this.counts[i5]);
            i5 = i6;
        }
        this.forceCopyElements = true;
        return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.length);
    }

    public final void Ooooooo(boolean z) {
        int i = this.length;
        if (i != 0) {
            Object[] copyOf = Arrays.copyOf(this.eyd3OXAZgV, i);
            Arrays.sort(copyOf, this.comparator);
            int i2 = 1;
            for (int i3 = 1; i3 < copyOf.length; i3++) {
                if (this.comparator.compare(copyOf[i2 - 1], copyOf[i3]) < 0) {
                    copyOf[i2] = copyOf[i3];
                    i2++;
                }
            }
            Arrays.fill(copyOf, i2, this.length, (Object) null);
            if (z) {
                int i4 = i2 * 4;
                int i5 = this.length;
                if (i4 > i5 * 3) {
                    copyOf = Arrays.copyOf(copyOf, HISPj7KHQ7.DxDJysLV5r(((long) i5) + ((long) ((i5 / 2) + 1))));
                }
            }
            int[] iArr = new int[copyOf.length];
            for (int i6 = 0; i6 < this.length; i6++) {
                int binarySearch = Arrays.binarySearch(copyOf, 0, i2, this.eyd3OXAZgV[i6], this.comparator);
                int i7 = this.counts[i6];
                if (i7 >= 0) {
                    iArr[binarySearch] = iArr[binarySearch] + i7;
                } else {
                    iArr[binarySearch] = ~i7;
                }
            }
            this.eyd3OXAZgV = copyOf;
            this.counts = iArr;
            this.length = i2;
        }
    }
}
