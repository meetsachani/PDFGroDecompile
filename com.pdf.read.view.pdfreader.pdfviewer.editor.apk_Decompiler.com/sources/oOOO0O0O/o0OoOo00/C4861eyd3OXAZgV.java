package oOOO0O0O.o0oOoo00;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0O00.C4570HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4652eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo0.cWbN6pumKk;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o0oOoo00.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4861eyd3OXAZgV extends C4845DxDJysLV5r {
    private static final long MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 1000;
    private static final String TAG = "AdaptiveTrackSelection";
    private final ImmutableList<C4846HISPj7KHQ7> adaptationCheckpoints;
    private final float bandwidthFraction;
    private final cWbN6pumKk bandwidthMeter;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final C4652eyd3OXAZgV clock;
    @Nullable
    private C4570HISPj7KHQ7 lastBufferEvaluationMediaChunk;
    private long lastBufferEvaluationMs;
    private final long maxDurationForQualityDecreaseUs;
    private final int maxHeightToDiscard;
    private final int maxWidthToDiscard;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4861eyd3OXAZgV(C4552Ooooooo ooooooo, int[] iArr, int i, cWbN6pumKk cwbn6pumkk, long j, long j2, long j3, int i2, int i3, float f, float f2, ImmutableList immutableList, C4652eyd3OXAZgV eyd3oxazgv) {
        super(i, ooooooo, iArr);
        cWbN6pumKk cwbn6pumkk2;
        long j4;
        C4552Ooooooo ooooooo2 = ooooooo;
        int[] iArr2 = iArr;
        int i4 = i;
        if (j3 < j) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            cwbn6pumkk2 = cwbn6pumkk;
            j4 = j;
        } else {
            cwbn6pumkk2 = cwbn6pumkk;
            j4 = j3;
        }
        this.bandwidthMeter = cwbn6pumkk2;
        this.minDurationForQualityIncreaseUs = j * 1000;
        this.maxDurationForQualityDecreaseUs = j2 * 1000;
        this.minDurationToRetainAfterDiscardUs = j4 * 1000;
        this.maxWidthToDiscard = i2;
        this.maxHeightToDiscard = i3;
        this.bandwidthFraction = f;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f2;
        this.adaptationCheckpoints = ImmutableList.copyOf(immutableList);
        this.clock = eyd3oxazgv;
        this.playbackSpeed = 1.0f;
        this.reason = 0;
        this.lastBufferEvaluationMs = C.TIME_UNSET;
    }

    public static void DxDJysLV5r(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            o00O0O o00o0o = (o00O0O) arrayList.get(i);
            if (o00o0o != null) {
                o00o0o.Ooooo0o(new C4846HISPj7KHQ7(j, jArr[i]));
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
