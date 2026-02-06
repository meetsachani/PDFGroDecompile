package oOOO0O0O.o0OOo0O;

import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.OooO0Oo  reason: case insensitive filesystem */
public final class C4145OooO0Oo {
    private float fallbackMaxPlaybackSpeed = 1.03f;
    private float fallbackMinPlaybackSpeed = 0.97f;
    private long maxLiveOffsetErrorUsForUnitSpeed = C4650Oooo0o0.OooOo00(20);
    private float minPossibleLiveOffsetSmoothingFactor = 0.999f;
    private long minUpdateIntervalMs = 1000;
    private float proportionalControlFactorUs = 1.0E-7f;
    private long targetLiveOffsetIncrementOnRebufferUs = C4650Oooo0o0.OooOo00(500);

    public final C4147OooO0o0 HISPj7KHQ7() {
        return new C4147OooO0o0(this.fallbackMinPlaybackSpeed, this.fallbackMaxPlaybackSpeed, this.minUpdateIntervalMs, this.proportionalControlFactorUs, this.maxLiveOffsetErrorUsForUnitSpeed, this.targetLiveOffsetIncrementOnRebufferUs, this.minPossibleLiveOffsetSmoothingFactor);
    }
}
