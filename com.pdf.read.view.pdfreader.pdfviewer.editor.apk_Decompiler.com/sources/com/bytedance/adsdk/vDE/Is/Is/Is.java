package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.Is.EM;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.Is.vDE.Eq;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.eV;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.util.ArrayList;
import java.util.List;

public abstract class Is implements PLq, eV, Is.C0043Is {
    private final com.bytedance.adsdk.vDE.Is.vDE.Is<?, Float> Bm;
    private final VH Da;
    private final PathMeasure EM = new PathMeasure();
    float Eq;
    protected final com.bytedance.adsdk.vDE.Eq.Eq.Is Is;
    private final com.bytedance.adsdk.vDE.Is.vDE.Is<?, Float> PLq;
    private final List<C0042Is> VH = new ArrayList();
    private com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> YWK;
    private final RectF bTR = new RectF();
    private final com.bytedance.adsdk.vDE.Is.vDE.Is<?, Integer> eAq;
    private final Path eV = new Path();
    private final float[] nO;
    private final Path rJU = new Path();
    private com.bytedance.adsdk.vDE.Is.vDE.Is<ColorFilter, ColorFilter> sWS;
    private Eq uQ;
    final Paint vDE;
    private final List<com.bytedance.adsdk.vDE.Is.vDE.Is<?, Float>> vZ;

    /* renamed from: com.bytedance.adsdk.vDE.Is.Is.Is$Is  reason: collision with other inner class name */
    public static final class C0042Is {
        /* access modifiers changed from: private */
        public final List<vZ> Is;
        /* access modifiers changed from: private */
        public final feP vDE;

        private C0042Is(feP fep) {
            this.Is = new ArrayList();
            this.vDE = fep;
        }
    }

    public Is(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, Paint.Cap cap, Paint.Join join, float f, EM em, vDE vde, List<vDE> list, vDE vde2) {
        com.bytedance.adsdk.vDE.Is.Is is2 = new com.bytedance.adsdk.vDE.Is.Is(1);
        this.vDE = is2;
        this.Eq = 0.0f;
        this.Da = vh;
        this.Is = is;
        is2.setStyle(Paint.Style.STROKE);
        is2.setStrokeCap(cap);
        is2.setStrokeJoin(join);
        is2.setStrokeMiter(f);
        this.eAq = em.Is();
        this.PLq = vde.Is();
        if (vde2 == null) {
            this.Bm = null;
        } else {
            this.Bm = vde2.Is();
        }
        this.vZ = new ArrayList(list.size());
        this.nO = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.vZ.add(list.get(i).Is());
        }
        is.Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.eAq);
        is.Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.PLq);
        for (int i2 = 0; i2 < this.vZ.size(); i2++) {
            is.Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.vZ.get(i2));
        }
        com.bytedance.adsdk.vDE.Is.vDE.Is<?, Float> is3 = this.Bm;
        if (is3 != null) {
            is.Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) is3);
        }
        this.eAq.Is((Is.C0043Is) this);
        this.PLq.Is((Is.C0043Is) this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.vZ.get(i3).Is((Is.C0043Is) this);
        }
        com.bytedance.adsdk.vDE.Is.vDE.Is<?, Float> is4 = this.Bm;
        if (is4 != null) {
            is4.Is((Is.C0043Is) this);
        }
        if (is.nO() != null) {
            com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> Is2 = is.nO().Is().Is();
            this.YWK = Is2;
            Is2.Is((Is.C0043Is) this);
            is.Is((com.bytedance.adsdk.vDE.Is.vDE.Is<?, ?>) this.YWK);
        }
        if (is.PLq() != null) {
            this.uQ = new Eq(this, is, is.PLq());
        }
    }

    public void Is() {
        this.Da.invalidateSelf();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        feP fep = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            Eq eq = list.get(size);
            if (eq instanceof feP) {
                feP fep2 = (feP) eq;
                if (fep2.vDE() == Dv.Is.INDIVIDUALLY) {
                    fep = fep2;
                }
            }
        }
        if (fep != null) {
            fep.Is(this);
        }
        C0042Is is = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            Eq eq2 = list2.get(size2);
            if (eq2 instanceof feP) {
                feP fep3 = (feP) eq2;
                if (fep3.vDE() == Dv.Is.INDIVIDUALLY) {
                    if (is != null) {
                        this.VH.add(is);
                    }
                    is = new C0042Is(fep3);
                    fep3.Is(this);
                }
            }
            if (eq2 instanceof vZ) {
                if (is == null) {
                    is = new C0042Is(fep);
                }
                is.Is.add((vZ) eq2);
            }
        }
        if (is != null) {
            this.VH.add(is);
        }
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        eV.Is("StrokeContent#draw");
        if (rJU.vDE(matrix)) {
            eV.vDE("StrokeContent#draw");
            return;
        }
        this.vDE.setAlpha(com.bytedance.adsdk.vDE.rJU.eV.Is((int) ((((((float) i) / 255.0f) * ((float) ((com.bytedance.adsdk.vDE.Is.vDE.rJU) this.eAq).VH())) / 100.0f) * 255.0f), 0, 255));
        this.vDE.setStrokeWidth(rJU.Is(matrix) * ((com.bytedance.adsdk.vDE.Is.vDE.EM) this.PLq).VH());
        if (this.vDE.getStrokeWidth() <= 0.0f) {
            eV.vDE("StrokeContent#draw");
            return;
        }
        Is(matrix);
        com.bytedance.adsdk.vDE.Is.vDE.Is<ColorFilter, ColorFilter> is = this.sWS;
        if (is != null) {
            this.vDE.setColorFilter(is.bTR());
        }
        com.bytedance.adsdk.vDE.Is.vDE.Is<Float, Float> is2 = this.YWK;
        if (is2 != null) {
            float floatValue = is2.bTR().floatValue();
            if (floatValue == 0.0f) {
                this.vDE.setMaskFilter((MaskFilter) null);
            } else if (floatValue != this.Eq) {
                this.vDE.setMaskFilter(this.Is.vDE(floatValue));
            }
            this.Eq = floatValue;
        }
        Eq eq = this.uQ;
        if (eq != null) {
            eq.Is(this.vDE);
        }
        for (int i2 = 0; i2 < this.VH.size(); i2++) {
            C0042Is is3 = this.VH.get(i2);
            if (is3.vDE != null) {
                Is(canvas, is3, matrix);
            } else {
                eV.Is("StrokeContent#buildPath");
                this.eV.reset();
                for (int size = is3.Is.size() - 1; size >= 0; size--) {
                    this.eV.addPath(((vZ) is3.Is.get(size)).EM(), matrix);
                }
                eV.vDE("StrokeContent#buildPath");
                eV.Is("StrokeContent#drawPath");
                canvas.drawPath(this.eV, this.vDE);
                eV.vDE("StrokeContent#drawPath");
            }
        }
        eV.vDE("StrokeContent#draw");
    }

    private void Is(Canvas canvas, C0042Is is, Matrix matrix) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        Matrix matrix2 = matrix;
        eV.Is("StrokeContent#applyTrimPath");
        if (is.vDE == null) {
            eV.vDE("StrokeContent#applyTrimPath");
            return;
        }
        this.eV.reset();
        for (int size = is.Is.size() - 1; size >= 0; size--) {
            this.eV.addPath(((vZ) is.Is.get(size)).EM(), matrix2);
        }
        float floatValue = is.vDE.Eq().bTR().floatValue() / 100.0f;
        float floatValue2 = is.vDE.EM().bTR().floatValue() / 100.0f;
        float floatValue3 = is.vDE.eV().bTR().floatValue() / 360.0f;
        if (floatValue >= 0.01f || floatValue2 <= 0.99f) {
            this.EM.setPath(this.eV, false);
            float length = this.EM.getLength();
            while (this.EM.nextContour()) {
                length += this.EM.getLength();
            }
            float f3 = floatValue3 * length;
            float f4 = (floatValue * length) + f3;
            float min = Math.min((floatValue2 * length) + f3, (f4 + length) - 1.0f);
            float f5 = 0.0f;
            for (int size2 = is.Is.size() - 1; size2 >= 0; size2--) {
                this.rJU.set(((vZ) is.Is.get(size2)).EM());
                this.rJU.transform(matrix2);
                this.EM.setPath(this.rJU, false);
                float length2 = this.EM.getLength();
                if (min > length) {
                    float f6 = min - length;
                    if (f6 < f5 + length2 && f5 < f6) {
                        f = f4 > length ? (f4 - length) / length2 : 0.0f;
                        f2 = Math.min(f6 / length2, 1.0f);
                        rJU.Is(this.rJU, f, f2, 0.0f);
                        canvas2.drawPath(this.rJU, this.vDE);
                        f5 += length2;
                    }
                }
                float f7 = f5 + length2;
                if (f7 >= f4 && f5 <= min) {
                    if (f7 > min || f4 >= f5) {
                        f = f4 < f5 ? 0.0f : (f4 - f5) / length2;
                        f2 = min > f7 ? 1.0f : (min - f5) / length2;
                        rJU.Is(this.rJU, f, f2, 0.0f);
                        canvas2.drawPath(this.rJU, this.vDE);
                    } else {
                        canvas2.drawPath(this.rJU, this.vDE);
                    }
                }
                f5 += length2;
            }
            eV.vDE("StrokeContent#applyTrimPath");
            return;
        }
        canvas2.drawPath(this.eV, this.vDE);
        eV.vDE("StrokeContent#applyTrimPath");
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        eV.Is("StrokeContent#getBounds");
        this.eV.reset();
        for (int i = 0; i < this.VH.size(); i++) {
            C0042Is is = this.VH.get(i);
            for (int i2 = 0; i2 < is.Is.size(); i2++) {
                this.eV.addPath(((vZ) is.Is.get(i2)).EM(), matrix);
            }
        }
        this.eV.computeBounds(this.bTR, false);
        float VH2 = ((com.bytedance.adsdk.vDE.Is.vDE.EM) this.PLq).VH();
        RectF rectF2 = this.bTR;
        float f = VH2 / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.bTR);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        eV.vDE("StrokeContent#getBounds");
    }

    private void Is(Matrix matrix) {
        eV.Is("StrokeContent#applyDashPattern");
        if (this.vZ.isEmpty()) {
            eV.vDE("StrokeContent#applyDashPattern");
            return;
        }
        float Is2 = rJU.Is(matrix);
        for (int i = 0; i < this.vZ.size(); i++) {
            this.nO[i] = ((Float) this.vZ.get(i).bTR()).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.nO;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.nO;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.nO;
            fArr3[i] = fArr3[i] * Is2;
        }
        com.bytedance.adsdk.vDE.Is.vDE.Is<?, Float> is = this.Bm;
        this.vDE.setPathEffect(new DashPathEffect(this.nO, is == null ? 0.0f : Is2 * is.bTR().floatValue()));
        eV.vDE("StrokeContent#applyDashPattern");
    }
}
