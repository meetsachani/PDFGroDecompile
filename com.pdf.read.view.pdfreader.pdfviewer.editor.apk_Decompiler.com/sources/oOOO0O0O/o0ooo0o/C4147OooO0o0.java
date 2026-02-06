package oOOO0O0O.o0OOo0O;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0O.OooO0o0  reason: case insensitive filesystem */
public final class C4147OooO0o0 implements Oooo0 {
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

    public C4147OooO0o0(float f, float f2, long j, float f3, long j2, long j3, float f4) {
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

    public final void BsUTWEAMAI(C4179OoooO0O ooooO0O) {
        this.mediaConfigurationTargetLiveOffsetUs = C4650Oooo0o0.OooOo00(ooooO0O.o0000OO0);
        this.minTargetLiveOffsetUs = C4650Oooo0o0.OooOo00(ooooO0O.o0000OO);
        this.maxTargetLiveOffsetUs = C4650Oooo0o0.OooOo00(ooooO0O.o0000OOO);
        float f = ooooO0O.o0000OOo;
        if (f == -3.4028235E38f) {
            f = this.fallbackMinPlaybackSpeed;
        }
        this.minPlaybackSpeed = f;
        float f2 = ooooO0O.o0000Oo0;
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
            float OooOo00 = (float) C4650Oooo0o0.OooOo00(this.minUpdateIntervalMs);
            long j7 = ((long) ((this.adjustedPlaybackSpeed - 1.0f) * OooOo00)) + ((long) ((this.maxPlaybackSpeed - 1.0f) * OooOo00));
            this.currentTargetLiveOffsetUs = C8275HISPj7KHQ7.Oooo0oO(j6, this.idealTargetLiveOffsetUs, this.currentTargetLiveOffsetUs - j7);
        } else {
            long OooO00o = C4650Oooo0o0.OooO00o(j - ((long) (Math.max(0.0f, this.adjustedPlaybackSpeed - 1.0f) / this.proportionalControlFactor)), this.currentTargetLiveOffsetUs, j6);
            this.currentTargetLiveOffsetUs = OooO00o;
            long j8 = this.maxTargetLiveOffsetUs;
            if (j8 != C.TIME_UNSET && OooO00o > j8) {
                this.currentTargetLiveOffsetUs = j8;
            }
        }
        long j9 = j - this.currentTargetLiveOffsetUs;
        if (Math.abs(j9) < this.maxLiveOffsetErrorUsForUnitSpeed) {
            this.adjustedPlaybackSpeed = 1.0f;
        } else {
            this.adjustedPlaybackSpeed = C4650Oooo0o0.SJowARcXwM((this.proportionalControlFactor * ((float) j9)) + 1.0f, this.minPlaybackSpeed, this.maxPlaybackSpeed);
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
        long j = this.mediaConfigurationTargetLiveOffsetUs;
        if (j != C.TIME_UNSET) {
            long j2 = this.targetLiveOffsetOverrideUs;
            if (j2 != C.TIME_UNSET) {
                j = j2;
            }
            long j3 = this.minTargetLiveOffsetUs;
            if (j3 != C.TIME_UNSET && j < j3) {
                j = j3;
            }
            long j4 = this.maxTargetLiveOffsetUs;
            if (j4 != C.TIME_UNSET && j > j4) {
                j = j4;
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
