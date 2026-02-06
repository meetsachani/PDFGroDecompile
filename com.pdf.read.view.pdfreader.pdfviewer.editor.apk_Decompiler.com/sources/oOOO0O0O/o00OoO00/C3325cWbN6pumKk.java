package oOOO0O0O.o00ooO00;

import android.view.Choreographer;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00ooO00.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3325cWbN6pumKk extends C3317HISPj7KHQ7 implements Choreographer.FrameCallback {
    private C3203cWbN6pumKk composition;
    private float frame = 0.0f;
    private float frameRaw = 0.0f;
    private long lastFrameTimeNs = 0;
    private float maxFrame = 2.14748365E9f;
    private float minFrame = -2.14748365E9f;
    public boolean o0000OO0 = false;
    private int repeatCount = 0;
    private float speed = 1.0f;
    private boolean speedReversedForRepeatMode = false;
    private boolean useCompositionFrameRate = false;

    public final void OooO(C3203cWbN6pumKk cwbn6pumkk) {
        boolean z = this.composition == null;
        this.composition = cwbn6pumkk;
        if (z) {
            OooOO0o(Math.max(this.minFrame, cwbn6pumkk.OooO0oO()), Math.min(this.maxFrame, cwbn6pumkk.R7N8DF4OVS()));
        } else {
            OooOO0o((float) ((int) cwbn6pumkk.OooO0oO()), (float) ((int) cwbn6pumkk.R7N8DF4OVS()));
        }
        float f = this.frame;
        this.frame = 0.0f;
        this.frameRaw = 0.0f;
        OooOO0((float) ((int) f));
        cWbN6pumKk();
    }

    public final float OooO00o() {
        return this.frame;
    }

    public final float OooO0O0() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return 0.0f;
        }
        float f = this.maxFrame;
        return f == 2.14748365E9f ? cwbn6pumkk.R7N8DF4OVS() : f;
    }

    public final float OooO0OO() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return 0.0f;
        }
        float f = this.minFrame;
        return f == -2.14748365E9f ? cwbn6pumkk.OooO0oO() : f;
    }

    public final float OooO0Oo() {
        return this.speed;
    }

    public final void OooO0o() {
        this.o0000OO0 = true;
        R7N8DF4OVS(OooO0o0());
        OooOO0((float) ((int) (OooO0o0() ? OooO0O0() : OooO0OO())));
        this.lastFrameTimeNs = 0;
        this.repeatCount = 0;
        if (this.o0000OO0) {
            OooO0oO(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public final boolean OooO0o0() {
        return this.speed < 0.0f;
    }

    public final void OooO0oO(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.o0000OO0 = false;
        }
    }

    public final void OooO0oo() {
        this.o0000OO0 = true;
        OooO0oO(false);
        Choreographer.getInstance().postFrameCallback(this);
        this.lastFrameTimeNs = 0;
        if (OooO0o0() && this.frame == OooO0OO()) {
            OooOO0(OooO0O0());
        } else if (!OooO0o0() && this.frame == OooO0O0()) {
            OooOO0(OooO0OO());
        }
        BsUTWEAMAI();
    }

    public final void OooOO0(float f) {
        if (this.frameRaw != f) {
            float Wja3o2vx62 = C3321OyIbF7L6XB.Wja3o2vx62(f, OooO0OO(), OooO0O0());
            this.frameRaw = Wja3o2vx62;
            if (this.useCompositionFrameRate) {
                Wja3o2vx62 = (float) Math.floor((double) Wja3o2vx62);
            }
            this.frame = Wja3o2vx62;
            this.lastFrameTimeNs = 0;
            cWbN6pumKk();
        }
    }

    public final void OooOO0O(float f) {
        OooOO0o(this.minFrame, f);
    }

    public final void OooOO0o(float f, float f2) {
        if (f <= f2) {
            C3203cWbN6pumKk cwbn6pumkk = this.composition;
            float OooO0oO = cwbn6pumkk == null ? -3.4028235E38f : cwbn6pumkk.OooO0oO();
            C3203cWbN6pumKk cwbn6pumkk2 = this.composition;
            float R7N8DF4OVS = cwbn6pumkk2 == null ? Float.MAX_VALUE : cwbn6pumkk2.R7N8DF4OVS();
            float Wja3o2vx62 = C3321OyIbF7L6XB.Wja3o2vx62(f, OooO0oO, R7N8DF4OVS);
            float Wja3o2vx622 = C3321OyIbF7L6XB.Wja3o2vx62(f2, OooO0oO, R7N8DF4OVS);
            if (Wja3o2vx62 != this.minFrame || Wja3o2vx622 != this.maxFrame) {
                this.minFrame = Wja3o2vx62;
                this.maxFrame = Wja3o2vx622;
                OooOO0((float) ((int) C3321OyIbF7L6XB.Wja3o2vx62(this.frame, Wja3o2vx62, Wja3o2vx622)));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f2 + ")");
    }

    public final void OooOOO(float f) {
        this.speed = f;
    }

    public final void OooOOO0(int i) {
        OooOO0o((float) i, (float) ((int) this.maxFrame));
    }

    public final void OooOOOO(boolean z) {
        this.useCompositionFrameRate = z;
    }

    public final float OyIbF7L6XB() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return 0.0f;
        }
        return (this.frame - cwbn6pumkk.OooO0oO()) / (this.composition.R7N8DF4OVS() - this.composition.OooO0oO());
    }

    public final void SJowARcXwM() {
        this.composition = null;
        this.minFrame = -2.14748365E9f;
        this.maxFrame = 2.14748365E9f;
    }

    public final void cancel() {
        super.HISPj7KHQ7();
        Wja3o2vx62(OooO0o0());
        OooO0oO(true);
    }

    public final void doFrame(long j) {
        boolean z = false;
        if (this.o0000OO0) {
            OooO0oO(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        if (this.composition != null && this.o0000OO0) {
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.HISPj7KHQ7("LottieValueAnimator#doFrame");
            }
            long j2 = this.lastFrameTimeNs;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            C3203cWbN6pumKk cwbn6pumkk = this.composition;
            float OyIbF7L6XB = ((float) j3) / (cwbn6pumkk == null ? Float.MAX_VALUE : (1.0E9f / cwbn6pumkk.OyIbF7L6XB()) / Math.abs(this.speed));
            float f = this.frameRaw;
            if (OooO0o0()) {
                OyIbF7L6XB = -OyIbF7L6XB;
            }
            float f2 = f + OyIbF7L6XB;
            float OooO0OO = OooO0OO();
            float OooO0O0 = OooO0O0();
            int i = C3321OyIbF7L6XB.HISPj7KHQ7;
            if (f2 >= OooO0OO && f2 <= OooO0O0) {
                z = true;
            }
            boolean z2 = !z;
            float f3 = this.frameRaw;
            float Wja3o2vx62 = C3321OyIbF7L6XB.Wja3o2vx62(f2, OooO0OO(), OooO0O0());
            this.frameRaw = Wja3o2vx62;
            if (this.useCompositionFrameRate) {
                Wja3o2vx62 = (float) Math.floor((double) Wja3o2vx62);
            }
            this.frame = Wja3o2vx62;
            this.lastFrameTimeNs = j;
            if (z2) {
                if (getRepeatCount() == -1 || this.repeatCount < getRepeatCount()) {
                    if (getRepeatMode() == 2) {
                        this.speedReversedForRepeatMode = !this.speedReversedForRepeatMode;
                        this.speed = -this.speed;
                    } else {
                        float OooO0O02 = OooO0o0() ? OooO0O0() : OooO0OO();
                        this.frameRaw = OooO0O02;
                        this.frame = OooO0O02;
                    }
                    this.lastFrameTimeNs = j;
                    if (!this.useCompositionFrameRate || this.frameRaw != f3) {
                        cWbN6pumKk();
                    }
                    DxDJysLV5r();
                    this.repeatCount++;
                } else {
                    float OooO0OO2 = this.speed < 0.0f ? OooO0OO() : OooO0O0();
                    this.frameRaw = OooO0OO2;
                    this.frame = OooO0OO2;
                    OooO0oO(true);
                    if (!this.useCompositionFrameRate || this.frameRaw != f3) {
                        cWbN6pumKk();
                    }
                    Wja3o2vx62(OooO0o0());
                }
            } else if (!this.useCompositionFrameRate || this.frameRaw != f3) {
                cWbN6pumKk();
            }
            if (this.composition != null) {
                float f4 = this.frame;
                if (f4 < this.minFrame || f4 > this.maxFrame) {
                    throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.minFrame), Float.valueOf(this.maxFrame), Float.valueOf(this.frame)}));
                }
            }
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("LottieValueAnimator#doFrame");
            }
        }
    }

    public final float getAnimatedFraction() {
        float OooO0OO;
        float OooO0O0;
        float OooO0OO2;
        if (this.composition == null) {
            return 0.0f;
        }
        if (OooO0o0()) {
            OooO0OO = OooO0O0() - this.frame;
            OooO0O0 = OooO0O0();
            OooO0OO2 = OooO0OO();
        } else {
            OooO0OO = this.frame - OooO0OO();
            OooO0O0 = OooO0O0();
            OooO0OO2 = OooO0OO();
        }
        return OooO0OO / (OooO0O0 - OooO0OO2);
    }

    public final Object getAnimatedValue() {
        return Float.valueOf(OyIbF7L6XB());
    }

    public final long getDuration() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return 0;
        }
        return (long) cwbn6pumkk.DxDJysLV5r();
    }

    public final boolean isRunning() {
        return this.o0000OO0;
    }

    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.speedReversedForRepeatMode) {
            this.speedReversedForRepeatMode = false;
            this.speed = -this.speed;
        }
    }
}
