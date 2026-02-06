package oOOO0O0O.o00O00o0;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1876OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class OooO0OO implements C1982Oooo0O0 {
    private float adjustedPlaybackSpeed;
    private long currentTargetLiveOffsetUs;
    private final float fallbackMaxPlaybackSpeed;
    private final float fallbackMinPlaybackSpeed;
    private long idealTargetLiveOffsetUs;
    private long lastPlaybackSpeedUpdateMs;
    private final long maxLiveOffsetErrorUsForUnitSpeed;
    private float maxPlaybackSpeed;
    private long maxTargetLiveOffsetUs = C.TIME_UNSET;
    private long mediaConfigurationTargetLiveOffsetUs = C.TIME_UNSET;
    private float minPlaybackSpeed;
    private final float minPossibleLiveOffsetSmoothingFactor;
    private long minTargetLiveOffsetUs = C.TIME_UNSET;
    private final long minUpdateIntervalMs;
    private final float proportionalControlFactor;
    private long smoothedMinPossibleLiveOffsetDeviationUs;
    private long smoothedMinPossibleLiveOffsetUs;
    private long targetLiveOffsetOverrideUs = C.TIME_UNSET;
    private final long targetLiveOffsetRebufferDeltaUs;

    public OooO0OO(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.fallbackMinPlaybackSpeed = f;
        this.fallbackMaxPlaybackSpeed = f2;
        this.minUpdateIntervalMs = j;
        this.proportionalControlFactor = f3;
        this.maxLiveOffsetErrorUsForUnitSpeed = j2;
        this.targetLiveOffsetRebufferDeltaUs = j3;
        this.minPossibleLiveOffsetSmoothingFactor = f4;
        this.minPlaybackSpeed = f;
        this.maxPlaybackSpeed = f2;
        this.adjustedPlaybackSpeed = 1.0f;
        this.lastPlaybackSpeedUpdateMs = C.TIME_UNSET;
        this.idealTargetLiveOffsetUs = C.TIME_UNSET;
        this.currentTargetLiveOffsetUs = C.TIME_UNSET;
        this.smoothedMinPossibleLiveOffsetUs = C.TIME_UNSET;
        this.smoothedMinPossibleLiveOffsetDeviationUs = C.TIME_UNSET;
    }

    public final void BsUTWEAMAI(C1876OooOo0O oooOo0O) {
        this.mediaConfigurationTargetLiveOffsetUs = C1919OooOo0o.OooOo0O(oooOo0O.HISPj7KHQ7);
        this.minTargetLiveOffsetUs = C1919OooOo0o.OooOo0O(oooOo0O.Wja3o2vx62);
        this.maxTargetLiveOffsetUs = C1919OooOo0o.OooOo0O(oooOo0O.eyd3OXAZgV);
        float f = oooOo0O.DxDJysLV5r;
        if (f == -3.4028235E38f) {
            f = this.fallbackMinPlaybackSpeed;
        }
        this.minPlaybackSpeed = f;
        float f2 = oooOo0O.BsUTWEAMAI;
        if (f2 == -3.4028235E38f) {
            f2 = this.fallbackMaxPlaybackSpeed;
        }
        this.maxPlaybackSpeed = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.mediaConfigurationTargetLiveOffsetUs = C.TIME_UNSET;
        }
        eyd3OXAZgV();
    }

    public final void DxDJysLV5r() {
        long j = this.currentTargetLiveOffsetUs;
        if (j != C.TIME_UNSET) {
            long j2 = j + this.targetLiveOffsetRebufferDeltaUs;
            this.currentTargetLiveOffsetUs = j2;
            long j3 = this.maxTargetLiveOffsetUs;
            if (j3 != C.TIME_UNSET && j2 > j3) {
                this.currentTargetLiveOffsetUs = j3;
            }
            this.lastPlaybackSpeedUpdateMs = C.TIME_UNSET;
        }
    }

    public final float HISPj7KHQ7(long j, long j2) {
        if (this.mediaConfigurationTargetLiveOffsetUs == C.TIME_UNSET) {
            return 1.0f;
        }
        long j3 = j - j2;
        long j4 = this.smoothedMinPossibleLiveOffsetUs;
        if (j4 == C.TIME_UNSET) {
            this.smoothedMinPossibleLiveOffsetUs = j3;
            this.smoothedMinPossibleLiveOffsetDeviationUs = 0;
        } else {
            float f = this.minPossibleLiveOffsetSmoothingFactor;
            long max = Math.max(j3, (long) (((1.0f - f) * ((float) j3)) + (((float) j4) * f)));
            this.smoothedMinPossibleLiveOffsetUs = max;
            long abs = Math.abs(j3 - max);
            long j5 = this.smoothedMinPossibleLiveOffsetDeviationUs;
            float f2 = this.minPossibleLiveOffsetSmoothingFactor;
            this.smoothedMinPossibleLiveOffsetDeviationUs = (long) (((1.0f - f2) * ((float) abs)) + (((float) j5) * f2));
        }
        if (this.lastPlaybackSpeedUpdateMs != C.TIME_UNSET && SystemClock.elapsedRealtime() - this.lastPlaybackSpeedUpdateMs < this.minUpdateIntervalMs) {
            return this.adjustedPlaybackSpeed;
        }
        this.lastPlaybackSpeedUpdateMs = SystemClock.elapsedRealtime();
        long j6 = (this.smoothedMinPossibleLiveOffsetDeviationUs * 3) + this.smoothedMinPossibleLiveOffsetUs;
        if (this.currentTargetLiveOffsetUs > j6) {
            float OooOo0O = (float) C1919OooOo0o.OooOo0O(this.minUpdateIntervalMs);
            long j7 = ((long) ((this.adjustedPlaybackSpeed - 1.0f) * OooOo0O)) + ((long) ((this.maxPlaybackSpeed - 1.0f) * OooOo0O));
            this.currentTargetLiveOffsetUs = C8275HISPj7KHQ7.Oooo0oO(j6, this.idealTargetLiveOffsetUs, this.currentTargetLiveOffsetUs - j7);
        } else {
            long OyIbF7L6XB = C1919OooOo0o.OyIbF7L6XB(j - ((long) (Math.max(0.0f, this.adjustedPlaybackSpeed - 1.0f) / this.proportionalControlFactor)), this.currentTargetLiveOffsetUs, j6);
            this.currentTargetLiveOffsetUs = OyIbF7L6XB;
            long j8 = this.maxTargetLiveOffsetUs;
            if (j8 != C.TIME_UNSET && OyIbF7L6XB > j8) {
                this.currentTargetLiveOffsetUs = j8;
            }
        }
        long j9 = j - this.currentTargetLiveOffsetUs;
        if (Math.abs(j9) < this.maxLiveOffsetErrorUsForUnitSpeed) {
            this.adjustedPlaybackSpeed = 1.0f;
        } else {
            this.adjustedPlaybackSpeed = C1919OooOo0o.cWbN6pumKk((this.proportionalControlFactor * ((float) j9)) + 1.0f, this.minPlaybackSpeed, this.maxPlaybackSpeed);
        }
        return this.adjustedPlaybackSpeed;
    }

    public final void R7N8DF4OVS(long j) {
        this.targetLiveOffsetOverrideUs = j;
        eyd3OXAZgV();
    }

    public final long Wja3o2vx62() {
        return this.currentTargetLiveOffsetUs;
    }

    public final void eyd3OXAZgV() {
        long j;
        long j2 = this.mediaConfigurationTargetLiveOffsetUs;
        if (j2 != C.TIME_UNSET) {
            j = this.targetLiveOffsetOverrideUs;
            if (j == C.TIME_UNSET) {
                long j3 = this.minTargetLiveOffsetUs;
                if (j3 != C.TIME_UNSET && j2 < j3) {
                    j2 = j3;
                }
                j = this.maxTargetLiveOffsetUs;
                if (j == C.TIME_UNSET || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.idealTargetLiveOffsetUs != j) {
            this.idealTargetLiveOffsetUs = j;
            this.currentTargetLiveOffsetUs = j;
            this.smoothedMinPossibleLiveOffsetUs = C.TIME_UNSET;
            this.smoothedMinPossibleLiveOffsetDeviationUs = C.TIME_UNSET;
            this.lastPlaybackSpeedUpdateMs = C.TIME_UNSET;
        }
    }
}
