package oOOO0O0O.o000o00O;

import android.view.animation.AnimationUtils;

/* renamed from: oOOO0O0O.o000o00O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1585HISPj7KHQ7 {
    private long mDeltaTime = 0;
    private int mDeltaX = 0;
    private int mDeltaY = 0;
    private int mEffectiveRampDown;
    private int mRampDownDuration;
    private int mRampUpDuration;
    private long mStartTime = Long.MIN_VALUE;
    private long mStopTime = -1;
    private float mStopValue;
    private float mTargetVelocityX;
    private float mTargetVelocityY;

    public final int BsUTWEAMAI() {
        float f = this.mTargetVelocityY;
        return (int) (f / Math.abs(f));
    }

    public final float DxDJysLV5r(long j) {
        long j2 = this.mStartTime;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.mStopTime;
        if (j3 < 0 || j < j3) {
            return C1591Wja3o2vx62.eyd3OXAZgV(((float) (j - j2)) / ((float) this.mRampUpDuration), 0.0f, 1.0f) * 0.5f;
        }
        float f = this.mStopValue;
        return (C1591Wja3o2vx62.eyd3OXAZgV(((float) (j - j3)) / ((float) this.mEffectiveRampDown), 0.0f, 1.0f) * f) + (1.0f - f);
    }

    public final void HISPj7KHQ7() {
        if (this.mDeltaTime != 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float DxDJysLV5r = DxDJysLV5r(currentAnimationTimeMillis);
            this.mDeltaTime = currentAnimationTimeMillis;
            float f = ((float) (currentAnimationTimeMillis - this.mDeltaTime)) * ((DxDJysLV5r * 4.0f) + (-4.0f * DxDJysLV5r * DxDJysLV5r));
            this.mDeltaX = (int) (this.mTargetVelocityX * f);
            this.mDeltaY = (int) (f * this.mTargetVelocityY);
            return;
        }
        throw new RuntimeException("Cannot compute scroll delta before calling start()");
    }

    public final void OooO00o(float f, float f2) {
        this.mTargetVelocityX = f;
        this.mTargetVelocityY = f2;
    }

    public final void OooO0O0() {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.mStartTime = currentAnimationTimeMillis;
        this.mStopTime = -1;
        this.mDeltaTime = currentAnimationTimeMillis;
        this.mStopValue = 0.5f;
        this.mDeltaX = 0;
        this.mDeltaY = 0;
    }

    public final void OyIbF7L6XB() {
        this.mRampUpDuration = 500;
    }

    public final boolean R7N8DF4OVS() {
        return this.mStopTime > 0 && AnimationUtils.currentAnimationTimeMillis() > this.mStopTime + ((long) this.mEffectiveRampDown);
    }

    public final void SJowARcXwM() {
        this.mRampDownDuration = 500;
    }

    public final int Wja3o2vx62() {
        return this.mDeltaY;
    }

    public final void cWbN6pumKk() {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i = (int) (currentAnimationTimeMillis - this.mStartTime);
        int i2 = this.mRampDownDuration;
        if (i > i2) {
            i = i2;
        } else if (i < 0) {
            i = 0;
        }
        this.mEffectiveRampDown = i;
        this.mStopValue = DxDJysLV5r(currentAnimationTimeMillis);
        this.mStopTime = currentAnimationTimeMillis;
    }

    public final void eyd3OXAZgV() {
        Math.abs(this.mTargetVelocityX);
    }
}
