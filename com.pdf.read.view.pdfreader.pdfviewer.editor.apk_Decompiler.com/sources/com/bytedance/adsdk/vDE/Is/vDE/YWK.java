package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.Is.eAq;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.bTR.Eq;

public class YWK {
    private Is<?, Float> Bm;
    private Is<Eq, Eq> Da;
    private final Matrix EM;
    private final Matrix Eq;
    private final Matrix Is = new Matrix();
    private EM PLq;
    private Is<Float, Float> VH;
    private Is<?, PointF> bTR;
    private EM eAq;
    private final float[] eV;
    private Is<Integer, Integer> nO;
    private Is<PointF, PointF> rJU;
    private final Matrix vDE;
    private Is<?, Float> vZ;

    public YWK(eAq eaq) {
        this.rJU = eaq.Is() == null ? null : eaq.Is().Is();
        this.bTR = eaq.vDE() == null ? null : eaq.vDE().Is();
        this.Da = eaq.Eq() == null ? null : eaq.Eq().Is();
        this.VH = eaq.EM() == null ? null : eaq.EM().Is();
        EM em = eaq.Da() == null ? null : (EM) eaq.Da().Is();
        this.PLq = em;
        if (em != null) {
            this.vDE = new Matrix();
            this.Eq = new Matrix();
            this.EM = new Matrix();
            this.eV = new float[9];
        } else {
            this.vDE = null;
            this.Eq = null;
            this.EM = null;
            this.eV = null;
        }
        this.eAq = eaq.VH() == null ? null : (EM) eaq.VH().Is();
        if (eaq.eV() != null) {
            this.nO = eaq.eV().Is();
        }
        if (eaq.rJU() != null) {
            this.vZ = eaq.rJU().Is();
        } else {
            this.vZ = null;
        }
        if (eaq.bTR() != null) {
            this.Bm = eaq.bTR().Is();
        } else {
            this.Bm = null;
        }
    }

    private void eV() {
        for (int i = 0; i < 9; i++) {
            this.eV[i] = 0.0f;
        }
    }

    public Matrix EM() {
        PointF bTR2;
        PointF bTR3;
        this.Is.reset();
        Is<?, PointF> is = this.bTR;
        if (!(is == null || (bTR3 = is.bTR()) == null)) {
            float f = bTR3.x;
            if (!(f == 0.0f && bTR3.y == 0.0f)) {
                this.Is.preTranslate(f, bTR3.y);
            }
        }
        Is<Float, Float> is2 = this.VH;
        if (is2 != null) {
            float floatValue = is2 instanceof uQ ? is2.bTR().floatValue() : ((EM) is2).VH();
            if (floatValue != 0.0f) {
                this.Is.preRotate(floatValue);
            }
        }
        EM em = this.PLq;
        if (em != null) {
            EM em2 = this.eAq;
            float cos = em2 == null ? 0.0f : (float) Math.cos(Math.toRadians((double) ((-em2.VH()) + 90.0f)));
            EM em3 = this.eAq;
            float sin = em3 == null ? 1.0f : (float) Math.sin(Math.toRadians((double) ((-em3.VH()) + 90.0f)));
            float tan = (float) Math.tan(Math.toRadians((double) em.VH()));
            eV();
            float[] fArr = this.eV;
            fArr[0] = cos;
            fArr[1] = sin;
            float f2 = -sin;
            fArr[3] = f2;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.vDE.setValues(fArr);
            eV();
            float[] fArr2 = this.eV;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.Eq.setValues(fArr2);
            eV();
            float[] fArr3 = this.eV;
            fArr3[0] = cos;
            fArr3[1] = f2;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.EM.setValues(fArr3);
            this.Eq.preConcat(this.vDE);
            this.EM.preConcat(this.Eq);
            this.Is.preConcat(this.EM);
        }
        Is<Eq, Eq> is3 = this.Da;
        if (is3 != null) {
            Eq bTR4 = is3.bTR();
            if (!(bTR4.Is() == 1.0f && bTR4.vDE() == 1.0f)) {
                this.Is.preScale(bTR4.Is(), bTR4.vDE());
            }
        }
        Is<PointF, PointF> is4 = this.rJU;
        if (!(is4 == null || (((bTR2 = is4.bTR()) == null || bTR2.x == 0.0f) && bTR2.y == 0.0f))) {
            this.Is.preTranslate(-bTR2.x, -bTR2.y);
        }
        return this.Is;
    }

    public Is<?, Float> Eq() {
        return this.Bm;
    }

    public void Is(Is is) {
        is.Is((Is<?, ?>) this.nO);
        is.Is((Is<?, ?>) this.vZ);
        is.Is((Is<?, ?>) this.Bm);
        is.Is((Is<?, ?>) this.rJU);
        is.Is((Is<?, ?>) this.bTR);
        is.Is((Is<?, ?>) this.Da);
        is.Is((Is<?, ?>) this.VH);
        is.Is((Is<?, ?>) this.PLq);
        is.Is((Is<?, ?>) this.eAq);
    }

    public Is<?, Float> vDE() {
        return this.vZ;
    }

    public Matrix vDE(float f) {
        Is<?, PointF> is = this.bTR;
        PointF pointF = null;
        PointF bTR2 = is == null ? null : is.bTR();
        Is<Eq, Eq> is2 = this.Da;
        Eq bTR3 = is2 == null ? null : is2.bTR();
        this.Is.reset();
        if (bTR2 != null) {
            this.Is.preTranslate(bTR2.x * f, bTR2.y * f);
        }
        if (bTR3 != null) {
            double d = (double) f;
            this.Is.preScale((float) Math.pow((double) bTR3.Is(), d), (float) Math.pow((double) bTR3.vDE(), d));
        }
        Is<Float, Float> is3 = this.VH;
        if (is3 != null) {
            float floatValue = is3.bTR().floatValue();
            Is<PointF, PointF> is4 = this.rJU;
            if (is4 != null) {
                pointF = is4.bTR();
            }
            Matrix matrix = this.Is;
            float f2 = floatValue * f;
            float f3 = 0.0f;
            float f4 = pointF == null ? 0.0f : pointF.x;
            if (pointF != null) {
                f3 = pointF.y;
            }
            matrix.preRotate(f2, f4, f3);
        }
        return this.Is;
    }

    public void Is(Is.C0043Is is) {
        Is<Integer, Integer> is2 = this.nO;
        if (is2 != null) {
            is2.Is(is);
        }
        Is<?, Float> is3 = this.vZ;
        if (is3 != null) {
            is3.Is(is);
        }
        Is<?, Float> is4 = this.Bm;
        if (is4 != null) {
            is4.Is(is);
        }
        Is<PointF, PointF> is5 = this.rJU;
        if (is5 != null) {
            is5.Is(is);
        }
        Is<?, PointF> is6 = this.bTR;
        if (is6 != null) {
            is6.Is(is);
        }
        Is<Eq, Eq> is7 = this.Da;
        if (is7 != null) {
            is7.Is(is);
        }
        Is<Float, Float> is8 = this.VH;
        if (is8 != null) {
            is8.Is(is);
        }
        EM em = this.PLq;
        if (em != null) {
            em.Is(is);
        }
        EM em2 = this.eAq;
        if (em2 != null) {
            em2.Is(is);
        }
    }

    public void Is(float f) {
        Is<Integer, Integer> is = this.nO;
        if (is != null) {
            is.Is(f);
        }
        Is<?, Float> is2 = this.vZ;
        if (is2 != null) {
            is2.Is(f);
        }
        Is<?, Float> is3 = this.Bm;
        if (is3 != null) {
            is3.Is(f);
        }
        Is<PointF, PointF> is4 = this.rJU;
        if (is4 != null) {
            is4.Is(f);
        }
        Is<?, PointF> is5 = this.bTR;
        if (is5 != null) {
            is5.Is(f);
        }
        Is<Eq, Eq> is6 = this.Da;
        if (is6 != null) {
            is6.Is(f);
        }
        Is<Float, Float> is7 = this.VH;
        if (is7 != null) {
            is7.Is(f);
        }
        EM em = this.PLq;
        if (em != null) {
            em.Is(f);
        }
        EM em2 = this.eAq;
        if (em2 != null) {
            em2.Is(f);
        }
    }

    public Is<?, Integer> Is() {
        return this.nO;
    }
}
