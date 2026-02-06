package oOOO0O0O.o00oo00O;

import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.GradientType;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3300R7N8DF4OVS;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

public final class OooO00o extends C3252Wja3o2vx62 {
    private static final int CACHE_STEPS_MS = 32;
    private final RectF boundsRect = new RectF();
    private final int cacheSteps;
    private final C3217BsUTWEAMAI colorAnimation;
    private C3232OooOOO colorCallbackAnimation;
    private final C3217BsUTWEAMAI endPointAnimation;
    private final boolean hidden;
    private final C0795SJowARcXwM linearGradientCache = new C0795SJowARcXwM();
    private final String name;
    private final C0795SJowARcXwM radialGradientCache = new C0795SJowARcXwM();
    private final C3217BsUTWEAMAI startPointAnimation;
    private final GradientType type;

    public OooO00o(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, C3300R7N8DF4OVS r7n8df4ovs) {
        super(wja3o2vx62, eyd3oxazgv, r7n8df4ovs.Wja3o2vx62().toPaintCap(), r7n8df4ovs.cWbN6pumKk().toPaintJoin(), r7n8df4ovs.OyIbF7L6XB(), r7n8df4ovs.OooO0O0(), r7n8df4ovs.OooO0Oo(), r7n8df4ovs.SJowARcXwM(), r7n8df4ovs.eyd3OXAZgV());
        this.name = r7n8df4ovs.OooO00o();
        this.type = r7n8df4ovs.R7N8DF4OVS();
        this.hidden = r7n8df4ovs.OooO0o0();
        this.cacheSteps = (int) (wja3o2vx62.OooO0oo().DxDJysLV5r() / 32.0f);
        C3217BsUTWEAMAI eyd3OXAZgV = r7n8df4ovs.BsUTWEAMAI().eyd3OXAZgV();
        this.colorAnimation = eyd3OXAZgV;
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        C3217BsUTWEAMAI eyd3OXAZgV2 = r7n8df4ovs.OooO0OO().eyd3OXAZgV();
        this.startPointAnimation = eyd3OXAZgV2;
        eyd3OXAZgV2.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV2);
        C3217BsUTWEAMAI eyd3OXAZgV3 = r7n8df4ovs.DxDJysLV5r().eyd3OXAZgV();
        this.endPointAnimation = eyd3OXAZgV3;
        eyd3OXAZgV3.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV3);
    }

    public final int[] R7N8DF4OVS(int[] iArr) {
        C3232OooOOO oooOOO = this.colorCallbackAnimation;
        if (oooOOO != null) {
            Integer[] numArr = (Integer[]) oooOOO.R7N8DF4OVS();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    public final int SJowARcXwM() {
        int round = Math.round(this.startPointAnimation.Wja3o2vx62 * ((float) this.cacheSteps));
        int round2 = Math.round(this.endPointAnimation.Wja3o2vx62 * ((float) this.cacheSteps));
        int round3 = Math.round(this.colorAnimation.Wja3o2vx62 * ((float) this.cacheSteps));
        int i = round != 0 ? IronSourceError.ERROR_NON_EXISTENT_INSTANCE * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r1v21 */
    /* JADX WARNING: type inference failed for: r8v2, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r1v22 */
    /* JADX WARNING: type inference failed for: r8v3, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(android.graphics.Canvas r17, android.graphics.Matrix r18, int r19, oOOO0O0O.o00ooO00.C3324Wja3o2vx62 r20) {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.hidden
            if (r1 == 0) goto L_0x0007
            return
        L_0x0007:
            android.graphics.RectF r1 = r0.boundsRect
            r2 = 0
            r3 = r18
            r0.BsUTWEAMAI(r1, r3, r2)
            com.airbnb.lottie.model.content.GradientType r1 = r0.type
            com.airbnb.lottie.model.content.GradientType r2 = com.airbnb.lottie.model.content.GradientType.LINEAR
            if (r1 != r2) goto L_0x0060
            int r1 = r16.SJowARcXwM()
            oOOO0O0O.OoooOo0.SJowARcXwM r2 = r0.linearGradientCache
            long r4 = (long) r1
            java.lang.Object r1 = r2.DxDJysLV5r(r4)
            android.graphics.LinearGradient r1 = (android.graphics.LinearGradient) r1
            if (r1 == 0) goto L_0x0026
            goto L_0x00b2
        L_0x0026:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.startPointAnimation
            java.lang.Object r1 = r1.R7N8DF4OVS()
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            oOOO0O0O.o00oo0.BsUTWEAMAI r2 = r0.endPointAnimation
            java.lang.Object r2 = r2.R7N8DF4OVS()
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = r0.colorAnimation
            java.lang.Object r6 = r6.R7N8DF4OVS()
            oOOO0O0O.o00oo0o0.DxDJysLV5r r6 = (oOOO0O0O.o00oo0o0.C3294DxDJysLV5r) r6
            int[] r7 = r6.eyd3OXAZgV()
            int[] r13 = r0.R7N8DF4OVS(r7)
            float[] r14 = r6.DxDJysLV5r()
            float r9 = r1.x
            float r10 = r1.y
            float r11 = r2.x
            float r12 = r2.y
            android.graphics.LinearGradient r1 = new android.graphics.LinearGradient
            android.graphics.Shader$TileMode r15 = android.graphics.Shader.TileMode.CLAMP
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            oOOO0O0O.OoooOo0.SJowARcXwM r2 = r0.linearGradientCache
            r2.cWbN6pumKk(r4, r1)
            goto L_0x00b2
        L_0x0060:
            int r1 = r16.SJowARcXwM()
            oOOO0O0O.OoooOo0.SJowARcXwM r2 = r0.radialGradientCache
            long r4 = (long) r1
            java.lang.Object r1 = r2.DxDJysLV5r(r4)
            android.graphics.RadialGradient r1 = (android.graphics.RadialGradient) r1
            if (r1 == 0) goto L_0x0070
            goto L_0x00b2
        L_0x0070:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.startPointAnimation
            java.lang.Object r1 = r1.R7N8DF4OVS()
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            oOOO0O0O.o00oo0.BsUTWEAMAI r2 = r0.endPointAnimation
            java.lang.Object r2 = r2.R7N8DF4OVS()
            android.graphics.PointF r2 = (android.graphics.PointF) r2
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = r0.colorAnimation
            java.lang.Object r6 = r6.R7N8DF4OVS()
            oOOO0O0O.o00oo0o0.DxDJysLV5r r6 = (oOOO0O0O.o00oo0o0.C3294DxDJysLV5r) r6
            int[] r7 = r6.eyd3OXAZgV()
            int[] r12 = r0.R7N8DF4OVS(r7)
            float[] r13 = r6.DxDJysLV5r()
            float r9 = r1.x
            float r10 = r1.y
            float r1 = r2.x
            float r2 = r2.y
            float r1 = r1 - r9
            double r6 = (double) r1
            float r2 = r2 - r10
            double r1 = (double) r2
            double r1 = java.lang.Math.hypot(r6, r1)
            float r11 = (float) r1
            android.graphics.RadialGradient r1 = new android.graphics.RadialGradient
            android.graphics.Shader$TileMode r14 = android.graphics.Shader.TileMode.CLAMP
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14)
            oOOO0O0O.OoooOo0.SJowARcXwM r2 = r0.radialGradientCache
            r2.cWbN6pumKk(r4, r1)
        L_0x00b2:
            oOOO0O0O.o00oOooo.HISPj7KHQ7 r2 = r0.Wja3o2vx62
            r2.setShader(r1)
            super.cWbN6pumKk(r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo00O.OooO00o.cWbN6pumKk(android.graphics.Canvas, android.graphics.Matrix, int, oOOO0O0O.o00ooO00.Wja3o2vx62):void");
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        if (obj == C3191OooOOOo.OooOo) {
            C3232OooOOO oooOOO = this.colorCallbackAnimation;
            C3292eyd3OXAZgV eyd3oxazgv2 = this.HISPj7KHQ7;
            if (oooOOO != null) {
                eyd3oxazgv2.OooO0o0(oooOOO);
            }
            if (eyd3oxazgv == null) {
                this.colorCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO2 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.colorCallbackAnimation = oooOOO2;
            oooOOO2.HISPj7KHQ7(this);
            eyd3oxazgv2.SJowARcXwM(this.colorCallbackAnimation);
        }
    }

    public final String getName() {
        return this.name;
    }
}
