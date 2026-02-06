package oOOO0O0O.o00O000;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o00O000.OooOo0  reason: case insensitive filesystem */
public final class C1875OooOo0 {
    /* access modifiers changed from: private */
    public long maxOffsetMs;
    /* access modifiers changed from: private */
    public float maxPlaybackSpeed;
    /* access modifiers changed from: private */
    public long minOffsetMs;
    /* access modifiers changed from: private */
    public float minPlaybackSpeed;
    /* access modifiers changed from: private */
    public long targetOffsetMs;

    public C1875OooOo0() {
        this.targetOffsetMs = C.TIME_UNSET;
        this.minOffsetMs = C.TIME_UNSET;
        this.maxOffsetMs = C.TIME_UNSET;
        this.minPlaybackSpeed = -3.4028235E38f;
        this.maxPlaybackSpeed = -3.4028235E38f;
    }

    public final void OooO00o(long j) {
        this.targetOffsetMs = j;
    }

    public final void OyIbF7L6XB(float f) {
        this.minPlaybackSpeed = f;
    }

    public final void R7N8DF4OVS(long j) {
        this.maxOffsetMs = j;
    }

    public final void SJowARcXwM(long j) {
        this.minOffsetMs = j;
    }

    public final void cWbN6pumKk(float f) {
        this.maxPlaybackSpeed = f;
    }

    public C1875OooOo0(C1876OooOo0O oooOo0O) {
        this.targetOffsetMs = oooOo0O.HISPj7KHQ7;
        this.minOffsetMs = oooOo0O.Wja3o2vx62;
        this.maxOffsetMs = oooOo0O.eyd3OXAZgV;
        this.minPlaybackSpeed = oooOo0O.DxDJysLV5r;
        this.maxPlaybackSpeed = oooOo0O.BsUTWEAMAI;
    }
}
