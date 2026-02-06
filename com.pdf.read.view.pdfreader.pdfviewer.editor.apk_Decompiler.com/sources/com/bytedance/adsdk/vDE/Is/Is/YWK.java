package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.vDE.eAq;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.List;

public class YWK implements PLq, eV, nO, vZ, Is.C0043Is {
    private final Is<Float, Float> Da;
    private final com.bytedance.adsdk.vDE.Eq.Eq.Is EM;
    private final VH Eq;
    private final Matrix Is = new Matrix();
    private final com.bytedance.adsdk.vDE.Is.vDE.YWK VH;
    private final Is<Float, Float> bTR;
    private final String eV;
    private EM nO;
    private final boolean rJU;
    private final Path vDE = new Path();

    public YWK(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, eAq eaq) {
        this.Eq = vh;
        this.EM = is;
        this.eV = eaq.Is();
        this.rJU = eaq.eV();
        Is<Float, Float> Is2 = eaq.vDE().Is();
        this.bTR = Is2;
        is.Is((Is<?, ?>) Is2);
        Is2.Is((Is.C0043Is) this);
        Is<Float, Float> Is3 = eaq.Eq().Is();
        this.Da = Is3;
        is.Is((Is<?, ?>) Is3);
        Is3.Is((Is.C0043Is) this);
        com.bytedance.adsdk.vDE.Is.vDE.YWK nO2 = eaq.EM().nO();
        this.VH = nO2;
        nO2.Is(is);
        nO2.Is((Is.C0043Is) this);
    }

    public Path EM() {
        Path EM2 = this.nO.EM();
        this.vDE.reset();
        float floatValue = this.bTR.bTR().floatValue();
        float floatValue2 = this.Da.bTR().floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.Is.set(this.VH.vDE(((float) i) + floatValue2));
            this.vDE.addPath(EM2, this.Is);
        }
        return this.vDE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0005 A[LOOP:0: B:3:0x0005->B:6:0x000f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.util.ListIterator<com.bytedance.adsdk.vDE.Is.Is.Eq> r9) {
        /*
            r8 = this;
            com.bytedance.adsdk.vDE.Is.Is.EM r0 = r8.nO
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0011
            java.lang.Object r0 = r9.previous()
            if (r0 != r8) goto L_0x0005
        L_0x0011:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0016:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0027
            java.lang.Object r0 = r9.previous()
            r6.add(r0)
            r9.remove()
            goto L_0x0016
        L_0x0027:
            java.util.Collections.reverse(r6)
            com.bytedance.adsdk.vDE.Is.Is.EM r9 = new com.bytedance.adsdk.vDE.Is.Is.EM
            com.bytedance.adsdk.vDE.VH r2 = r8.Eq
            com.bytedance.adsdk.vDE.Eq.Eq.Is r3 = r8.EM
            boolean r5 = r8.rJU
            r7 = 0
            java.lang.String r4 = "Repeater"
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.nO = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Is.Is.YWK.Is(java.util.ListIterator):void");
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        this.nO.Is(list, list2);
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.bTR.bTR().floatValue();
        float floatValue2 = this.Da.bTR().floatValue();
        float floatValue3 = this.VH.vDE().bTR().floatValue() / 100.0f;
        float floatValue4 = this.VH.Eq().bTR().floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.Is.set(matrix);
            float f = (float) i2;
            this.Is.preConcat(this.VH.vDE(f + floatValue2));
            this.nO.Is(canvas, this.Is, (int) (eV.Is(floatValue3, floatValue4, f / floatValue) * ((float) i)));
        }
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        this.nO.Is(rectF, matrix, z);
    }

    public void Is() {
        this.Eq.invalidateSelf();
    }
}
