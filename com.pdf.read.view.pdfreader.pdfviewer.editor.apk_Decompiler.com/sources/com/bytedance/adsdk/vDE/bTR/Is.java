package com.bytedance.adsdk.vDE.bTR;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.vDE.bTR;

public class Is<T> {
    private int Bm;
    public PointF Da;
    public final Interpolator EM;
    public final Interpolator Eq;
    public final T Is;
    private float PLq;
    public PointF VH;
    private float YWK;
    public Float bTR;
    private float eAq;
    public final Interpolator eV;
    private final bTR nO;
    public final float rJU;
    private float sWS;
    public T vDE;
    private int vZ;

    public Is(bTR btr, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.PLq = -3987645.8f;
        this.eAq = -3987645.8f;
        this.vZ = 784923401;
        this.Bm = 784923401;
        this.sWS = Float.MIN_VALUE;
        this.YWK = Float.MIN_VALUE;
        this.Da = null;
        this.VH = null;
        this.nO = btr;
        this.Is = t;
        this.vDE = t2;
        this.Eq = interpolator;
        this.EM = null;
        this.eV = null;
        this.rJU = f;
        this.bTR = f2;
    }

    public int Da() {
        if (this.vZ == 784923401) {
            this.vZ = ((Integer) this.Is).intValue();
        }
        return this.vZ;
    }

    public float EM() {
        if (this.nO == null) {
            return 1.0f;
        }
        if (this.YWK == Float.MIN_VALUE) {
            if (this.bTR == null) {
                this.YWK = 1.0f;
            } else {
                this.YWK = ((this.bTR.floatValue() - this.rJU) / this.nO.uQ()) + Eq();
            }
        }
        return this.YWK;
    }

    public float Eq() {
        bTR btr = this.nO;
        if (btr == null) {
            return 0.0f;
        }
        if (this.sWS == Float.MIN_VALUE) {
            this.sWS = (this.rJU - btr.rJU()) / this.nO.uQ();
        }
        return this.sWS;
    }

    public Is<T> Is(T t, T t2) {
        return new Is<>(t, t2);
    }

    public int VH() {
        if (this.Bm == 784923401) {
            this.Bm = ((Integer) this.vDE).intValue();
        }
        return this.Bm;
    }

    public float bTR() {
        if (this.eAq == -3987645.8f) {
            this.eAq = ((Float) this.vDE).floatValue();
        }
        return this.eAq;
    }

    public boolean eV() {
        return this.Eq == null && this.EM == null && this.eV == null;
    }

    public float rJU() {
        if (this.PLq == -3987645.8f) {
            this.PLq = ((Float) this.Is).floatValue();
        }
        return this.PLq;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.Is + ", endValue=" + this.vDE + ", startFrame=" + this.rJU + ", endFrame=" + this.bTR + ", interpolator=" + this.Eq + '}';
    }

    public boolean Is(float f) {
        return f >= Eq() && f < EM();
    }

    public Is(bTR btr, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.PLq = -3987645.8f;
        this.eAq = -3987645.8f;
        this.vZ = 784923401;
        this.Bm = 784923401;
        this.sWS = Float.MIN_VALUE;
        this.YWK = Float.MIN_VALUE;
        this.Da = null;
        this.VH = null;
        this.nO = btr;
        this.Is = t;
        this.vDE = t2;
        this.Eq = null;
        this.EM = interpolator;
        this.eV = interpolator2;
        this.rJU = f;
        this.bTR = f2;
    }

    public Is(bTR btr, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.PLq = -3987645.8f;
        this.eAq = -3987645.8f;
        this.vZ = 784923401;
        this.Bm = 784923401;
        this.sWS = Float.MIN_VALUE;
        this.YWK = Float.MIN_VALUE;
        this.Da = null;
        this.VH = null;
        this.nO = btr;
        this.Is = t;
        this.vDE = t2;
        this.Eq = interpolator;
        this.EM = interpolator2;
        this.eV = interpolator3;
        this.rJU = f;
        this.bTR = f2;
    }

    public Is(T t) {
        this.PLq = -3987645.8f;
        this.eAq = -3987645.8f;
        this.vZ = 784923401;
        this.Bm = 784923401;
        this.sWS = Float.MIN_VALUE;
        this.YWK = Float.MIN_VALUE;
        this.Da = null;
        this.VH = null;
        this.nO = null;
        this.Is = t;
        this.vDE = t;
        this.Eq = null;
        this.EM = null;
        this.eV = null;
        this.rJU = Float.MIN_VALUE;
        this.bTR = Float.valueOf(Float.MAX_VALUE);
    }

    private Is(T t, T t2) {
        this.PLq = -3987645.8f;
        this.eAq = -3987645.8f;
        this.vZ = 784923401;
        this.Bm = 784923401;
        this.sWS = Float.MIN_VALUE;
        this.YWK = Float.MIN_VALUE;
        this.Da = null;
        this.VH = null;
        this.nO = null;
        this.Is = t;
        this.vDE = t2;
        this.Eq = null;
        this.EM = null;
        this.eV = null;
        this.rJU = Float.MIN_VALUE;
        this.bTR = Float.valueOf(Float.MAX_VALUE);
    }
}
