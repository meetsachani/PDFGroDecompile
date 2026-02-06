package oOOO0O0O.o00ooO0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo0o0.C3294DxDJysLV5r;

/* renamed from: oOOO0O0O.o00ooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public class C3312HISPj7KHQ7 {
    private static final float UNSET_FLOAT = -3987645.8f;
    private static final int UNSET_INT = 784923401;
    public final Interpolator BsUTWEAMAI;
    public final Interpolator DxDJysLV5r;
    public final Object HISPj7KHQ7;
    public PointF OyIbF7L6XB;
    public final float R7N8DF4OVS;
    public PointF SJowARcXwM;
    public Object Wja3o2vx62;
    public Float cWbN6pumKk;
    private final C3203cWbN6pumKk composition;
    private float endProgress;
    private float endValueFloat;
    private int endValueInt;
    public final Interpolator eyd3OXAZgV;
    private float startProgress;
    private float startValueFloat;
    private int startValueInt;

    public C3312HISPj7KHQ7(C3203cWbN6pumKk cwbn6pumkk, Object obj, Object obj2, Interpolator interpolator, float f, Float f2) {
        this.startValueFloat = UNSET_FLOAT;
        this.endValueFloat = UNSET_FLOAT;
        this.startValueInt = UNSET_INT;
        this.endValueInt = UNSET_INT;
        this.startProgress = Float.MIN_VALUE;
        this.endProgress = Float.MIN_VALUE;
        this.SJowARcXwM = null;
        this.OyIbF7L6XB = null;
        this.composition = cwbn6pumkk;
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
        this.eyd3OXAZgV = interpolator;
        this.DxDJysLV5r = null;
        this.BsUTWEAMAI = null;
        this.R7N8DF4OVS = f;
        this.cWbN6pumKk = f2;
    }

    public final float BsUTWEAMAI() {
        if (this.startValueFloat == UNSET_FLOAT) {
            this.startValueFloat = ((Float) this.HISPj7KHQ7).floatValue();
        }
        return this.startValueFloat;
    }

    public final float DxDJysLV5r() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return 0.0f;
        }
        if (this.startProgress == Float.MIN_VALUE) {
            this.startProgress = (this.R7N8DF4OVS - cwbn6pumkk.OooO0oO()) / this.composition.BsUTWEAMAI();
        }
        return this.startProgress;
    }

    public final float HISPj7KHQ7() {
        if (this.composition == null) {
            return 1.0f;
        }
        if (this.endProgress == Float.MIN_VALUE) {
            if (this.cWbN6pumKk == null) {
                this.endProgress = 1.0f;
            } else {
                float DxDJysLV5r2 = DxDJysLV5r();
                this.endProgress = (float) (((double) DxDJysLV5r2) + (((double) (this.cWbN6pumKk.floatValue() - this.R7N8DF4OVS)) / ((double) this.composition.BsUTWEAMAI())));
            }
        }
        return this.endProgress;
    }

    public final int R7N8DF4OVS() {
        if (this.startValueInt == UNSET_INT) {
            this.startValueInt = ((Integer) this.HISPj7KHQ7).intValue();
        }
        return this.startValueInt;
    }

    public final float Wja3o2vx62() {
        if (this.endValueFloat == UNSET_FLOAT) {
            this.endValueFloat = ((Float) this.Wja3o2vx62).floatValue();
        }
        return this.endValueFloat;
    }

    public final boolean cWbN6pumKk() {
        return this.eyd3OXAZgV == null && this.DxDJysLV5r == null && this.BsUTWEAMAI == null;
    }

    public final int eyd3OXAZgV() {
        if (this.endValueInt == UNSET_INT) {
            this.endValueInt = ((Integer) this.Wja3o2vx62).intValue();
        }
        return this.endValueInt;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.HISPj7KHQ7 + ", endValue=" + this.Wja3o2vx62 + ", startFrame=" + this.R7N8DF4OVS + ", endFrame=" + this.cWbN6pumKk + ", interpolator=" + this.eyd3OXAZgV + '}';
    }

    public C3312HISPj7KHQ7(C3203cWbN6pumKk cwbn6pumkk, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f) {
        this.startValueFloat = UNSET_FLOAT;
        this.endValueFloat = UNSET_FLOAT;
        this.startValueInt = UNSET_INT;
        this.endValueInt = UNSET_INT;
        this.startProgress = Float.MIN_VALUE;
        this.endProgress = Float.MIN_VALUE;
        this.SJowARcXwM = null;
        this.OyIbF7L6XB = null;
        this.composition = cwbn6pumkk;
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
        this.eyd3OXAZgV = null;
        this.DxDJysLV5r = interpolator;
        this.BsUTWEAMAI = interpolator2;
        this.R7N8DF4OVS = f;
        this.cWbN6pumKk = null;
    }

    public C3312HISPj7KHQ7(C3203cWbN6pumKk cwbn6pumkk, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.startValueFloat = UNSET_FLOAT;
        this.endValueFloat = UNSET_FLOAT;
        this.startValueInt = UNSET_INT;
        this.endValueInt = UNSET_INT;
        this.startProgress = Float.MIN_VALUE;
        this.endProgress = Float.MIN_VALUE;
        this.SJowARcXwM = null;
        this.OyIbF7L6XB = null;
        this.composition = cwbn6pumkk;
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
        this.eyd3OXAZgV = interpolator;
        this.DxDJysLV5r = interpolator2;
        this.BsUTWEAMAI = interpolator3;
        this.R7N8DF4OVS = f;
        this.cWbN6pumKk = f2;
    }

    public C3312HISPj7KHQ7(Object obj) {
        this.startValueFloat = UNSET_FLOAT;
        this.endValueFloat = UNSET_FLOAT;
        this.startValueInt = UNSET_INT;
        this.endValueInt = UNSET_INT;
        this.startProgress = Float.MIN_VALUE;
        this.endProgress = Float.MIN_VALUE;
        this.SJowARcXwM = null;
        this.OyIbF7L6XB = null;
        this.composition = null;
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = null;
        this.DxDJysLV5r = null;
        this.BsUTWEAMAI = null;
        this.R7N8DF4OVS = Float.MIN_VALUE;
        this.cWbN6pumKk = Float.valueOf(Float.MAX_VALUE);
    }

    public C3312HISPj7KHQ7(C3294DxDJysLV5r dxDJysLV5r, C3294DxDJysLV5r dxDJysLV5r2) {
        this.startValueFloat = UNSET_FLOAT;
        this.endValueFloat = UNSET_FLOAT;
        this.startValueInt = UNSET_INT;
        this.endValueInt = UNSET_INT;
        this.startProgress = Float.MIN_VALUE;
        this.endProgress = Float.MIN_VALUE;
        this.SJowARcXwM = null;
        this.OyIbF7L6XB = null;
        this.composition = null;
        this.HISPj7KHQ7 = dxDJysLV5r;
        this.Wja3o2vx62 = dxDJysLV5r2;
        this.eyd3OXAZgV = null;
        this.DxDJysLV5r = null;
        this.BsUTWEAMAI = null;
        this.R7N8DF4OVS = Float.MIN_VALUE;
        this.cWbN6pumKk = Float.valueOf(Float.MAX_VALUE);
    }
}
