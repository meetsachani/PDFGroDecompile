package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.Range;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0Ooo.o0ooOO0  reason: case insensitive filesystem */
public final class C5293o0ooOO0 {
    private final List<Range<Comparable<?>>> ranges = new ArrayList();

    public final void HISPj7KHQ7(Range range) {
        C5505OooOOO0.Oooo0o0(range, "range must not be empty, but was %s", !range.isEmpty());
        this.ranges.add(range);
    }

    public final ImmutableRangeSet Wja3o2vx62() {
        int size = this.ranges.size();
        C8275HISPj7KHQ7.OooO(size, "initialCapacity");
        Object[] objArr = new Object[size];
        Collections.sort(this.ranges, Range.rangeLexOrdering());
        o00000O0 Oooo0o = C6887OooO0oo.Oooo0o(this.ranges.iterator());
        int i = 0;
        while (Oooo0o.hasNext()) {
            Range range = (Range) Oooo0o.next();
            while (Oooo0o.hasNext()) {
                Range range2 = (Range) Oooo0o.HISPj7KHQ7();
                if (!range.isConnected(range2)) {
                    break;
                }
                C5505OooOOO0.OoooO00(range.intersection(range2).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", range, range2);
                range = range.span((Range) Oooo0o.next());
            }
            range.getClass();
            int i2 = i + 1;
            if (objArr.length < i2) {
                objArr = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i2));
            }
            objArr[i] = range;
            i = i2;
        }
        ImmutableList asImmutableList = ImmutableList.asImmutableList(objArr, i);
        return asImmutableList.isEmpty() ? ImmutableRangeSet.of() : (asImmutableList.size() != 1 || !((Range) C9591OooOO0o.OooOo00(asImmutableList)).equals(Range.all())) ? new ImmutableRangeSet(asImmutableList) : ImmutableRangeSet.all();
    }

    public final void eyd3OXAZgV(C5293o0ooOO0 o0oooo0) {
        for (Range HISPj7KHQ7 : o0oooo0.ranges) {
            HISPj7KHQ7(HISPj7KHQ7);
        }
    }
}
