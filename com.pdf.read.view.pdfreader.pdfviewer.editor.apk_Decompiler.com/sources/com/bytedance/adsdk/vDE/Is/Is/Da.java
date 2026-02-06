package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.vDE.Eq.vDE.EM;
import com.bytedance.adsdk.vDE.Eq.vDE.bTR;
import com.bytedance.adsdk.vDE.Eq.vDE.eV;
import com.bytedance.adsdk.vDE.Is.vDE.Eq;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.uQ;
import com.bytedance.adsdk.vDE.VH;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;

public class Da implements PLq, eV, Is.C0043Is {
    private final Is<PointF, PointF> Bm;
    private final Paint Da;
    private final int Dv;
    private final com.bytedance.adsdk.vDE.Eq.Eq.Is EM;
    private final boolean Eq;
    private final VH ID;
    float Is;
    private final bTR PLq;
    private final RectF VH;
    private Is<ColorFilter, ColorFilter> YWK;
    private final Path bTR;
    private final Is<EM, EM> eAq;
    private final LongSparseArray<LinearGradient> eV = new LongSparseArray<>();
    private Eq feP;
    private final List<vZ> nO;
    private final LongSparseArray<RadialGradient> rJU = new LongSparseArray<>();
    private final Is<PointF, PointF> sWS;
    private uQ uQ;
    private final String vDE;
    private final Is<Integer, Integer> vZ;
    private Is<Float, Float> ySz;

    public Da(VH vh, com.bytedance.adsdk.vDE.bTR btr, com.bytedance.adsdk.vDE.Eq.Eq.Is is, eV eVVar) {
        Path path = new Path();
        this.bTR = path;
        this.Da = new com.bytedance.adsdk.vDE.Is.Is(1);
        this.VH = new RectF();
        this.nO = new ArrayList();
        this.Is = 0.0f;
        this.EM = is;
        this.vDE = eVVar.Is();
        this.Eq = eVVar.Da();
        this.ID = vh;
        this.PLq = eVVar.vDE();
        path.setFillType(eVVar.Eq());
        this.Dv = (int) (btr.eV() / 32.0f);
        Is<EM, EM> Is2 = eVVar.EM().Is();
        this.eAq = Is2;
        Is2.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is2);
        Is<Integer, Integer> Is3 = eVVar.eV().Is();
        this.vZ = Is3;
        Is3.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is3);
        Is<PointF, PointF> Is4 = eVVar.rJU().Is();
        this.Bm = Is4;
        Is4.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is4);
        Is<PointF, PointF> Is5 = eVVar.bTR().Is();
        this.sWS = Is5;
        Is5.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is5);
        if (is.nO() != null) {
            Is<Float, Float> Is6 = is.nO().Is().Is();
            this.ySz = Is6;
            Is6.Is((Is.C0043Is) this);
            is.Is((Is<?, ?>) this.ySz);
        }
        if (is.PLq() != null) {
            this.feP = new Eq(this, is, is.PLq());
        }
    }

    private int EM() {
        int round = Math.round(this.Bm.Da() * ((float) this.Dv));
        int round2 = Math.round(this.sWS.Da() * ((float) this.Dv));
        int round3 = Math.round(this.eAq.Da() * ((float) this.Dv));
        int i = round != 0 ? round * IronSourceError.ERROR_NON_EXISTENT_INSTANCE : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    private RadialGradient Eq() {
        long EM2 = (long) EM();
        RadialGradient radialGradient = this.rJU.get(EM2);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF bTR2 = this.Bm.bTR();
        PointF bTR3 = this.sWS.bTR();
        EM bTR4 = this.eAq.bTR();
        int[] Is2 = Is(bTR4.vDE());
        float[] Is3 = bTR4.Is();
        float f = bTR2.x;
        float f2 = bTR2.y;
        float hypot = (float) Math.hypot((double) (bTR3.x - f), (double) (bTR3.y - f2));
        if (hypot <= 0.0f) {
            hypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, hypot, Is2, Is3, Shader.TileMode.CLAMP);
        this.rJU.put(EM2, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient vDE() {
        long EM2 = (long) EM();
        LinearGradient linearGradient = this.eV.get(EM2);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF bTR2 = this.Bm.bTR();
        PointF bTR3 = this.sWS.bTR();
        EM bTR4 = this.eAq.bTR();
        LinearGradient linearGradient2 = new LinearGradient(bTR2.x, bTR2.y, bTR3.x, bTR3.y, Is(bTR4.vDE()), bTR4.Is(), Shader.TileMode.CLAMP);
        this.eV.put(EM2, linearGradient2);
        return linearGradient2;
    }

    public void Is() {
        this.ID.invalidateSelf();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        for (int i = 0; i < list2.size(); i++) {
            Eq eq = list2.get(i);
            if (eq instanceof vZ) {
                this.nO.add((vZ) eq);
            }
        }
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.Eq) {
            com.bytedance.adsdk.vDE.eV.Is("GradientFillContent#draw");
            this.bTR.reset();
            for (int i2 = 0; i2 < this.nO.size(); i2++) {
                this.bTR.addPath(this.nO.get(i2).EM(), matrix);
            }
            this.bTR.computeBounds(this.VH, false);
            if (this.PLq == bTR.LINEAR) {
                shader = vDE();
            } else {
                shader = Eq();
            }
            shader.setLocalMatrix(matrix);
            this.Da.setShader(shader);
            Is<ColorFilter, ColorFilter> is = this.YWK;
            if (is != null) {
                this.Da.setColorFilter(is.bTR());
            }
            Is<Float, Float> is2 = this.ySz;
            if (is2 != null) {
                float floatValue = is2.bTR().floatValue();
                if (floatValue == 0.0f) {
                    this.Da.setMaskFilter((MaskFilter) null);
                } else if (floatValue != this.Is) {
                    this.Da.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
                }
                this.Is = floatValue;
            }
            Eq eq = this.feP;
            if (eq != null) {
                eq.Is(this.Da);
            }
            this.Da.setAlpha(com.bytedance.adsdk.vDE.rJU.eV.Is((int) ((((((float) i) / 255.0f) * ((float) this.vZ.bTR().intValue())) / 100.0f) * 255.0f), 0, 255));
            canvas.drawPath(this.bTR, this.Da);
            com.bytedance.adsdk.vDE.eV.vDE("GradientFillContent#draw");
        }
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        this.bTR.reset();
        for (int i = 0; i < this.nO.size(); i++) {
            this.bTR.addPath(this.nO.get(i).EM(), matrix);
        }
        this.bTR.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] Is(int[] iArr) {
        if (this.uQ == null) {
            return iArr;
        }
        throw null;
    }
}
