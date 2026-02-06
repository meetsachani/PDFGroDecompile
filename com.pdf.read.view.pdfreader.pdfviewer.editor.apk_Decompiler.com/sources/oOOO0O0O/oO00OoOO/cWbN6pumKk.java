package oOOO0O0O.oO00OOOo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Arrays;
import oOOO0O0O.oO00OOO.OooO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class cWbN6pumKk {
    private final long evictionCount;
    private final long hitCount;
    private final long loadExceptionCount;
    private final long loadSuccessCount;
    private final long missCount;
    private final long totalLoadTime;

    public cWbN6pumKk(long j, long j2, long j3, long j4, long j5, long j6) {
        long j7 = j;
        long j8 = j2;
        long j9 = j3;
        long j10 = j4;
        long j11 = j5;
        long j12 = j6;
        boolean z = true;
        C6887OooO0oo.OooO(j7 >= 0);
        C6887OooO0oo.OooO(j8 >= 0);
        C6887OooO0oo.OooO(j9 >= 0);
        C6887OooO0oo.OooO(j10 >= 0);
        C6887OooO0oo.OooO(j11 >= 0);
        C6887OooO0oo.OooO(j12 < 0 ? false : z);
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
        if (obj instanceof cWbN6pumKk) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
            return this.hitCount == cwbn6pumkk.hitCount && this.missCount == cwbn6pumkk.missCount && this.loadSuccessCount == cwbn6pumkk.loadSuccessCount && this.loadExceptionCount == cwbn6pumkk.loadExceptionCount && this.totalLoadTime == cwbn6pumkk.totalLoadTime && this.evictionCount == cwbn6pumkk.evictionCount;
        }
    }

    public final long eyd3OXAZgV() {
        return this.loadExceptionCount;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.hitCount), Long.valueOf(this.missCount), Long.valueOf(this.loadSuccessCount), Long.valueOf(this.loadExceptionCount), Long.valueOf(this.totalLoadTime), Long.valueOf(this.evictionCount)});
    }

    public final String toString() {
        OooO OoooO00 = C9591OooOO0o.OoooO00(this);
        OoooO00.HISPj7KHQ7(this.hitCount, "hitCount");
        OoooO00.HISPj7KHQ7(this.missCount, "missCount");
        OoooO00.HISPj7KHQ7(this.loadSuccessCount, "loadSuccessCount");
        OoooO00.HISPj7KHQ7(this.loadExceptionCount, "loadExceptionCount");
        OoooO00.HISPj7KHQ7(this.totalLoadTime, "totalLoadTime");
        OoooO00.HISPj7KHQ7(this.evictionCount, "evictionCount");
        return OoooO00.toString();
    }
}
