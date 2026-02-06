package oOOO0O0O.o0Oooo0o;

import com.google.common.hash.R7N8DF4OVS;
import com.google.common.primitives.HISPj7KHQ7;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import oOOO0O0O.o0OoooO.C5467OooO0O0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Oooo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5445BsUTWEAMAI {
    private static final int LONG_ADDRESSABLE_BITS = 6;
    public final AtomicLongArray HISPj7KHQ7;
    private final C5451OooO0OO bitCount;

    public C5445BsUTWEAMAI(long j) {
        C5505OooOOO0.Oooo0oO(j > 0, "data length is zero!");
        this.HISPj7KHQ7 = new AtomicLongArray(HISPj7KHQ7.Wja3o2vx62(C5467OooO0O0.eyd3OXAZgV(j, 64, RoundingMode.CEILING)));
        this.bitCount = R7N8DF4OVS.HISPj7KHQ7();
    }

    public static long[] R7N8DF4OVS(AtomicLongArray atomicLongArray) {
        int length = atomicLongArray.length();
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = atomicLongArray.get(i);
        }
        return jArr;
    }

    public final boolean BsUTWEAMAI(long j) {
        long j2;
        long j3;
        if (eyd3OXAZgV(j)) {
            return false;
        }
        int i = (int) (j >>> 6);
        long j4 = 1 << ((int) j);
        do {
            j2 = this.HISPj7KHQ7.get(i);
            j3 = j2 | j4;
            if (j2 == j3) {
                return false;
            }
        } while (!this.HISPj7KHQ7.compareAndSet(i, j2, j3));
        this.bitCount.increment();
        return true;
    }

    public final void DxDJysLV5r(int i, long j) {
        long j2;
        long j3;
        do {
            j2 = this.HISPj7KHQ7.get(i);
            j3 = j2 | j;
            if (j2 == j3) {
                return;
            }
        } while (!this.HISPj7KHQ7.compareAndSet(i, j2, j3));
        this.bitCount.add((long) (Long.bitCount(j3) - Long.bitCount(j2)));
    }

    public final long HISPj7KHQ7() {
        return this.bitCount.sum();
    }

    public final long Wja3o2vx62() {
        return ((long) this.HISPj7KHQ7.length()) * 64;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5445BsUTWEAMAI) {
            return Arrays.equals(R7N8DF4OVS(this.HISPj7KHQ7), R7N8DF4OVS(((C5445BsUTWEAMAI) obj).HISPj7KHQ7));
        }
        return false;
    }

    public final boolean eyd3OXAZgV(long j) {
        return ((1 << ((int) j)) & this.HISPj7KHQ7.get((int) (j >>> 6))) != 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(R7N8DF4OVS(this.HISPj7KHQ7));
    }

    public C5445BsUTWEAMAI(long[] jArr) {
        C5505OooOOO0.Oooo0oO(jArr.length > 0, "data length is zero!");
        this.HISPj7KHQ7 = new AtomicLongArray(jArr);
        this.bitCount = R7N8DF4OVS.HISPj7KHQ7();
        long j = 0;
        for (long bitCount2 : jArr) {
            j += (long) Long.bitCount(bitCount2);
        }
        this.bitCount.add(j);
    }
}
