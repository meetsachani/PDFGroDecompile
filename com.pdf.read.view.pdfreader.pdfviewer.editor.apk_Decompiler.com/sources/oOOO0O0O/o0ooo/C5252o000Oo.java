package oOOO0O0O.o0Ooo;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0Ooo.o000Oo  reason: case insensitive filesystem */
public final class C5252o000Oo extends C5255o000Oo0o {
    private static final int ENDPOINT = -2;
    public transient long[] R7N8DF4OVS;
    private transient int firstEntry;
    private transient int lastEntry;

    public final void HISPj7KHQ7() {
        super.HISPj7KHQ7();
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    public final int OooO00o(int i) {
        int i2 = (int) this.R7N8DF4OVS[i];
        if (i2 == -2) {
            return -1;
        }
        return i2;
    }

    public final int OooO0O0(int i, int i2) {
        return i == this.eyd3OXAZgV ? i2 : i;
    }

    public final void OooO0o(int i) {
        super.OooO0o(i);
        long[] jArr = this.R7N8DF4OVS;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        this.R7N8DF4OVS = copyOf;
        Arrays.fill(copyOf, length, i, -1);
    }

    public final void OooO0oo(int i, int i2) {
        if (i == -2) {
            this.firstEntry = i2;
        } else {
            long[] jArr = this.R7N8DF4OVS;
            jArr[i] = (jArr[i] & -4294967296L) | (((long) i2) & 4294967295L);
        }
        if (i2 == -2) {
            this.lastEntry = i;
            return;
        }
        long[] jArr2 = this.R7N8DF4OVS;
        jArr2[i2] = (4294967295L & jArr2[i2]) | (((long) i) << 32);
    }

    public final void OyIbF7L6XB(int i) {
        int i2 = this.eyd3OXAZgV - 1;
        long j = this.R7N8DF4OVS[i];
        OooO0oo((int) (j >>> 32), (int) j);
        if (i < i2) {
            OooO0oo((int) (this.R7N8DF4OVS[i2] >>> 32), i);
            OooO0oo(i, (int) this.R7N8DF4OVS[i2]);
        }
        super.OyIbF7L6XB(i);
    }

    public final void SJowARcXwM(int i, Object obj, int i2, int i3) {
        super.SJowARcXwM(i, obj, i2, i3);
        OooO0oo(this.lastEntry, i);
        OooO0oo(i, -2);
    }

    public final void cWbN6pumKk(int i) {
        super.cWbN6pumKk(i);
        this.firstEntry = -2;
        this.lastEntry = -2;
        long[] jArr = new long[i];
        this.R7N8DF4OVS = jArr;
        Arrays.fill(jArr, -1);
    }

    public final int eyd3OXAZgV() {
        int i = this.firstEntry;
        if (i == -2) {
            return -1;
        }
        return i;
    }
}
