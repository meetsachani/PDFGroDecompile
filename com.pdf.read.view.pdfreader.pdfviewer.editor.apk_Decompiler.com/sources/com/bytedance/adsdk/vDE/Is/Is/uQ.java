package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.vDE.Bm;
import com.bytedance.adsdk.vDE.Eq.vDE.vZ;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import java.util.ArrayList;
import java.util.List;

public class uQ implements Dv, Is.C0043Is {
    private Bm EM;
    private final Is<Float, Float> Eq;
    private final VH Is;
    private final String vDE;

    public uQ(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, vZ vZVar) {
        this.Is = vh;
        this.vDE = vZVar.Is();
        Is<Float, Float> Is2 = vZVar.vDE().Is();
        this.Eq = Is2;
        is.Is((Is<?, ?>) Is2);
        Is2.Is((Is.C0043Is) this);
    }

    public void Is(List<Eq> list, List<Eq> list2) {
    }

    public Is<Float, Float> vDE() {
        return this.Eq;
    }

    private Bm vDE(Bm bm) {
        PointF pointF;
        List<com.bytedance.adsdk.vDE.Eq.Is> Eq2 = bm.Eq();
        boolean vDE2 = bm.vDE();
        int size = Eq2.size() - 1;
        int i = 0;
        while (size >= 0) {
            com.bytedance.adsdk.vDE.Eq.Is is = Eq2.get(size);
            com.bytedance.adsdk.vDE.Eq.Is is2 = Eq2.get(Is(size - 1, Eq2.size()));
            PointF Eq3 = (size != 0 || vDE2) ? is2.Eq() : bm.Is();
            if (size != 0 || vDE2) {
                pointF = is2.vDE();
            } else {
                pointF = Eq3;
            }
            i = (!pointF.equals(Eq3) || !is.Is().equals(Eq3) || (!bm.vDE() && size == 0 && size == Eq2.size() - 1)) ? i + 1 : i + 2;
            size--;
        }
        Bm bm2 = this.EM;
        if (bm2 == null || bm2.Eq().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new com.bytedance.adsdk.vDE.Eq.Is());
            }
            this.EM = new Bm(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.EM.Is(vDE2);
        return this.EM;
    }

    public void Is() {
        this.Is.invalidateSelf();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x009c, code lost:
        if (r7 == (r0.size() - 1)) goto L_0x00a1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.adsdk.vDE.Eq.vDE.Bm Is(com.bytedance.adsdk.vDE.Eq.vDE.Bm r19) {
        /*
            r18 = this;
            java.util.List r0 = r19.Eq()
            int r1 = r0.size()
            r2 = 2
            if (r1 > r2) goto L_0x000c
            return r19
        L_0x000c:
            r1 = r18
            com.bytedance.adsdk.vDE.Is.vDE.Is<java.lang.Float, java.lang.Float> r2 = r1.Eq
            java.lang.Object r2 = r2.bTR()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0020
            return r19
        L_0x0020:
            com.bytedance.adsdk.vDE.Eq.vDE.Bm r3 = r18.vDE(r19)
            android.graphics.PointF r4 = r19.Is()
            float r4 = r4.x
            android.graphics.PointF r5 = r19.Is()
            float r5 = r5.y
            r3.Is(r4, r5)
            java.util.List r4 = r3.Eq()
            boolean r5 = r19.vDE()
            r7 = 0
            r8 = 0
        L_0x003d:
            int r9 = r0.size()
            if (r7 >= r9) goto L_0x0199
            java.lang.Object r9 = r0.get(r7)
            com.bytedance.adsdk.vDE.Eq.Is r9 = (com.bytedance.adsdk.vDE.Eq.Is) r9
            int r10 = r7 + -1
            int r11 = r0.size()
            int r10 = Is((int) r10, (int) r11)
            java.lang.Object r10 = r0.get(r10)
            com.bytedance.adsdk.vDE.Eq.Is r10 = (com.bytedance.adsdk.vDE.Eq.Is) r10
            int r11 = r7 + -2
            int r12 = r0.size()
            int r11 = Is((int) r11, (int) r12)
            java.lang.Object r11 = r0.get(r11)
            com.bytedance.adsdk.vDE.Eq.Is r11 = (com.bytedance.adsdk.vDE.Eq.Is) r11
            if (r7 != 0) goto L_0x0072
            if (r5 != 0) goto L_0x0072
            android.graphics.PointF r12 = r19.Is()
            goto L_0x0076
        L_0x0072:
            android.graphics.PointF r12 = r10.Eq()
        L_0x0076:
            if (r7 != 0) goto L_0x007c
            if (r5 != 0) goto L_0x007c
            r13 = r12
            goto L_0x0080
        L_0x007c:
            android.graphics.PointF r13 = r10.vDE()
        L_0x0080:
            android.graphics.PointF r14 = r9.Is()
            android.graphics.PointF r11 = r11.Eq()
            android.graphics.PointF r15 = r9.Eq()
            boolean r16 = r19.vDE()
            if (r16 != 0) goto L_0x009f
            if (r7 != 0) goto L_0x009f
            int r16 = r0.size()
            r17 = 1
            int r6 = r16 + -1
            if (r7 != r6) goto L_0x009f
            goto L_0x00a1
        L_0x009f:
            r17 = 0
        L_0x00a1:
            boolean r6 = r13.equals(r12)
            if (r6 == 0) goto L_0x014a
            boolean r6 = r14.equals(r12)
            if (r6 == 0) goto L_0x014a
            if (r17 != 0) goto L_0x014a
            float r6 = r12.x
            float r9 = r11.x
            float r9 = r6 - r9
            float r10 = r12.y
            float r13 = r11.y
            float r13 = r10 - r13
            float r14 = r15.x
            float r14 = r14 - r6
            float r6 = r15.y
            float r6 = r6 - r10
            double r9 = (double) r9
            r16 = r0
            double r0 = (double) r13
            double r0 = java.lang.Math.hypot(r9, r0)
            float r0 = (float) r0
            double r9 = (double) r14
            double r13 = (double) r6
            double r9 = java.lang.Math.hypot(r9, r13)
            float r1 = (float) r9
            float r0 = r2 / r0
            r6 = 1056964608(0x3f000000, float:0.5)
            float r0 = java.lang.Math.min(r0, r6)
            float r1 = r2 / r1
            float r1 = java.lang.Math.min(r1, r6)
            float r6 = r12.x
            float r9 = r11.x
            float r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.Wja3o2vx62(r9, r6, r0, r6)
            float r10 = r12.y
            float r11 = r11.y
            float r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.Wja3o2vx62(r11, r10, r0, r10)
            float r11 = r15.x
            float r11 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.Wja3o2vx62(r11, r6, r1, r6)
            float r12 = r15.y
            float r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.Wja3o2vx62(r12, r10, r1, r10)
            float r12 = r9 - r6
            r13 = 1057835346(0x3f0d4952, float:0.5519)
            float r12 = r12 * r13
            float r12 = r9 - r12
            float r14 = r0 - r10
            float r14 = r14 * r13
            float r14 = r0 - r14
            float r6 = r11 - r6
            float r6 = r6 * r13
            float r6 = r11 - r6
            float r10 = r1 - r10
            float r10 = r10 * r13
            float r10 = r1 - r10
            int r13 = r8 + -1
            int r15 = r4.size()
            int r13 = Is((int) r13, (int) r15)
            java.lang.Object r13 = r4.get(r13)
            com.bytedance.adsdk.vDE.Eq.Is r13 = (com.bytedance.adsdk.vDE.Eq.Is) r13
            java.lang.Object r15 = r4.get(r8)
            com.bytedance.adsdk.vDE.Eq.Is r15 = (com.bytedance.adsdk.vDE.Eq.Is) r15
            r13.vDE(r9, r0)
            r13.Eq(r9, r0)
            if (r7 != 0) goto L_0x0133
            r3.Is(r9, r0)
        L_0x0133:
            r15.Is(r12, r14)
            int r0 = r8 + 1
            java.lang.Object r0 = r4.get(r0)
            com.bytedance.adsdk.vDE.Eq.Is r0 = (com.bytedance.adsdk.vDE.Eq.Is) r0
            r15.vDE(r6, r10)
            r15.Eq(r11, r1)
            r0.Is(r11, r1)
            int r8 = r8 + 2
            goto L_0x0191
        L_0x014a:
            r16 = r0
            int r0 = r8 + -1
            int r1 = r4.size()
            int r0 = Is((int) r0, (int) r1)
            java.lang.Object r0 = r4.get(r0)
            com.bytedance.adsdk.vDE.Eq.Is r0 = (com.bytedance.adsdk.vDE.Eq.Is) r0
            java.lang.Object r1 = r4.get(r8)
            com.bytedance.adsdk.vDE.Eq.Is r1 = (com.bytedance.adsdk.vDE.Eq.Is) r1
            android.graphics.PointF r6 = r10.vDE()
            float r6 = r6.x
            android.graphics.PointF r11 = r10.vDE()
            float r11 = r11.y
            r0.vDE(r6, r11)
            android.graphics.PointF r6 = r10.Eq()
            float r6 = r6.x
            android.graphics.PointF r10 = r10.Eq()
            float r10 = r10.y
            r0.Eq(r6, r10)
            android.graphics.PointF r0 = r9.Is()
            float r0 = r0.x
            android.graphics.PointF r6 = r9.Is()
            float r6 = r6.y
            r1.Is(r0, r6)
            int r8 = r8 + 1
        L_0x0191:
            int r7 = r7 + 1
            r1 = r18
            r0 = r16
            goto L_0x003d
        L_0x0199:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Is.Is.uQ.Is(com.bytedance.adsdk.vDE.Eq.vDE.Bm):com.bytedance.adsdk.vDE.Eq.vDE.Bm");
    }

    private static int vDE(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    private static int Is(int i, int i2) {
        return i - (vDE(i, i2) * i2);
    }
}
