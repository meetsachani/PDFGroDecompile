package oOOO0O0O.o0OoooOO;

import com.google.common.primitives.ImmutableIntArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0OoooOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5477BsUTWEAMAI {
    private int[] array;
    private int count = 0;

    public C5477BsUTWEAMAI(int i) {
        this.array = new int[i];
    }

    public final void HISPj7KHQ7(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection<Integer> collection = (Collection) iterable;
            eyd3OXAZgV(collection.size());
            for (Integer intValue : collection) {
                int[] iArr = this.array;
                int i = this.count;
                this.count = i + 1;
                iArr[i] = intValue.intValue();
            }
            return;
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            int intValue2 = ((Integer) it2.next()).intValue();
            eyd3OXAZgV(1);
            int[] iArr2 = this.array;
            int i2 = this.count;
            iArr2[i2] = intValue2;
            this.count = i2 + 1;
        }
    }

    public final ImmutableIntArray Wja3o2vx62() {
        return this.count == 0 ? ImmutableIntArray.EMPTY : new ImmutableIntArray(this.array, 0, this.count);
    }

    public final void eyd3OXAZgV(int i) {
        int i2 = this.count + i;
        int[] iArr = this.array;
        if (i2 > iArr.length) {
            int length = iArr.length;
            if (i2 >= 0) {
                int i3 = length + (length >> 1) + 1;
                if (i3 < i2) {
                    i3 = Integer.highestOneBit(i2 - 1) << 1;
                }
                if (i3 < 0) {
                    i3 = Integer.MAX_VALUE;
                }
                this.array = Arrays.copyOf(iArr, i3);
                return;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }
}
