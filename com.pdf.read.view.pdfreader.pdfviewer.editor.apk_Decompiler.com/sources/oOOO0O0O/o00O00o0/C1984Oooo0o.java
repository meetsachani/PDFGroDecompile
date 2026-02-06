package oOOO0O0O.o00O00o0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.Oooo0o  reason: case insensitive filesystem */
public final class C1984Oooo0o {
    /* access modifiers changed from: private */
    public long lastRebufferRealtimeMs;
    /* access modifiers changed from: private */
    public long playbackPositionUs;
    /* access modifiers changed from: private */
    public float playbackSpeed;

    public C1984Oooo0o() {
        this.playbackPositionUs = C.TIME_UNSET;
        this.playbackSpeed = -3.4028235E38f;
        this.lastRebufferRealtimeMs = C.TIME_UNSET;
    }

    public final void BsUTWEAMAI(long j) {
        this.playbackPositionUs = j;
    }

    public final void DxDJysLV5r(long j) {
        C8253OooO0Oo.OooO0oo(j >= 0 || j == C.TIME_UNSET);
        this.lastRebufferRealtimeMs = j;
    }

    public final void R7N8DF4OVS(float f) {
        C8253OooO0Oo.OooO0oo(f > 0.0f || f == -3.4028235E38f);
        this.playbackSpeed = f;
    }

    public C1984Oooo0o(C1986Oooo0oO oooo0oO) {
        this.playbackPositionUs = oooo0oO.HISPj7KHQ7;
        this.playbackSpeed = oooo0oO.Wja3o2vx62;
        this.lastRebufferRealtimeMs = oooo0oO.eyd3OXAZgV;
    }
}
