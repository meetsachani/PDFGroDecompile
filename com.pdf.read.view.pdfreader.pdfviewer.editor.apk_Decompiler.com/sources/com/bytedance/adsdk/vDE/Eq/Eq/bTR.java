package com.bytedance.adsdk.vDE.Eq.Eq;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.vDE.Is;
import com.bytedance.adsdk.vDE.Eq.vDE.YWK;
import com.bytedance.adsdk.vDE.Is.Is.EM;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.eV.nO;
import java.util.Collections;

public class bTR extends Is {
    private final vDE Da;
    private final EM bTR;

    public bTR(VH vh, eV eVVar, vDE vde, com.bytedance.adsdk.vDE.bTR btr) {
        super(vh, eVVar);
        this.Da = vde;
        EM em = new EM(vh, this, new YWK("__container", eVVar.Bm(), false), btr);
        this.bTR = em;
        em.Is(Collections.emptyList(), Collections.emptyList());
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        super.Is(rectF, matrix, z);
        this.bTR.Is(rectF, this.Is, z);
    }

    public nO PLq() {
        nO PLq = super.PLq();
        return PLq != null ? PLq : this.Da.PLq();
    }

    public Is nO() {
        Is nO = super.nO();
        return nO != null ? nO : this.Da.nO();
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        super.vDE(canvas, matrix, i);
        this.bTR.Is(canvas, matrix, i);
    }
}
