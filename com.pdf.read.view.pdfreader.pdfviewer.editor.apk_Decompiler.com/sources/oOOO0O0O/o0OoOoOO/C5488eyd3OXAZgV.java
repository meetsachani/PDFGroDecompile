package oOOO0O0O.o0OoooOO;

import com.google.common.primitives.ImmutableDoubleArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0OoooOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5488eyd3OXAZgV {
    private double[] array;
    private int count = 0;

    public C5488eyd3OXAZgV(int i) {
        this.array = new double[i];
    }

    public final void HISPj7KHQ7(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection<Double> collection = (Collection) iterable;
            eyd3OXAZgV(collection.size());
            for (Double doubleValue : collection) {
                double[] dArr = this.array;
                int i = this.count;
                this.count = i + 1;
                dArr[i] = doubleValue.doubleValue();
            }
            return;
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            double doubleValue2 = ((Double) it2.next()).doubleValue();
            eyd3OXAZgV(1);
            double[] dArr2 = this.array;
            int i2 = this.count;
            dArr2[i2] = doubleValue2;
            this.count = i2 + 1;
        }
    }

    public final ImmutableDoubleArray Wja3o2vx62() {
        return this.count == 0 ? ImmutableDoubleArray.EMPTY : new ImmutableDoubleArray(this.array, 0, this.count);
    }

    public final void eyd3OXAZgV(int i) {
        int i2 = this.count + i;
        double[] dArr = this.array;
        if (i2 > dArr.length) {
            int length = dArr.length;
            if (i2 >= 0) {
                int i3 = length + (length >> 1) + 1;
                if (i3 < i2) {
                    i3 = Integer.highestOneBit(i2 - 1) << 1;
                }
                if (i3 < 0) {
                    i3 = Integer.MAX_VALUE;
                }
                this.array = Arrays.copyOf(dArr, i3);
                return;
            }
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
    }
}
