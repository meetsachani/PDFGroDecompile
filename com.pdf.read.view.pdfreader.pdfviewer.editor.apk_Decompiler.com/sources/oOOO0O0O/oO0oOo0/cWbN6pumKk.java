package oOOO0O0O.oo0oOO0;

import android.content.Context;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o00O000.C1868OooO0oO;
import oOOO0O0O.o00O000.C1870OooOO0o;
import oOOO0O0O.o00O000.C1906OooooO0;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.o00O000.OooO0OO;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class cWbN6pumKk implements C3544OooOo0O {
    public final /* synthetic */ SJowARcXwM HISPj7KHQ7;
    private final Context context;
    private long finalBufferPresentationTimeUs;
    private boolean hasRegisteredFirstInputStream;
    private long inputBufferTimestampAdjustmentUs;
    private Wja3o2vx62 inputFormat;
    private long inputStreamOffsetUs;
    private int inputType;
    private long lastBufferPresentationTimeUs;
    private C3543OooOo0 listener;
    private Executor listenerExecutor;
    private long pendingInputStreamBufferPresentationTimeUs;
    private boolean pendingInputStreamOffsetChange;
    private C1868OooO0oO rotationEffect;
    private final ArrayList<C1868OooO0oO> videoEffects;
    private C1906OooooO0 videoFrameProcessor;
    private final int videoFrameProcessorMaxPendingFrameCount;

    public cWbN6pumKk(SJowARcXwM sJowARcXwM, Context context2) {
        this.HISPj7KHQ7 = sJowARcXwM;
        this.context = context2;
        this.videoFrameProcessorMaxPendingFrameCount = C1919OooOo0o.OooOo00(context2) ? 1 : 5;
        this.videoEffects = new ArrayList<>();
        this.finalBufferPresentationTimeUs = C.TIME_UNSET;
        this.lastBufferPresentationTimeUs = C.TIME_UNSET;
        this.listener = C3543OooOo0.o0000O;
        this.listenerExecutor = SJowARcXwM.NO_OP_EXECUTOR;
    }

    public final void BsUTWEAMAI() {
        this.listenerExecutor.execute(new R7N8DF4OVS(this, this.listener, 1));
    }

    public final void DxDJysLV5r() {
        this.listenerExecutor.execute(new R7N8DF4OVS(this, this.listener, 2));
    }

    public final void HISPj7KHQ7(boolean z) {
        this.hasRegisteredFirstInputStream = false;
        this.finalBufferPresentationTimeUs = C.TIME_UNSET;
        this.lastBufferPresentationTimeUs = C.TIME_UNSET;
        SJowARcXwM sJowARcXwM = this.HISPj7KHQ7;
        SJowARcXwM.Wja3o2vx62(sJowARcXwM);
        if (z) {
            sJowARcXwM.videoFrameReleaseControl.OooO00o();
        }
    }

    public final void OooO00o(C3471R7N8DF4OVS r7n8df4ovs, Executor executor) {
        this.listener = r7n8df4ovs;
        this.listenerExecutor = executor;
    }

    public final void OooO0O0(long j) {
        this.pendingInputStreamOffsetChange |= (this.inputStreamOffsetUs == j && this.inputBufferTimestampAdjustmentUs == 0) ? false : true;
        this.inputStreamOffsetUs = j;
        this.inputBufferTimestampAdjustmentUs = 0;
    }

    public final void OooO0OO(List list) {
        if (!this.videoEffects.equals(list)) {
            this.videoEffects.clear();
            this.videoEffects.addAll(list);
            eyd3OXAZgV();
        }
    }

    public final void OyIbF7L6XB(long j, long j2) {
        try {
            this.HISPj7KHQ7.OooO(j, j2);
        } catch (ExoPlaybackException e) {
            Wja3o2vx62 wja3o2vx62 = this.inputFormat;
            if (wja3o2vx62 == null) {
                wja3o2vx62 = new OooOO0O().OooOoo0();
            }
            throw new VideoSink$VideoSinkException(e, wja3o2vx62);
        }
    }

    public final void R7N8DF4OVS(C1907OooooOO oooooOO) {
        this.listenerExecutor.execute(new R7N8DF4OVS(this, this.listener, oooooOO));
    }

    public final void SJowARcXwM(Wja3o2vx62 wja3o2vx62) {
        int i;
        boolean z = false;
        C8253OooO0Oo.OooOOO0(false);
        this.HISPj7KHQ7.videoFrameReleaseControl.OooO0Oo(wja3o2vx62.OooOOO0);
        if (C1919OooOo0o.HISPj7KHQ7 >= 21 || (i = wja3o2vx62.OooOOO) == -1 || i == 0) {
            this.inputType = 1;
            this.inputFormat = wja3o2vx62;
            if (!this.hasRegisteredFirstInputStream) {
                eyd3OXAZgV();
                this.hasRegisteredFirstInputStream = true;
                this.pendingInputStreamBufferPresentationTimeUs = C.TIME_UNSET;
                return;
            }
            if (this.lastBufferPresentationTimeUs != C.TIME_UNSET) {
                z = true;
            }
            C8253OooO0Oo.OooOOO0(z);
            this.pendingInputStreamBufferPresentationTimeUs = this.lastBufferPresentationTimeUs;
            return;
        }
        BsUTWEAMAI.HISPj7KHQ7((float) i);
        throw null;
    }

    public final boolean Wja3o2vx62() {
        return C1919OooOo0o.OooOo00(this.context);
    }

    public final void cWbN6pumKk() {
        boolean z = false;
        C8253OooO0Oo.OooOOO0(false);
        if (this.videoFrameProcessorMaxPendingFrameCount != -1) {
            z = true;
        }
        C8253OooO0Oo.OooOOO0(z);
        long j = this.pendingInputStreamBufferPresentationTimeUs;
        if (j != C.TIME_UNSET) {
            if (SJowARcXwM.eyd3OXAZgV(this.HISPj7KHQ7, j)) {
                eyd3OXAZgV();
                this.pendingInputStreamBufferPresentationTimeUs = C.TIME_UNSET;
            } else {
                return;
            }
        }
        C8253OooO0Oo.OooOOOO((Object) null);
        throw null;
    }

    public final void eyd3OXAZgV() {
        if (this.inputFormat != null) {
            new ArrayList().addAll(this.videoEffects);
            Wja3o2vx62 wja3o2vx62 = this.inputFormat;
            wja3o2vx62.getClass();
            C8253OooO0Oo.OooOOOO((Object) null);
            OooO0OO oooO0OO = wja3o2vx62.OooOOo;
            if (oooO0OO == null || !oooO0OO.BsUTWEAMAI()) {
                oooO0OO = OooO0OO.cWbN6pumKk;
            }
            C1870OooOO0o oooOO0o = new C1870OooOO0o(oooO0OO, wja3o2vx62.OooOO0O, wja3o2vx62.OooOO0o);
            oooOO0o.Wja3o2vx62(wja3o2vx62.OooOOOO);
            oooOO0o.HISPj7KHQ7();
            throw null;
        }
    }
}
