package oOOO0O0O.o00O00o0;

import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class OooO0O0 {
    private float fallbackMaxPlaybackSpeed = 1.03f;
    private float fallbackMinPlaybackSpeed = 0.97f;
    private long maxLiveOffsetErrorUsForUnitSpeed = C1919OooOo0o.OooOo0O(20);
    private float minPossibleLiveOffsetSmoothingFactor = 0.999f;
    private long minUpdateIntervalMs = 1000;
    private float proportionalControlFactorUs = 1.0E-7f;
    private long targetLiveOffsetIncrementOnRebufferUs = C1919OooOo0o.OooOo0O(500);

    public final OooO0OO HISPj7KHQ7() {
        return new OooO0OO(this.fallbackMinPlaybackSpeed, this.fallbackMaxPlaybackSpeed, this.minUpdateIntervalMs, this.proportionalControlFactorUs, this.maxLiveOffsetErrorUsForUnitSpeed, this.targetLiveOffsetIncrementOnRebufferUs, this.minPossibleLiveOffsetSmoothingFactor);
    }
}
