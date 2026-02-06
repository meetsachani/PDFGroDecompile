package oOOO0O0O.o000oo0O;

import android.os.Looper;
import android.util.AndroidRuntimeException;

public final class OooO00o extends SJowARcXwM {
    private static final float UNSET = Float.MAX_VALUE;
    private boolean mEndRequested = false;
    private float mPendingPosition = UNSET;
    private OooO0O0 mSpring = null;

    public OooO00o(Object obj, OyIbF7L6XB oyIbF7L6XB) {
        super(obj, oyIbF7L6XB);
    }

    public final void BsUTWEAMAI(float f) {
        if (this.R7N8DF4OVS) {
            this.mPendingPosition = f;
            return;
        }
        if (this.mSpring == null) {
            this.mSpring = new OooO0O0(f);
        }
        this.mSpring.DxDJysLV5r(f);
        OooO0O0 oooO0O0 = this.mSpring;
        if (oooO0O0 != null) {
            double HISPj7KHQ7 = (double) oooO0O0.HISPj7KHQ7();
            if (HISPj7KHQ7 <= ((double) UNSET)) {
                float f2 = this.cWbN6pumKk;
                if (HISPj7KHQ7 >= ((double) f2)) {
                    this.mSpring.R7N8DF4OVS((double) Wja3o2vx62());
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.R7N8DF4OVS;
                        if (!z && !z) {
                            this.R7N8DF4OVS = true;
                            if (!this.eyd3OXAZgV) {
                                this.Wja3o2vx62 = this.BsUTWEAMAI.HISPj7KHQ7(this.DxDJysLV5r);
                            }
                            float f3 = this.Wja3o2vx62;
                            if (f3 > UNSET || f3 < f2) {
                                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                            }
                            ThreadLocal threadLocal = BsUTWEAMAI.Wja3o2vx62;
                            if (threadLocal.get() == null) {
                                threadLocal.set(new BsUTWEAMAI());
                            }
                            ((BsUTWEAMAI) threadLocal.get()).HISPj7KHQ7(this);
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public final boolean DxDJysLV5r(long j) {
        if (this.mEndRequested) {
            float f = this.mPendingPosition;
            if (f != UNSET) {
                this.mSpring.DxDJysLV5r(f);
                this.mPendingPosition = UNSET;
            }
            this.Wja3o2vx62 = this.mSpring.HISPj7KHQ7();
            this.HISPj7KHQ7 = 0.0f;
            this.mEndRequested = false;
            return true;
        }
        if (this.mPendingPosition != UNSET) {
            this.mSpring.getClass();
            long j2 = j / 2;
            cWbN6pumKk cWbN6pumKk = this.mSpring.cWbN6pumKk((double) this.Wja3o2vx62, (double) this.HISPj7KHQ7, j2);
            this.mSpring.DxDJysLV5r(this.mPendingPosition);
            this.mPendingPosition = UNSET;
            cWbN6pumKk cWbN6pumKk2 = this.mSpring.cWbN6pumKk((double) cWbN6pumKk.HISPj7KHQ7, (double) cWbN6pumKk.Wja3o2vx62, j2);
            this.Wja3o2vx62 = cWbN6pumKk2.HISPj7KHQ7;
            this.HISPj7KHQ7 = cWbN6pumKk2.Wja3o2vx62;
        } else {
            cWbN6pumKk cWbN6pumKk3 = this.mSpring.cWbN6pumKk((double) this.Wja3o2vx62, (double) this.HISPj7KHQ7, j);
            this.Wja3o2vx62 = cWbN6pumKk3.HISPj7KHQ7;
            this.HISPj7KHQ7 = cWbN6pumKk3.Wja3o2vx62;
        }
        float max = Math.max(this.Wja3o2vx62, this.cWbN6pumKk);
        this.Wja3o2vx62 = max;
        float min = Math.min(max, UNSET);
        this.Wja3o2vx62 = min;
        if (!this.mSpring.Wja3o2vx62(min, this.HISPj7KHQ7)) {
            return false;
        }
        this.Wja3o2vx62 = this.mSpring.HISPj7KHQ7();
        this.HISPj7KHQ7 = 0.0f;
        return true;
    }

    public final void R7N8DF4OVS(OooO0O0 oooO0O0) {
        this.mSpring = oooO0O0;
    }

    public final void cWbN6pumKk() {
        if (this.mSpring.Wja3o2vx62 <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        } else if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (this.R7N8DF4OVS) {
            this.mEndRequested = true;
        }
    }
}
