package oOOO0O0O.o00O00O;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00O.OooOo0  reason: case insensitive filesystem */
public final class C1917OooOo0 {
    private static final int INITIAL_BUFFER_SIZE = 10;
    private int first;
    private int size;
    private long[] timestamps = new long[10];
    private Object[] values = new Object[10];

    public final synchronized Object BsUTWEAMAI(long j) {
        Object obj;
        obj = null;
        while (true) {
            if (this.size <= 0) {
                break;
            } else if (j - this.timestamps[this.first] < 0) {
                break;
            } else {
                obj = R7N8DF4OVS();
            }
        }
        return obj;
    }

    public final synchronized Object DxDJysLV5r() {
        return this.size == 0 ? null : R7N8DF4OVS();
    }

    public final synchronized void HISPj7KHQ7(long j, Object obj) {
        int i = this.size;
        if (i > 0) {
            if (j <= this.timestamps[((this.first + i) - 1) % this.values.length]) {
                Wja3o2vx62();
            }
        }
        eyd3OXAZgV();
        int i2 = this.first;
        int i3 = this.size;
        Object[] objArr = this.values;
        int length = (i2 + i3) % objArr.length;
        this.timestamps[length] = j;
        objArr[length] = obj;
        this.size = i3 + 1;
    }

    public final Object R7N8DF4OVS() {
        C8253OooO0Oo.OooOOO0(this.size > 0);
        Object[] objArr = this.values;
        int i = this.first;
        Object obj = objArr[i];
        objArr[i] = null;
        this.first = (i + 1) % objArr.length;
        this.size--;
        return obj;
    }

    public final synchronized void Wja3o2vx62() {
        this.first = 0;
        this.size = 0;
        Arrays.fill(this.values, (Object) null);
    }

    public final synchronized int cWbN6pumKk() {
        return this.size;
    }

    public final void eyd3OXAZgV() {
        int length = this.values.length;
        if (this.size >= length) {
            int i = length * 2;
            long[] jArr = new long[i];
            Object[] objArr = new Object[i];
            int i2 = this.first;
            int i3 = length - i2;
            System.arraycopy(this.timestamps, i2, jArr, 0, i3);
            System.arraycopy(this.values, this.first, objArr, 0, i3);
            int i4 = this.first;
            if (i4 > 0) {
                System.arraycopy(this.timestamps, 0, jArr, i3, i4);
                System.arraycopy(this.values, 0, objArr, i3, this.first);
            }
            this.timestamps = jArr;
            this.values = objArr;
            this.first = 0;
        }
    }
}
