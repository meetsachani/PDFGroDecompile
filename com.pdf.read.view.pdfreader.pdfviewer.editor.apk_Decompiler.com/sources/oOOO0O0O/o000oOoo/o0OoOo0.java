package oOOO0O0O.o000Oooo;

import android.view.animation.Interpolator;

public abstract class o0OoOo0 {
    private float mAlpha;
    private final long mDurationMillis;
    private float mFraction;
    private final Interpolator mInterpolator;
    private final int mTypeMask;

    public o0OoOo0(int i, Interpolator interpolator, long j) {
        this.mTypeMask = i;
        this.mInterpolator = interpolator;
        this.mDurationMillis = j;
    }

    public void DxDJysLV5r(float f) {
        this.mFraction = f;
    }

    public long HISPj7KHQ7() {
        return this.mDurationMillis;
    }

    public float Wja3o2vx62() {
        Interpolator interpolator = this.mInterpolator;
        return interpolator != null ? interpolator.getInterpolation(this.mFraction) : this.mFraction;
    }

    public int eyd3OXAZgV() {
        return this.mTypeMask;
    }
}
