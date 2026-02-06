package oOOO0O0O.o0Ooo0oo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo0oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C5432SJowARcXwM {
    private final long evictionCount;
    private final long hitCount;
    private final long loadExceptionCount;
    private final long loadSuccessCount;
    private final long missCount;
    private final long totalLoadTime;

    public C5432SJowARcXwM(long j, long j2, long j3, long j4, long j5, long j6) {
        long j7 = j;
        long j8 = j2;
        long j9 = j3;
        long j10 = j4;
        long j11 = j5;
        long j12 = j6;
        boolean z = false;
        C5505OooOOO0.Oooo0o(j7 >= 0);
        C5505OooOOO0.Oooo0o(j8 >= 0);
        C5505OooOOO0.Oooo0o(j9 >= 0);
        C5505OooOOO0.Oooo0o(j10 >= 0);
        C5505OooOOO0.Oooo0o(j11 >= 0);
        C5505OooOOO0.Oooo0o(j12 >= 0 ? true : z);
        this.hitCount = j7;
        this.missCount = j8;
        this.loadSuccessCount = j9;
        this.loadExceptionCount = j10;
        this.totalLoadTime = j11;
        this.evictionCount = j12;
    }

    public final long BsUTWEAMAI() {
        return this.missCount;
    }

    public final long DxDJysLV5r() {
        return this.loadSuccessCount;
    }

    public final long HISPj7KHQ7() {
        return this.evictionCount;
    }

    public final long R7N8DF4OVS() {
        return this.totalLoadTime;
    }

    public final long Wja3o2vx62() {
        return this.hitCount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5432SJowARcXwM)) {
            return false;
        }
        C5432SJowARcXwM sJowARcXwM = (C5432SJowARcXwM) obj;
        return this.hitCount == sJowARcXwM.hitCount && this.missCount == sJowARcXwM.missCount && this.loadSuccessCount == sJowARcXwM.loadSuccessCount && this.loadExceptionCount == sJowARcXwM.loadExceptionCount && this.totalLoadTime == sJowARcXwM.totalLoadTime && this.evictionCount == sJowARcXwM.evictionCount;
    }

    public final long eyd3OXAZgV() {
        return this.loadExceptionCount;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.hitCount), Long.valueOf(this.missCount), Long.valueOf(this.loadSuccessCount), Long.valueOf(this.loadExceptionCount), Long.valueOf(this.totalLoadTime), Long.valueOf(this.evictionCount)});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.Wja3o2vx62(this.hitCount, "hitCount");
        o000oOoO.Wja3o2vx62(this.missCount, "missCount");
        o000oOoO.Wja3o2vx62(this.loadSuccessCount, "loadSuccessCount");
        o000oOoO.Wja3o2vx62(this.loadExceptionCount, "loadExceptionCount");
        o000oOoO.Wja3o2vx62(this.totalLoadTime, "totalLoadTime");
        o000oOoO.Wja3o2vx62(this.evictionCount, "evictionCount");
        return o000oOoO.toString();
    }
}
