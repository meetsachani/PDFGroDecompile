package oOOO0O0O.oo0oOO0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00O000.C1892Oooo0oO;
import oOOO0O0O.o00O000.C1893Oooo0oo;
import oOOO0O0O.o00O000.OooO0OO;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1915OooOOo0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.OooOo00;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O00oO.C2045Oooo0OO;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class SJowARcXwM implements C3545OooOo0o {
    /* access modifiers changed from: private */
    public static final Executor NO_OP_EXECUTOR = new C0758HISPj7KHQ7(4);
    private static final int STATE_CREATED = 0;
    private static final int STATE_INITIALIZED = 1;
    private static final int STATE_RELEASED = 2;
    private long bufferTimestampAdjustmentUs;
    /* access modifiers changed from: private */
    public final Wja3o2vx62 clock;
    private final Context context;
    /* access modifiers changed from: private */
    public Pair<Surface, C1915OooOOo0> currentSurfaceAndSize;
    private OooO0O0 handler;
    /* access modifiers changed from: private */
    public final CopyOnWriteArraySet<cWbN6pumKk> listeners;
    /* access modifiers changed from: private */
    public androidx.media3.common.Wja3o2vx62 outputFormat;
    private int pendingFlushCount;
    private final C1892Oooo0oO previewingVideoGraphFactory;
    private int state = 0;
    /* access modifiers changed from: private */
    public C3536OooO0oO videoFrameMetadataListener;
    /* access modifiers changed from: private */
    public final OooOO0 videoFrameReleaseControl;
    private final C3539OooOOOo videoFrameRenderControl;
    private C1893Oooo0oo videoGraph;
    private final cWbN6pumKk videoSinkImpl;

    public SJowARcXwM(Wja3o2vx62 wja3o2vx62) {
        Context HISPj7KHQ7 = wja3o2vx62.context;
        this.context = HISPj7KHQ7;
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this, HISPj7KHQ7);
        this.videoSinkImpl = cwbn6pumkk;
        Wja3o2vx62 Wja3o2vx62 = wja3o2vx62.clock;
        this.clock = Wja3o2vx62;
        OooOO0 eyd3OXAZgV = wja3o2vx62.videoFrameReleaseControl;
        this.videoFrameReleaseControl = eyd3OXAZgV;
        eyd3OXAZgV.OooO0OO(Wja3o2vx62);
        this.videoFrameRenderControl = new C3539OooOOOo(new C3471R7N8DF4OVS(this, 27), eyd3OXAZgV);
        C1892Oooo0oO DxDJysLV5r = wja3o2vx62.previewingVideoGraphFactory;
        C8253OooO0Oo.OooOOOO(DxDJysLV5r);
        this.previewingVideoGraphFactory = DxDJysLV5r;
        CopyOnWriteArraySet<cWbN6pumKk> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.listeners = copyOnWriteArraySet;
        copyOnWriteArraySet.add(cwbn6pumkk);
    }

    public static void BsUTWEAMAI(SJowARcXwM sJowARcXwM, float f) {
        sJowARcXwM.videoFrameRenderControl.DxDJysLV5r(f);
    }

    public static void DxDJysLV5r(SJowARcXwM sJowARcXwM, C3536OooO0oO oooO0oO) {
        sJowARcXwM.videoFrameMetadataListener = oooO0oO;
    }

    public static void HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        int i = sJowARcXwM.pendingFlushCount - 1;
        sJowARcXwM.pendingFlushCount = i;
        if (i <= 0) {
            if (i >= 0) {
                sJowARcXwM.videoFrameRenderControl.HISPj7KHQ7();
                return;
            }
            throw new IllegalStateException(String.valueOf(sJowARcXwM.pendingFlushCount));
        }
    }

    public static void OooO0o0(SJowARcXwM sJowARcXwM, androidx.media3.common.Wja3o2vx62 wja3o2vx62) {
        C8253OooO0Oo.OooOOO0(sJowARcXwM.state == 0);
        OooO0OO oooO0OO = wja3o2vx62.OooOOo;
        if (oooO0OO == null || !oooO0OO.BsUTWEAMAI()) {
            oooO0OO = OooO0OO.cWbN6pumKk;
        }
        if (oooO0OO.eyd3OXAZgV == 7 && C1919OooOo0o.HISPj7KHQ7 < 34) {
            oOOO0O0O.o00O000.OooO0O0 oooO0O0 = new oOOO0O0O.o00O000.OooO0O0(oooO0OO);
            oooO0O0.BsUTWEAMAI(6);
            oooO0OO = oooO0O0.HISPj7KHQ7();
        }
        OooO0OO oooO0OO2 = oooO0OO;
        Wja3o2vx62 wja3o2vx622 = sJowARcXwM.clock;
        Looper myLooper = Looper.myLooper();
        C8253OooO0Oo.OooOOOO(myLooper);
        OooOo00 HISPj7KHQ7 = ((C1914OooOOo) wja3o2vx622).HISPj7KHQ7(myLooper, (Handler.Callback) null);
        sJowARcXwM.handler = HISPj7KHQ7;
        try {
            ((DxDJysLV5r) sJowARcXwM.previewingVideoGraphFactory).HISPj7KHQ7(sJowARcXwM.context, oooO0OO2, sJowARcXwM, new C2045Oooo0OO(HISPj7KHQ7, 1), ImmutableList.of());
            Pair<Surface, C1915OooOOo0> pair = sJowARcXwM.currentSurfaceAndSize;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                ((C1915OooOOo0) pair.second).getClass();
            }
            throw null;
        } catch (VideoFrameProcessingException e) {
            throw new VideoSink$VideoSinkException(e, wja3o2vx62);
        }
    }

    public static void Wja3o2vx62(SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM.state == 1) {
            sJowARcXwM.pendingFlushCount++;
            sJowARcXwM.videoFrameRenderControl.HISPj7KHQ7();
            OooO0O0 oooO0O0 = sJowARcXwM.handler;
            C8253OooO0Oo.OooOOOO(oooO0O0);
            ((OooOo00) oooO0O0).SJowARcXwM(new HISPj7KHQ7(sJowARcXwM, 0));
        }
    }

    public static boolean eyd3OXAZgV(SJowARcXwM sJowARcXwM, long j) {
        return sJowARcXwM.pendingFlushCount == 0 && sJowARcXwM.videoFrameRenderControl.Wja3o2vx62(j);
    }

    public final void OooO(long j, long j2) {
        if (this.pendingFlushCount == 0) {
            this.videoFrameRenderControl.eyd3OXAZgV(j, j2);
        }
    }

    public final void OooO0o() {
        C1915OooOOo0 oooOOo0 = C1915OooOOo0.HISPj7KHQ7;
        oooOOo0.Wja3o2vx62();
        oooOOo0.HISPj7KHQ7();
        this.currentSurfaceAndSize = null;
    }

    public final cWbN6pumKk OooO0oO() {
        return this.videoSinkImpl;
    }

    public final void OooO0oo() {
        if (this.state != 2) {
            OooO0O0 oooO0O0 = this.handler;
            if (oooO0O0 != null) {
                ((OooOo00) oooO0O0).OyIbF7L6XB();
            }
            this.currentSurfaceAndSize = null;
            this.state = 2;
        }
    }

    public final void OooOO0(Surface surface, C1915OooOOo0 oooOOo0) {
        Pair<Surface, C1915OooOOo0> pair = this.currentSurfaceAndSize;
        if (pair == null || !((Surface) pair.first).equals(surface) || !((C1915OooOOo0) this.currentSurfaceAndSize.second).equals(oooOOo0)) {
            this.currentSurfaceAndSize = Pair.create(surface, oooOOo0);
            oooOOo0.Wja3o2vx62();
        }
    }
}
