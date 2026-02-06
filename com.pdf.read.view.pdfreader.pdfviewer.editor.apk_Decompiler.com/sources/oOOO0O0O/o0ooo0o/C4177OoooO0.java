package oOOO0O0O.o0OOo0O;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o0OOo0O.OoooO0  reason: case insensitive filesystem */
public final class C4177OoooO0 {
    private long maxOffsetMs;
    private float maxPlaybackSpeed;
    private long minOffsetMs;
    private float minPlaybackSpeed;
    private long targetOffsetMs;

    public C4177OoooO0() {
        this.targetOffsetMs = C.TIME_UNSET;
        this.minOffsetMs = C.TIME_UNSET;
        this.maxOffsetMs = C.TIME_UNSET;
        this.minPlaybackSpeed = -3.4028235E38f;
        this.maxPlaybackSpeed = -3.4028235E38f;
    }

    public final void BsUTWEAMAI(float f) {
        this.minPlaybackSpeed = f;
    }

    public final void DxDJysLV5r(long j) {
        this.minOffsetMs = j;
    }

    public final C4179OoooO0O HISPj7KHQ7() {
        return new C4179OoooO0O(this.targetOffsetMs, this.minOffsetMs, this.maxOffsetMs, this.minPlaybackSpeed, this.maxPlaybackSpeed);
    }

    public final void R7N8DF4OVS(long j) {
        this.targetOffsetMs = j;
    }

    public final void Wja3o2vx62(long j) {
        this.maxOffsetMs = j;
    }

    public final void eyd3OXAZgV(float f) {
        this.maxPlaybackSpeed = f;
    }

    public C4177OoooO0(C4179OoooO0O ooooO0O) {
        this.targetOffsetMs = ooooO0O.o0000OO0;
        this.minOffsetMs = ooooO0O.o0000OO;
        this.maxOffsetMs = ooooO0O.o0000OOO;
        this.minPlaybackSpeed = ooooO0O.o0000OOo;
        this.maxPlaybackSpeed = ooooO0O.o0000Oo0;
    }
}
