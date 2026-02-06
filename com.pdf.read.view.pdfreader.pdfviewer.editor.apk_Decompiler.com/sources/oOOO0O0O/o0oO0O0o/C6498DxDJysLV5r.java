package oOOO0O0O.o0oo0O0o;

import android.view.animation.Interpolator;

/* renamed from: oOOO0O0O.o0oo0O0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6498DxDJysLV5r implements Interpolator {
    private final float mHalfValidRange = 0.19999999f;
    private final float mInvValidRange = 2.5000002f;
    private final float mThreshold = 0.3f;

    public final float getInterpolation(float f) {
        return Math.abs(f - 0.5f) < this.mHalfValidRange ? (f - this.mThreshold) * this.mInvValidRange : f < 0.5f ? 0.0f : 1.0f;
    }
}
