package oOOO0O0O.o0OoooOO;

import com.google.common.primitives.ImmutableLongArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0OoooOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5487cWbN6pumKk {
    private long[] array;
    private int count = 0;

    public C5487cWbN6pumKk(int i) {
        this.array = new long[i];
    }

    public final void DxDJysLV5r(int i) {
        int i2 = this.count + i;
        long[] jArr = this.array;
        if (i2 > jArr.length) {
            int length = jArr.length;
            if (i2 >= 0) {
                int i3 = length + (length >> 1) + 1;
                if (i3 < i2) {
                    i3 = Integer.highestOneBit(i2 - 1) << 1;
                }
                if (i3 < 0) {
                    i3 = Integer.MAX_VALUE;
                }
                this.array = Arrays.copyOf(jArr, i3);
                return;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }

    public final void HISPj7KHQ7(long j) {
        DxDJysLV5r(1);
        long[] jArr = this.array;
        int i = this.count;
        jArr[i] = j;
        this.count = i + 1;
    }

    public final void Wja3o2vx62(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection<Long> collection = (Collection) iterable;
            DxDJysLV5r(collection.size());
            for (Long longValue : collection) {
                long[] jArr = this.array;
                int i = this.count;
                this.count = i + 1;
                jArr[i] = longValue.longValue();
            }
            return;
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7(((Long) it2.next()).longValue());
        }
    }

    public final ImmutableLongArray eyd3OXAZgV() {
        return this.count == 0 ? ImmutableLongArray.EMPTY : new ImmutableLongArray(this.array, 0, this.count);
    }
}
