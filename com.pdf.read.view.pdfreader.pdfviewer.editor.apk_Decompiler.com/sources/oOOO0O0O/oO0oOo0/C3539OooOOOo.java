package oOOO0O0O.oo0oOO0;

import android.media.MediaFormat;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Iterator;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1917OooOo0;
import oOOO0O0O.o00O00O.OooOO0O;
import oOOO0O0O.o00O00o0.C1973OooOoO0;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.oo0oOO0.OooOOOo  reason: case insensitive filesystem */
public final class C3539OooOOOo {
    private final OooOOOO frameRenderer;
    private long lastPresentationTimeUs = C.TIME_UNSET;
    private long outputStreamOffsetUs;
    private C1907OooooOO pendingOutputVideoSize;
    private final OooOO0O presentationTimestampsUs = new OooOO0O();
    private C1907OooooOO reportedVideoSize = C1907OooooOO.BsUTWEAMAI;
    private final C1917OooOo0 streamOffsets = new C1917OooOo0();
    private final OooOO0 videoFrameReleaseControl;
    private final C3537OooO0oo videoFrameReleaseInfo = new C3537OooO0oo();
    private final C1917OooOo0 videoSizeChanges = new C1917OooOo0();

    public C3539OooOOOo(C3471R7N8DF4OVS r7n8df4ovs, OooOO0 oooOO0) {
        this.frameRenderer = r7n8df4ovs;
        this.videoFrameReleaseControl = oooOO0;
    }

    public final void DxDJysLV5r(float f) {
        C8253OooO0Oo.OooO0oo(f > 0.0f);
        this.videoFrameReleaseControl.OooO0o(f);
    }

    public final void HISPj7KHQ7() {
        this.presentationTimestampsUs.HISPj7KHQ7();
        this.lastPresentationTimeUs = C.TIME_UNSET;
        boolean z = false;
        if (this.streamOffsets.cWbN6pumKk() > 0) {
            C1917OooOo0 oooOo0 = this.streamOffsets;
            C8253OooO0Oo.OooO0oo(oooOo0.cWbN6pumKk() > 0);
            while (oooOo0.cWbN6pumKk() > 1) {
                oooOo0.DxDJysLV5r();
            }
            Object DxDJysLV5r = oooOo0.DxDJysLV5r();
            DxDJysLV5r.getClass();
            this.streamOffsets.HISPj7KHQ7(0, (Long) DxDJysLV5r);
        }
        if (this.pendingOutputVideoSize != null) {
            this.videoSizeChanges.Wja3o2vx62();
        } else if (this.videoSizeChanges.cWbN6pumKk() > 0) {
            C1917OooOo0 oooOo02 = this.videoSizeChanges;
            if (oooOo02.cWbN6pumKk() > 0) {
                z = true;
            }
            C8253OooO0Oo.OooO0oo(z);
            while (oooOo02.cWbN6pumKk() > 1) {
                oooOo02.DxDJysLV5r();
            }
            Object DxDJysLV5r2 = oooOo02.DxDJysLV5r();
            DxDJysLV5r2.getClass();
            this.pendingOutputVideoSize = (C1907OooooOO) DxDJysLV5r2;
        }
    }

    public final boolean Wja3o2vx62(long j) {
        long j2 = this.lastPresentationTimeUs;
        return j2 != C.TIME_UNSET && j2 >= j;
    }

    public final void eyd3OXAZgV(long j, long j2) {
        if (!this.presentationTimestampsUs.eyd3OXAZgV()) {
            long Wja3o2vx62 = this.presentationTimestampsUs.Wja3o2vx62();
            Long l = (Long) this.streamOffsets.BsUTWEAMAI(Wja3o2vx62);
            if (!(l == null || l.longValue() == this.outputStreamOffsetUs)) {
                this.outputStreamOffsetUs = l.longValue();
                this.videoFrameReleaseControl.BsUTWEAMAI(2);
            }
            int Wja3o2vx622 = this.videoFrameReleaseControl.Wja3o2vx62(Wja3o2vx62, j, j2, this.outputStreamOffsetUs, false, this.videoFrameReleaseInfo);
            boolean z = true;
            if (Wja3o2vx622 == 0 || Wja3o2vx622 == 1) {
                this.lastPresentationTimeUs = Wja3o2vx62;
                if (Wja3o2vx622 != 0) {
                    z = false;
                }
                long DxDJysLV5r = this.presentationTimestampsUs.DxDJysLV5r();
                C1907OooooOO oooooOO = (C1907OooooOO) this.videoSizeChanges.BsUTWEAMAI(DxDJysLV5r);
                if (oooooOO != null && !oooooOO.equals(C1907OooooOO.BsUTWEAMAI) && !oooooOO.equals(this.reportedVideoSize)) {
                    this.reportedVideoSize = oooooOO;
                    C3471R7N8DF4OVS r7n8df4ovs = (C3471R7N8DF4OVS) this.frameRenderer;
                    r7n8df4ovs.getClass();
                    oOOO0O0O.o00O000.OooOO0O oooOO0O = new oOOO0O0O.o00O000.OooOO0O();
                    oooOO0O.o00O0O(oooooOO.HISPj7KHQ7);
                    oooOO0O.Oooo(oooooOO.Wja3o2vx62);
                    oooOO0O.OooooOo("video/raw");
                    Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(oooOO0O);
                    SJowARcXwM sJowARcXwM = (SJowARcXwM) r7n8df4ovs.o0000OO;
                    sJowARcXwM.outputFormat = wja3o2vx62;
                    Iterator it2 = sJowARcXwM.listeners.iterator();
                    while (it2.hasNext()) {
                        ((cWbN6pumKk) it2.next()).R7N8DF4OVS(oooooOO);
                    }
                }
                if (!z) {
                    this.videoFrameReleaseInfo.getClass();
                }
                OooOOOO oooOOOO = this.frameRenderer;
                boolean cWbN6pumKk = this.videoFrameReleaseControl.cWbN6pumKk();
                SJowARcXwM sJowARcXwM2 = (SJowARcXwM) ((C3471R7N8DF4OVS) oooOOOO).o0000OO;
                if (cWbN6pumKk && sJowARcXwM2.currentSurfaceAndSize != null) {
                    Iterator it3 = sJowARcXwM2.listeners.iterator();
                    while (it3.hasNext()) {
                        ((cWbN6pumKk) it3.next()).DxDJysLV5r();
                    }
                }
                if (sJowARcXwM2.videoFrameMetadataListener != null) {
                    Wja3o2vx62 wja3o2vx622 = sJowARcXwM2.outputFormat == null ? new Wja3o2vx62(new oOOO0O0O.o00O000.OooOO0O()) : sJowARcXwM2.outputFormat;
                    C3536OooO0oO OooO00o = sJowARcXwM2.videoFrameMetadataListener;
                    ((C1914OooOOo) sJowARcXwM2.clock).getClass();
                    ((C1973OooOoO0) OooO00o).BsUTWEAMAI(DxDJysLV5r, System.nanoTime(), wja3o2vx622, (MediaFormat) null);
                }
                C8253OooO0Oo.OooOOOO((Object) null);
                throw null;
            } else if (Wja3o2vx622 == 2 || Wja3o2vx622 == 3 || Wja3o2vx622 == 4) {
                this.lastPresentationTimeUs = Wja3o2vx62;
                this.presentationTimestampsUs.DxDJysLV5r();
                Iterator it4 = ((SJowARcXwM) ((C3471R7N8DF4OVS) this.frameRenderer).o0000OO).listeners.iterator();
                while (it4.hasNext()) {
                    ((cWbN6pumKk) it4.next()).BsUTWEAMAI();
                }
                C8253OooO0Oo.OooOOOO((Object) null);
                throw null;
            } else if (Wja3o2vx622 != 5) {
                throw new IllegalStateException(String.valueOf(Wja3o2vx622));
            }
        }
    }
}
