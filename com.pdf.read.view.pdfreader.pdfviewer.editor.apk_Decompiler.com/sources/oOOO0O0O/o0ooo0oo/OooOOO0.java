package oOOO0O0O.o0OOo0Oo;

import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OooOOO0 {
    private static final int ERROR_POLL_INTERVAL_US = 500000;
    private static final int FAST_POLL_INTERVAL_US = 10000;
    private static final int INITIALIZING_DURATION_US = 500000;
    private static final int SLOW_POLL_INTERVAL_US = 10000000;
    private static final int STATE_ERROR = 4;
    private static final int STATE_INITIALIZING = 0;
    private static final int STATE_NO_TIMESTAMP = 3;
    private static final int STATE_TIMESTAMP = 1;
    private static final int STATE_TIMESTAMP_ADVANCING = 2;
    @Nullable
    private final C4237OooOO0o audioTimestamp;
    private long initialTimestampPositionFrames;
    private long initializeSystemTimeUs;
    private long lastTimestampSampleTimeUs;
    private long sampleIntervalUs;
    private int state;

    public OooOOO0(AudioTrack audioTrack) {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 19) {
            this.audioTimestamp = new C4237OooOO0o(audioTrack);
            R7N8DF4OVS();
            return;
        }
        this.audioTimestamp = null;
        cWbN6pumKk(3);
    }

    public final boolean BsUTWEAMAI(long j) {
        C4237OooOO0o oooOO0o = this.audioTimestamp;
        if (oooOO0o == null || j - this.lastTimestampSampleTimeUs < this.sampleIntervalUs) {
            return false;
        }
        this.lastTimestampSampleTimeUs = j;
        boolean eyd3OXAZgV = oooOO0o.eyd3OXAZgV();
        int i = this.state;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (eyd3OXAZgV) {
                        R7N8DF4OVS();
                    }
                } else if (!eyd3OXAZgV) {
                    R7N8DF4OVS();
                }
            } else if (!eyd3OXAZgV) {
                R7N8DF4OVS();
            } else if (this.audioTimestamp.HISPj7KHQ7() > this.initialTimestampPositionFrames) {
                cWbN6pumKk(2);
            }
        } else if (eyd3OXAZgV) {
            if (this.audioTimestamp.Wja3o2vx62() < this.initializeSystemTimeUs) {
                return false;
            }
            this.initialTimestampPositionFrames = this.audioTimestamp.HISPj7KHQ7();
            cWbN6pumKk(1);
        } else if (j - this.initializeSystemTimeUs > 500000) {
            cWbN6pumKk(3);
        }
        return eyd3OXAZgV;
    }

    public final boolean DxDJysLV5r() {
        return this.state == 2;
    }

    public final void HISPj7KHQ7() {
        if (this.state == 4) {
            R7N8DF4OVS();
        }
    }

    public final void R7N8DF4OVS() {
        if (this.audioTimestamp != null) {
            cWbN6pumKk(0);
        }
    }

    public final long Wja3o2vx62() {
        C4237OooOO0o oooOO0o = this.audioTimestamp;
        if (oooOO0o != null) {
            return oooOO0o.HISPj7KHQ7();
        }
        return -1;
    }

    public final void cWbN6pumKk(int i) {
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

    public final long eyd3OXAZgV() {
        C4237OooOO0o oooOO0o = this.audioTimestamp;
        return oooOO0o != null ? oooOO0o.Wja3o2vx62() : C.TIME_UNSET;
    }
}
