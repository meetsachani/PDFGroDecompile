package oOOO0O0O.oo0oOO0;

import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;

public final class OooOOO {
    private static final long MAX_ALLOWED_ADJUSTMENT_NS = 20000000;
    private static final int MINIMUM_FRAMES_WITHOUT_SYNC_TO_CLEAR_SURFACE_FRAME_RATE = 30;
    private static final long MINIMUM_MATCHING_FRAME_DURATION_FOR_HIGH_CONFIDENCE_NS = 5000000000L;
    private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_HIGH_CONFIDENCE = 0.02f;
    private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_LOW_CONFIDENCE = 1.0f;
    private static final String TAG = "VideoFrameReleaseHelper";
    private static final long VSYNC_OFFSET_PERCENTAGE = 80;
    private static final long VSYNC_SAMPLE_UPDATE_PERIOD_MS = 500;
    private int changeFrameRateStrategy;
    private final C3538OooOO0o displayHelper;
    private float formatFrameRate;
    private long frameIndex;
    private final OooO00o frameRateEstimator = new OooO00o();
    private long lastAdjustedFrameIndex;
    private long lastAdjustedReleaseTimeNs;
    private long pendingLastAdjustedFrameIndex;
    private long pendingLastAdjustedReleaseTimeNs;
    private float playbackSpeed;
    private boolean started;
    private Surface surface;
    private float surfaceMediaFrameRate;
    private float surfacePlaybackFrameRate;
    private long vsyncDurationNs;
    private long vsyncOffsetNs;
    private final OooOOO0 vsyncSampler;

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000f, code lost:
        r3 = (android.hardware.display.DisplayManager) r3.getSystemService("display");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooOOO(android.content.Context r3) {
        /*
            r2 = this;
            r2.<init>()
            oOOO0O0O.oo0oOO0.OooO00o r0 = new oOOO0O0O.oo0oOO0.OooO00o
            r0.<init>()
            r2.frameRateEstimator = r0
            r0 = 0
            if (r3 != 0) goto L_0x000f
        L_0x000d:
            r1 = r0
            goto L_0x001e
        L_0x000f:
            java.lang.String r1 = "display"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.hardware.display.DisplayManager r3 = (android.hardware.display.DisplayManager) r3
            if (r3 == 0) goto L_0x000d
            oOOO0O0O.oo0oOO0.OooOO0o r1 = new oOOO0O0O.oo0oOO0.OooOO0o
            r1.<init>(r2, r3)
        L_0x001e:
            r2.displayHelper = r1
            if (r1 == 0) goto L_0x0026
            oOOO0O0O.oo0oOO0.OooOOO0 r0 = oOOO0O0O.oo0oOO0.OooOOO0.Wja3o2vx62()
        L_0x0026:
            r2.vsyncSampler = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.vsyncDurationNs = r0
            r2.vsyncOffsetNs = r0
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.formatFrameRate = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.playbackSpeed = r3
            r3 = 0
            r2.changeFrameRateStrategy = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.OooOOO.<init>(android.content.Context):void");
    }

    public static void HISPj7KHQ7(OooOOO oooOOO, Display display) {
        oooOOO.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            oooOOO.vsyncDurationNs = refreshRate;
            oooOOO.vsyncOffsetNs = (refreshRate * VSYNC_OFFSET_PERCENTAGE) / 100;
            return;
        }
        OooO.R7N8DF4OVS(TAG, "Unable to query display refresh rate");
        oooOOO.vsyncDurationNs = C.TIME_UNSET;
        oooOOO.vsyncOffsetNs = C.TIME_UNSET;
    }

    public final void BsUTWEAMAI(long j) {
        long j2 = this.pendingLastAdjustedFrameIndex;
        if (j2 != -1) {
            this.lastAdjustedFrameIndex = j2;
            this.lastAdjustedReleaseTimeNs = this.pendingLastAdjustedReleaseTimeNs;
        }
        this.frameIndex++;
        this.frameRateEstimator.R7N8DF4OVS(j * 1000);
        OooO0OO();
    }

    public final void DxDJysLV5r(float f) {
        this.formatFrameRate = f;
        this.frameRateEstimator.cWbN6pumKk();
        OooO0OO();
    }

    public final void OooO00o() {
        this.frameIndex = 0;
        this.lastAdjustedFrameIndex = -1;
        this.pendingLastAdjustedFrameIndex = -1;
    }

    public final void OooO0O0(int i) {
        if (this.changeFrameRateStrategy != i) {
            this.changeFrameRateStrategy = i;
            OooO0Oo(true);
        }
    }

    public final void OooO0OO() {
        if (C1919OooOo0o.HISPj7KHQ7 >= 30 && this.surface != null) {
            float Wja3o2vx62 = this.frameRateEstimator.BsUTWEAMAI() ? this.frameRateEstimator.Wja3o2vx62() : this.formatFrameRate;
            float f = this.surfaceMediaFrameRate;
            if (Wja3o2vx62 != f) {
                int i = (Wja3o2vx62 > -1.0f ? 1 : (Wja3o2vx62 == -1.0f ? 0 : -1));
                if (i != 0 && f != -1.0f) {
                    if (Math.abs(Wja3o2vx62 - this.surfaceMediaFrameRate) < ((!this.frameRateEstimator.BsUTWEAMAI() || this.frameRateEstimator.DxDJysLV5r() < MINIMUM_MATCHING_FRAME_DURATION_FOR_HIGH_CONFIDENCE_NS) ? 1.0f : MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_HIGH_CONFIDENCE)) {
                        return;
                    }
                } else if (i == 0 && this.frameRateEstimator.eyd3OXAZgV() < 30) {
                    return;
                }
                this.surfaceMediaFrameRate = Wja3o2vx62;
                OooO0Oo(false);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0Oo(boolean r4) {
        /*
            r3 = this;
            int r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r1 = 30
            if (r0 < r1) goto L_0x0030
            android.view.Surface r0 = r3.surface
            if (r0 == 0) goto L_0x0030
            int r1 = r3.changeFrameRateStrategy
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L_0x0011
            goto L_0x0030
        L_0x0011:
            boolean r1 = r3.started
            if (r1 == 0) goto L_0x0021
            float r1 = r3.surfaceMediaFrameRate
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0021
            float r2 = r3.playbackSpeed
            float r1 = r1 * r2
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            if (r4 != 0) goto L_0x002b
            float r4 = r3.surfacePlaybackFrameRate
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L_0x002b
            return
        L_0x002b:
            r3.surfacePlaybackFrameRate = r1
            oOOO0O0O.oo0oOO0.OooOO0O.HISPj7KHQ7(r0, r1)
        L_0x0030:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.OooOOO.OooO0Oo(boolean):void");
    }

    public final void OyIbF7L6XB(Surface surface2) {
        if (surface2 instanceof PlaceholderSurface) {
            surface2 = null;
        }
        if (this.surface != surface2) {
            eyd3OXAZgV();
            this.surface = surface2;
            OooO0Oo(true);
        }
    }

    public final void R7N8DF4OVS(float f) {
        this.playbackSpeed = f;
        OooO00o();
        OooO0Oo(false);
    }

    public final void SJowARcXwM() {
        this.started = false;
        C3538OooOO0o oooOO0o = this.displayHelper;
        if (oooOO0o != null) {
            oooOO0o.Wja3o2vx62();
            OooOOO0 oooOOO0 = this.vsyncSampler;
            oooOOO0.getClass();
            oooOOO0.eyd3OXAZgV();
        }
        eyd3OXAZgV();
    }

    public final long Wja3o2vx62(long j) {
        long j2;
        if (this.lastAdjustedFrameIndex != -1 && this.frameRateEstimator.BsUTWEAMAI()) {
            long HISPj7KHQ7 = this.lastAdjustedReleaseTimeNs + ((long) (((float) ((this.frameIndex - this.lastAdjustedFrameIndex) * this.frameRateEstimator.HISPj7KHQ7())) / this.playbackSpeed));
            if (Math.abs(j - HISPj7KHQ7) <= MAX_ALLOWED_ADJUSTMENT_NS) {
                j = HISPj7KHQ7;
            } else {
                OooO00o();
            }
        }
        this.pendingLastAdjustedFrameIndex = this.frameIndex;
        this.pendingLastAdjustedReleaseTimeNs = j;
        OooOOO0 oooOOO0 = this.vsyncSampler;
        if (oooOOO0 == null || this.vsyncDurationNs == C.TIME_UNSET) {
            return j;
        }
        long j3 = oooOOO0.o0000OO0;
        if (j3 == C.TIME_UNSET) {
            return j;
        }
        long j4 = this.vsyncDurationNs;
        long j5 = (((j - j3) / j4) * j4) + j3;
        if (j <= j5) {
            j2 = j5 - j4;
        } else {
            j2 = j5;
            j5 = j4 + j5;
        }
        if (j5 - j >= j - j2) {
            j5 = j2;
        }
        return j5 - this.vsyncOffsetNs;
    }

    public final void cWbN6pumKk() {
        this.started = true;
        OooO00o();
        if (this.displayHelper != null) {
            OooOOO0 oooOOO0 = this.vsyncSampler;
            oooOOO0.getClass();
            oooOOO0.HISPj7KHQ7();
            this.displayHelper.HISPj7KHQ7();
        }
        OooO0Oo(false);
    }

    public final void eyd3OXAZgV() {
        Surface surface2;
        if (C1919OooOo0o.HISPj7KHQ7 >= 30 && (surface2 = this.surface) != null && this.changeFrameRateStrategy != Integer.MIN_VALUE && this.surfacePlaybackFrameRate != 0.0f) {
            this.surfacePlaybackFrameRate = 0.0f;
            OooOO0O.HISPj7KHQ7(surface2, 0.0f);
        }
    }
}
