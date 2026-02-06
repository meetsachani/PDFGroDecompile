package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: com.google.common.collect.Oooo0oO  reason: case insensitive filesystem */
public final class C4914Oooo0oO {
    private final List<Map.Entry<Range<Comparable<?>>, Object>> entries = new ArrayList();

    public final ImmutableRangeMap HISPj7KHQ7() {
        Collections.sort(this.entries, Range.rangeLexOrdering().onKeys());
        int size = this.entries.size();
        C8275HISPj7KHQ7.OooO(size, "initialCapacity");
        Object[] objArr = new Object[size];
        int size2 = this.entries.size();
        C8275HISPj7KHQ7.OooO(size2, "initialCapacity");
        Object[] objArr2 = new Object[size2];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < this.entries.size()) {
            Range range = (Range) this.entries.get(i).getKey();
            if (i > 0) {
                Range range2 = (Range) this.entries.get(i - 1).getKey();
                if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                    throw new IllegalArgumentException("Overlapping ranges: range " + range2 + " overlaps with entry " + range);
                }
            }
            range.getClass();
            int i4 = i2 + 1;
            if (objArr.length < i4) {
                objArr = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i4));
            }
            objArr[i2] = range;
            Object value = this.entries.get(i).getValue();
            value.getClass();
            int i5 = i3 + 1;
            if (objArr2.length < i5) {
                objArr2 = Arrays.copyOf(objArr2, Wja3o2vx62.OooOOo(objArr2.length, i5));
            }
            objArr2[i3] = value;
            i++;
            i3 = i5;
            i2 = i4;
        }
        return new ImmutableRangeMap(ImmutableList.asImmutableList(objArr, i2), ImmutableList.asImmutableList(objArr2, i3));
    }

    public final void Wja3o2vx62(C4914Oooo0oO oooo0oO) {
        this.entries.addAll(oooo0oO.entries);
    }

    public final void eyd3OXAZgV(Range range, Object obj) {
        range.getClass();
        obj.getClass();
        C5505OooOOO0.Oooo0o0(range, "Range must not be empty, but was %s", !range.isEmpty());
        this.entries.add(new ImmutableEntry(range, obj));
    }
}
