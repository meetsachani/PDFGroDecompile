package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.vDE.Eq.vDE.EM;
import com.bytedance.adsdk.vDE.Eq.vDE.bTR;
import com.bytedance.adsdk.vDE.Eq.vDE.rJU;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.uQ;
import com.ironsource.mediationsdk.logger.IronSourceError;

public class VH extends Is {
    private uQ Bm;
    private final RectF Da = new RectF();
    private final String EM;
    private final Is<EM, EM> PLq;
    private final bTR VH;
    private final LongSparseArray<RadialGradient> bTR = new LongSparseArray<>();
    private final Is<PointF, PointF> eAq;
    private final boolean eV;
    private final int nO;
    private final LongSparseArray<LinearGradient> rJU = new LongSparseArray<>();
    private final Is<PointF, PointF> vZ;

    public VH(com.bytedance.adsdk.vDE.VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, rJU rju) {
        super(vh, is, rju.Da().Is(), rju.VH().Is(), rju.eAq(), rju.EM(), rju.bTR(), rju.nO(), rju.PLq());
        this.EM = rju.Is();
        this.VH = rju.vDE();
        this.eV = rju.vZ();
        this.nO = (int) (vh.SSI().eV() / 32.0f);
        Is<EM, EM> Is = rju.Eq().Is();
        this.PLq = Is;
        Is.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is);
        Is<PointF, PointF> Is2 = rju.eV().Is();
        this.eAq = Is2;
        Is2.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is2);
        Is<PointF, PointF> Is3 = rju.rJU().Is();
        this.vZ = Is3;
        Is3.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is3);
    }

    private int EM() {
        int round = Math.round(this.eAq.Da() * ((float) this.nO));
        int round2 = Math.round(this.vZ.Da() * ((float) this.nO));
        int round3 = Math.round(this.PLq.Da() * ((float) this.nO));
        int i = round != 0 ? round * IronSourceError.ERROR_NON_EXISTENT_INSTANCE : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    private RadialGradient Eq() {
        long EM2 = (long) EM();
        RadialGradient radialGradient = this.bTR.get(EM2);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF bTR2 = this.eAq.bTR();
        PointF bTR3 = this.vZ.bTR();
        EM bTR4 = this.PLq.bTR();
        int[] Is = Is(bTR4.vDE());
        float[] Is2 = bTR4.Is();
        float f = bTR2.x;
        float f2 = bTR2.y;
        RadialGradient radialGradient2 = new RadialGradient(f, f2, (float) Math.hypot((double) (bTR3.x - f), (double) (bTR3.y - f2)), Is, Is2, Shader.TileMode.CLAMP);
        this.bTR.put(EM2, radialGradient2);
        return radialGradient2;
    }

    private LinearGradient vDE() {
        long EM2 = (long) EM();
        LinearGradient linearGradient = this.rJU.get(EM2);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF bTR2 = this.eAq.bTR();
        PointF bTR3 = this.vZ.bTR();
        EM bTR4 = this.PLq.bTR();
        LinearGradient linearGradient2 = new LinearGradient(bTR2.x, bTR2.y, bTR3.x, bTR3.y, Is(bTR4.vDE()), bTR4.Is(), Shader.TileMode.CLAMP);
        this.rJU.put(EM2, linearGradient2);
        return linearGradient2;
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.eV) {
            Is(this.Da, matrix, false);
            if (this.VH == bTR.LINEAR) {
                shader = vDE();
            } else {
                shader = Eq();
            }
            shader.setLocalMatrix(matrix);
            this.vDE.setShader(shader);
            super.Is(canvas, matrix, i);
        }
    }

    private int[] Is(int[] iArr) {
        if (this.Bm == null) {
            return iArr;
        }
        throw null;
    }
}
