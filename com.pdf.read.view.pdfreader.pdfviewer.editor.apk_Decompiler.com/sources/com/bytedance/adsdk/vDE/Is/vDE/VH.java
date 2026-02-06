package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.bTR.Is;

public class VH extends Is<PointF> {
    private final Is<PointF> PLq;
    private Path nO;

    public VH(bTR btr, Is<PointF> is) {
        super(btr, is.Is, is.vDE, is.Eq, is.EM, is.eV, is.rJU, is.bTR);
        this.PLq = is;
        Is();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r4.Is;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is() {
        /*
            r4 = this;
            T r0 = r4.vDE
            if (r0 == 0) goto L_0x001b
            T r1 = r4.Is
            if (r1 == 0) goto L_0x001b
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            r2 = r0
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            float r2 = r2.x
            android.graphics.PointF r0 = (android.graphics.PointF) r0
            float r0 = r0.y
            boolean r0 = r1.equals(r2, r0)
            if (r0 == 0) goto L_0x001b
            r0 = 1
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            T r1 = r4.Is
            if (r1 == 0) goto L_0x0036
            T r2 = r4.vDE
            if (r2 == 0) goto L_0x0036
            if (r0 != 0) goto L_0x0036
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            com.bytedance.adsdk.vDE.bTR.Is<android.graphics.PointF> r0 = r4.PLq
            android.graphics.PointF r3 = r0.Da
            android.graphics.PointF r0 = r0.VH
            android.graphics.Path r0 = com.bytedance.adsdk.vDE.rJU.rJU.Is((android.graphics.PointF) r1, (android.graphics.PointF) r2, (android.graphics.PointF) r3, (android.graphics.PointF) r0)
            r4.nO = r0
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Is.vDE.VH.Is():void");
    }

    public Path vDE() {
        return this.nO;
    }
}
