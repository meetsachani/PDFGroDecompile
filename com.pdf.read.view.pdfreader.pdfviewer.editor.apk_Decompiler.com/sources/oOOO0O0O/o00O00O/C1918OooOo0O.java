package oOOO0O0O.o00O00O;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o00O00O.OooOo0O  reason: case insensitive filesystem */
public final class C1918OooOo0O {
    private static final long MAX_PTS_PLUS_ONE = 8589934592L;
    private long firstSampleTimestampUs;
    private long lastUnadjustedTimestampUs;
    private final ThreadLocal<Long> nextSampleTimestampUs = new ThreadLocal<>();
    private long timestampOffsetUs;

    public C1918OooOo0O(long j) {
        SJowARcXwM(j);
    }

    public final synchronized long BsUTWEAMAI() {
        long j;
        try {
            j = this.lastUnadjustedTimestampUs;
        } catch (Throwable th) {
            throw th;
        }
        return j != C.TIME_UNSET ? j + this.timestampOffsetUs : DxDJysLV5r();
    }

    public final synchronized long DxDJysLV5r() {
        long j;
        j = this.firstSampleTimestampUs;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = C.TIME_UNSET;
        }
        return j;
    }

    public final synchronized long HISPj7KHQ7(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        try {
            if (!cWbN6pumKk()) {
                long j2 = this.firstSampleTimestampUs;
                if (j2 == 9223372036854775806L) {
                    Long l = this.nextSampleTimestampUs.get();
                    l.getClass();
                    j2 = l.longValue();
                }
                this.timestampOffsetUs = j2 - j;
                notifyAll();
            }
            this.lastUnadjustedTimestampUs = j;
            return j + this.timestampOffsetUs;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long R7N8DF4OVS() {
        return this.timestampOffsetUs;
    }

    public final synchronized void SJowARcXwM(long j) {
        this.firstSampleTimestampUs = j;
        this.timestampOffsetUs = j == Long.MAX_VALUE ? 0 : -9223372036854775807L;
        this.lastUnadjustedTimestampUs = C.TIME_UNSET;
    }

    public final synchronized long Wja3o2vx62(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        try {
            long j2 = this.lastUnadjustedTimestampUs;
            if (j2 != C.TIME_UNSET) {
                long j3 = (j2 * 90000) / 1000000;
                long j4 = (4294967296L + j3) / MAX_PTS_PLUS_ONE;
                long j5 = ((j4 - 1) * MAX_PTS_PLUS_ONE) + j;
                long j6 = (j4 * MAX_PTS_PLUS_ONE) + j;
                j = Math.abs(j5 - j3) < Math.abs(j6 - j3) ? j5 : j6;
            }
            return HISPj7KHQ7((j * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean cWbN6pumKk() {
        return this.timestampOffsetUs != C.TIME_UNSET;
    }

    public final synchronized long eyd3OXAZgV(long j) {
        long j2;
        synchronized (this) {
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            try {
                long j3 = this.lastUnadjustedTimestampUs;
                if (j3 != C.TIME_UNSET) {
                    long j4 = (j3 * 90000) / 1000000;
                    long j5 = j4 / MAX_PTS_PLUS_ONE;
                    long j6 = (j5 * MAX_PTS_PLUS_ONE) + j;
                    j2 = ((j5 + 1) * MAX_PTS_PLUS_ONE) + j;
                    if (j6 >= j4) {
                        j2 = j6;
                    }
                } else {
                    j2 = j;
                }
                long HISPj7KHQ7 = HISPj7KHQ7((j2 * 1000000) / 90000);
                return HISPj7KHQ7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
