package oOOO0O0O.o00O00oO;

import android.media.AudioTrack;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o00O00oO.OooOOo0  reason: case insensitive filesystem */
public final class C2029OooOOo0 {
    private static final int ERROR_POLL_INTERVAL_US = 500000;
    private static final int FAST_POLL_INTERVAL_US = 10000;
    private static final int INITIALIZING_DURATION_US = 500000;
    private static final int SLOW_POLL_INTERVAL_US = 10000000;
    private static final int STATE_ERROR = 4;
    private static final int STATE_INITIALIZING = 0;
    private static final int STATE_NO_TIMESTAMP = 3;
    private static final int STATE_TIMESTAMP = 1;
    private static final int STATE_TIMESTAMP_ADVANCING = 2;
    private final C2027OooOOOo audioTimestamp;
    private long initialTimestampPositionFrames;
    private long initializeSystemTimeUs;
    private long lastTimestampSampleTimeUs;
    private long sampleIntervalUs;
    private int state;

    public C2029OooOOo0(AudioTrack audioTrack) {
        this.audioTimestamp = new C2027OooOOOo(audioTrack);
        cWbN6pumKk();
    }

    public final boolean BsUTWEAMAI() {
        return this.state == 2;
    }

    public final long DxDJysLV5r() {
        C2027OooOOOo oooOOOo = this.audioTimestamp;
        return oooOOOo != null ? oooOOOo.eyd3OXAZgV() : C.TIME_UNSET;
    }

    public final void HISPj7KHQ7() {
        if (this.state == 4) {
            cWbN6pumKk();
        }
    }

    public final boolean R7N8DF4OVS(long j) {
        C2027OooOOOo oooOOOo = this.audioTimestamp;
        if (oooOOOo == null || j - this.lastTimestampSampleTimeUs < this.sampleIntervalUs) {
            return false;
        }
        this.lastTimestampSampleTimeUs = j;
        boolean DxDJysLV5r = oooOOOo.DxDJysLV5r();
        int i = this.state;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (DxDJysLV5r) {
                        cWbN6pumKk();
                    }
                } else if (!DxDJysLV5r) {
                    cWbN6pumKk();
                }
            } else if (!DxDJysLV5r) {
                cWbN6pumKk();
            } else if (this.audioTimestamp.Wja3o2vx62() > this.initialTimestampPositionFrames) {
                SJowARcXwM(2);
            }
        } else if (DxDJysLV5r) {
            if (this.audioTimestamp.eyd3OXAZgV() < this.initializeSystemTimeUs) {
                return false;
            }
            this.initialTimestampPositionFrames = this.audioTimestamp.Wja3o2vx62();
            SJowARcXwM(1);
        } else if (j - this.initializeSystemTimeUs > 500000) {
            SJowARcXwM(3);
        }
        return DxDJysLV5r;
    }

    public final void SJowARcXwM(int i) {
        this.state = i;
        if (i == 0) {
            this.lastTimestampSampleTimeUs = 0;
            this.initialTimestampPositionFrames = -1;
            this.initializeSystemTimeUs = System.nanoTime() / 1000;
            this.sampleIntervalUs = 10000;
        } else if (i == 1) {
            this.sampleIntervalUs = 10000;
        } else if (i == 2 || i == 3) {
            this.sampleIntervalUs = 10000000;
        } else if (i == 4) {
            this.sampleIntervalUs = 500000;
        } else {
            throw new IllegalStateException();
        }
    }

    public final void Wja3o2vx62() {
        C2027OooOOOo oooOOOo = this.audioTimestamp;
        if (oooOOOo != null) {
            oooOOOo.HISPj7KHQ7();
        }
    }

    public final void cWbN6pumKk() {
        if (this.audioTimestamp != null) {
            SJowARcXwM(0);
        }
    }

    public final long eyd3OXAZgV() {
        C2027OooOOOo oooOOOo = this.audioTimestamp;
        if (oooOOOo != null) {
            return oooOOOo.Wja3o2vx62();
        }
        return -1;
    }
}
