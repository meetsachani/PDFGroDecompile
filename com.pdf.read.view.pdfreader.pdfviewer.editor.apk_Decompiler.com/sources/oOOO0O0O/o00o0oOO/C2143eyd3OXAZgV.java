package oOOO0O0O.o00O0OOo;

import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O0OO.HISPj7KHQ7;
import oOOO0O0O.o00O0Oo0.C2162R7N8DF4OVS;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o00O0OOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2143eyd3OXAZgV extends C2129DxDJysLV5r {
    private static final long MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 1000;
    private static final String TAG = "AdaptiveTrackSelection";
    private final ImmutableList<C2130HISPj7KHQ7> adaptationCheckpoints;
    private final float bandwidthFraction;
    private final C2162R7N8DF4OVS bandwidthMeter;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final Wja3o2vx62 clock;
    private HISPj7KHQ7 lastBufferEvaluationMediaChunk;
    private long lastBufferEvaluationMs;
    private long latestBitrateEstimate;
    private final long maxDurationForQualityDecreaseUs;
    private final int maxHeightToDiscard;
    private final int maxWidthToDiscard;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    public C2143eyd3OXAZgV(o000oOoO o000oooo, int[] iArr, C2162R7N8DF4OVS r7n8df4ovs, long j, long j2, long j3, int i, int i2, float f, float f2, ImmutableList immutableList, Wja3o2vx62 wja3o2vx62) {
        super(o000oooo, iArr);
        if (j3 < j) {
            OooO.R7N8DF4OVS(TAG, "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.bandwidthMeter = r7n8df4ovs;
        this.minDurationForQualityIncreaseUs = j * 1000;
        this.maxDurationForQualityDecreaseUs = j2 * 1000;
        this.minDurationToRetainAfterDiscardUs = j3 * 1000;
        this.maxWidthToDiscard = i;
        this.maxHeightToDiscard = i2;
        this.bandwidthFraction = f;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f2;
        this.adaptationCheckpoints = ImmutableList.copyOf(immutableList);
        this.clock = wja3o2vx62;
        this.playbackSpeed = 1.0f;
        this.reason = 0;
        this.lastBufferEvaluationMs = C.TIME_UNSET;
        this.latestBitrateEstimate = -2147483647L;
    }

    public static void DxDJysLV5r(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            o00O0O o00o0o = (o00O0O) arrayList.get(i);
            if (o00o0o != null) {
                o00o0o.Ooooo0o(new C2130HISPj7KHQ7(j, jArr[i]));
            }
        }
    }

    public final void disable() {
    }

    public final void enable() {
        this.lastBufferEvaluationMs = C.TIME_UNSET;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void onPlaybackSpeed(float f) {
        this.playbackSpeed = f;
    }
}
