package oOOO0O0O.o00oo00O;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.GradientType;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3293BsUTWEAMAI;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

public final class OyIbF7L6XB implements R7N8DF4OVS, C3219HISPj7KHQ7, OooO0OO {
    private static final int CACHE_STEPS_MS = 32;
    public float HISPj7KHQ7;
    private C3217BsUTWEAMAI blurAnimation;
    private final RectF boundsRect;
    private final int cacheSteps;
    private final C3217BsUTWEAMAI colorAnimation;
    private C3232OooOOO colorCallbackAnimation;
    private C3217BsUTWEAMAI colorFilterAnimation;
    private final C3217BsUTWEAMAI endPointAnimation;
    private final boolean hidden;
    private final C3292eyd3OXAZgV layer;
    private final C0795SJowARcXwM linearGradientCache = new C0795SJowARcXwM();
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final C3217BsUTWEAMAI opacityAnimation;
    private final Paint paint;
    private final Path path;
    private final List<OooO0o> paths;
    private final C0795SJowARcXwM radialGradientCache = new C0795SJowARcXwM();
    private final C3217BsUTWEAMAI startPointAnimation;
    private final GradientType type;

    public OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk, C3292eyd3OXAZgV eyd3oxazgv, C3293BsUTWEAMAI bsUTWEAMAI) {
        Path path2 = new Path();
        this.path = path2;
        this.paint = new Paint(1);
        this.boundsRect = new RectF();
        this.paths = new ArrayList();
        this.HISPj7KHQ7 = 0.0f;
        this.layer = eyd3oxazgv;
        this.name = bsUTWEAMAI.R7N8DF4OVS();
        this.hidden = bsUTWEAMAI.OyIbF7L6XB();
        this.lottieDrawable = wja3o2vx62;
        this.type = bsUTWEAMAI.BsUTWEAMAI();
        path2.setFillType(bsUTWEAMAI.eyd3OXAZgV());
        this.cacheSteps = (int) (cwbn6pumkk.DxDJysLV5r() / 32.0f);
        C3217BsUTWEAMAI eyd3OXAZgV = bsUTWEAMAI.DxDJysLV5r().eyd3OXAZgV();
        this.colorAnimation = eyd3OXAZgV;
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        C3217BsUTWEAMAI eyd3OXAZgV2 = bsUTWEAMAI.cWbN6pumKk().eyd3OXAZgV();
        this.opacityAnimation = eyd3OXAZgV2;
        eyd3OXAZgV2.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV2);
        C3217BsUTWEAMAI eyd3OXAZgV3 = bsUTWEAMAI.SJowARcXwM().eyd3OXAZgV();
        this.startPointAnimation = eyd3OXAZgV3;
        eyd3OXAZgV3.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV3);
        C3217BsUTWEAMAI eyd3OXAZgV4 = bsUTWEAMAI.Wja3o2vx62().eyd3OXAZgV();
        this.endPointAnimation = eyd3OXAZgV4;
        eyd3OXAZgV4.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV4);
        if (eyd3oxazgv.OooO0OO() != null) {
            C3234OyIbF7L6XB OooOOoo = eyd3oxazgv.OooO0OO().HISPj7KHQ7.eyd3OXAZgV();
            this.blurAnimation = OooOOoo;
            OooOOoo.HISPj7KHQ7(this);
            eyd3oxazgv.SJowARcXwM(this.blurAnimation);
        }
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix, boolean z) {
        this.path.reset();
        for (int i = 0; i < this.paths.size(); i++) {
            this.path.addPath(this.paths.get(i).getPath(), matrix);
        }
        this.path.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        C3321OyIbF7L6XB.cWbN6pumKk(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2, this);
    }

    public final void HISPj7KHQ7() {
        this.lottieDrawable.invalidateSelf();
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

    public final void Wja3o2vx62(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) list2.get(i);
            if (dxDJysLV5r instanceof OooO0o) {
                this.paths.add((OooO0o) dxDJysLV5r);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: android.graphics.LinearGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v31, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v33, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v8, resolved type: android.graphics.RadialGradient} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v34, resolved type: android.graphics.RadialGradient} */
    /* JADX WARNING: type inference failed for: r5v25, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(android.graphics.Canvas r23, android.graphics.Matrix r24, int r25, oOOO0O0O.o00ooO00.C3324Wja3o2vx62 r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            r2 = r26
            boolean r3 = r0.hidden
            if (r3 == 0) goto L_0x000b
            return
        L_0x000b:
            boolean r3 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            java.lang.String r4 = "GradientFillContent#draw"
            if (r3 == 0) goto L_0x0016
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r4)
        L_0x0016:
            android.graphics.Path r3 = r0.path
            r3.reset()
            r3 = 0
            r5 = r3
        L_0x001d:
            java.util.List<oOOO0O0O.o00oo00O.OooO0o> r6 = r0.paths
            int r6 = r6.size()
            if (r5 >= r6) goto L_0x0039
            android.graphics.Path r6 = r0.path
            java.util.List<oOOO0O0O.o00oo00O.OooO0o> r7 = r0.paths
            java.lang.Object r7 = r7.get(r5)
            oOOO0O0O.o00oo00O.OooO0o r7 = (oOOO0O0O.o00oo00O.OooO0o) r7
            android.graphics.Path r7 = r7.getPath()
            r6.addPath(r7, r1)
            int r5 = r5 + 1
            goto L_0x001d
        L_0x0039:
            android.graphics.Path r5 = r0.path
            android.graphics.RectF r6 = r0.boundsRect
            r5.computeBounds(r6, r3)
            com.airbnb.lottie.model.content.GradientType r5 = r0.type
            com.airbnb.lottie.model.content.GradientType r6 = com.airbnb.lottie.model.content.GradientType.LINEAR
            r7 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 2
            r10 = 0
            if (r5 != r6) goto L_0x00ba
            int r5 = r22.SJowARcXwM()
            oOOO0O0O.OoooOo0.SJowARcXwM r6 = r0.linearGradientCache
            long r11 = (long) r5
            java.lang.Object r5 = r6.DxDJysLV5r(r11)
            android.graphics.LinearGradient r5 = (android.graphics.LinearGradient) r5
            if (r5 == 0) goto L_0x005c
            goto L_0x0133
        L_0x005c:
            oOOO0O0O.o00oo0.BsUTWEAMAI r5 = r0.startPointAnimation
            java.lang.Object r5 = r5.R7N8DF4OVS()
            android.graphics.PointF r5 = (android.graphics.PointF) r5
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = r0.endPointAnimation
            java.lang.Object r6 = r6.R7N8DF4OVS()
            android.graphics.PointF r6 = (android.graphics.PointF) r6
            oOOO0O0O.o00oo0.BsUTWEAMAI r13 = r0.colorAnimation
            java.lang.Object r13 = r13.R7N8DF4OVS()
            oOOO0O0O.o00oo0o0.DxDJysLV5r r13 = (oOOO0O0O.o00oo0o0.C3294DxDJysLV5r) r13
            int[] r14 = r13.eyd3OXAZgV()
            int[] r14 = r0.R7N8DF4OVS(r14)
            float[] r13 = r13.DxDJysLV5r()
            int r15 = r14.length
            if (r15 >= r9) goto L_0x0098
            int[] r13 = new int[r9]
            r15 = r14[r3]
            r13[r3] = r15
            r14 = r14[r3]
            r13[r7] = r14
            float[] r9 = new float[r9]
            r9[r3] = r10
            r9[r7] = r8
            r20 = r9
            r19 = r13
            goto L_0x009c
        L_0x0098:
            r20 = r13
            r19 = r14
        L_0x009c:
            android.graphics.LinearGradient r3 = new android.graphics.LinearGradient
            float r15 = r5.x
            float r5 = r5.y
            float r7 = r6.x
            float r6 = r6.y
            android.graphics.Shader$TileMode r21 = android.graphics.Shader.TileMode.CLAMP
            r14 = r3
            r16 = r5
            r17 = r7
            r18 = r6
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            oOOO0O0O.OoooOo0.SJowARcXwM r5 = r0.linearGradientCache
            r5.cWbN6pumKk(r11, r3)
            r5 = r3
            goto L_0x0133
        L_0x00ba:
            int r5 = r22.SJowARcXwM()
            oOOO0O0O.OoooOo0.SJowARcXwM r6 = r0.radialGradientCache
            long r11 = (long) r5
            java.lang.Object r5 = r6.DxDJysLV5r(r11)
            android.graphics.RadialGradient r5 = (android.graphics.RadialGradient) r5
            if (r5 == 0) goto L_0x00ca
            goto L_0x0133
        L_0x00ca:
            oOOO0O0O.o00oo0.BsUTWEAMAI r5 = r0.startPointAnimation
            java.lang.Object r5 = r5.R7N8DF4OVS()
            android.graphics.PointF r5 = (android.graphics.PointF) r5
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = r0.endPointAnimation
            java.lang.Object r6 = r6.R7N8DF4OVS()
            android.graphics.PointF r6 = (android.graphics.PointF) r6
            oOOO0O0O.o00oo0.BsUTWEAMAI r13 = r0.colorAnimation
            java.lang.Object r13 = r13.R7N8DF4OVS()
            oOOO0O0O.o00oo0o0.DxDJysLV5r r13 = (oOOO0O0O.o00oo0o0.C3294DxDJysLV5r) r13
            int[] r14 = r13.eyd3OXAZgV()
            int[] r14 = r0.R7N8DF4OVS(r14)
            float[] r13 = r13.DxDJysLV5r()
            int r15 = r14.length
            if (r15 >= r9) goto L_0x0106
            int[] r13 = new int[r9]
            r15 = r14[r3]
            r13[r3] = r15
            r14 = r14[r3]
            r13[r7] = r14
            float[] r9 = new float[r9]
            r9[r3] = r10
            r9[r7] = r8
            r19 = r9
            r18 = r13
            goto L_0x010a
        L_0x0106:
            r19 = r13
            r18 = r14
        L_0x010a:
            float r15 = r5.x
            float r3 = r5.y
            float r5 = r6.x
            float r6 = r6.y
            float r5 = r5 - r15
            double r7 = (double) r5
            float r6 = r6 - r3
            double r5 = (double) r6
            double r5 = java.lang.Math.hypot(r7, r5)
            float r5 = (float) r5
            int r6 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r6 > 0) goto L_0x0122
            r5 = 981668463(0x3a83126f, float:0.001)
        L_0x0122:
            r17 = r5
            android.graphics.RadialGradient r5 = new android.graphics.RadialGradient
            android.graphics.Shader$TileMode r20 = android.graphics.Shader.TileMode.CLAMP
            r14 = r5
            r16 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20)
            oOOO0O0O.OoooOo0.SJowARcXwM r3 = r0.radialGradientCache
            r3.cWbN6pumKk(r11, r5)
        L_0x0133:
            r5.setLocalMatrix(r1)
            android.graphics.Paint r1 = r0.paint
            r1.setShader(r5)
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.colorFilterAnimation
            if (r1 == 0) goto L_0x014a
            android.graphics.Paint r3 = r0.paint
            java.lang.Object r1 = r1.R7N8DF4OVS()
            android.graphics.ColorFilter r1 = (android.graphics.ColorFilter) r1
            r3.setColorFilter(r1)
        L_0x014a:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.blurAnimation
            if (r1 == 0) goto L_0x0177
            java.lang.Object r1 = r1.R7N8DF4OVS()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r3 != 0) goto L_0x0163
            android.graphics.Paint r3 = r0.paint
            r5 = 0
            r3.setMaskFilter(r5)
            goto L_0x0175
        L_0x0163:
            float r3 = r0.HISPj7KHQ7
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0175
            android.graphics.BlurMaskFilter r3 = new android.graphics.BlurMaskFilter
            android.graphics.BlurMaskFilter$Blur r5 = android.graphics.BlurMaskFilter.Blur.NORMAL
            r3.<init>(r1, r5)
            android.graphics.Paint r5 = r0.paint
            r5.setMaskFilter(r3)
        L_0x0175:
            r0.HISPj7KHQ7 = r1
        L_0x0177:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.opacityAnimation
            java.lang.Object r1 = r1.R7N8DF4OVS()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            float r1 = (float) r1
            r3 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r3
            r3 = r25
            float r3 = (float) r3
            float r3 = r3 * r1
            int r3 = (int) r3
            int r3 = oOOO0O0O.o00ooO00.C3321OyIbF7L6XB.eyd3OXAZgV(r3)
            android.graphics.Paint r5 = r0.paint
            r5.setAlpha(r3)
            if (r2 == 0) goto L_0x01a0
            r3 = 1132396544(0x437f0000, float:255.0)
            float r1 = r1 * r3
            int r1 = (int) r1
            android.graphics.Paint r3 = r0.paint
            r2.eyd3OXAZgV(r1, r3)
        L_0x01a0:
            android.graphics.Path r1 = r0.path
            android.graphics.Paint r2 = r0.paint
            r3 = r23
            r3.drawPath(r1, r2)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x01b2
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r4)
        L_0x01b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo00O.OyIbF7L6XB.cWbN6pumKk(android.graphics.Canvas, android.graphics.Matrix, int, oOOO0O0O.o00ooO00.Wja3o2vx62):void");
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        PointF pointF = C3191OooOOOo.HISPj7KHQ7;
        if (obj == 4) {
            this.opacityAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOo0o) {
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorFilterAnimation;
            if (bsUTWEAMAI != null) {
                this.layer.OooO0o0(bsUTWEAMAI);
            }
            if (eyd3oxazgv == null) {
                this.colorFilterAnimation = null;
                return;
            }
            C3232OooOOO oooOOO = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.colorFilterAnimation = oooOOO;
            oooOOO.HISPj7KHQ7(this);
            this.layer.SJowARcXwM(this.colorFilterAnimation);
        } else if (obj == C3191OooOOOo.OooOo) {
            C3232OooOOO oooOOO2 = this.colorCallbackAnimation;
            if (oooOOO2 != null) {
                this.layer.OooO0o0(oooOOO2);
            }
            if (eyd3oxazgv == null) {
                this.colorCallbackAnimation = null;
                return;
            }
            this.linearGradientCache.HISPj7KHQ7();
            this.radialGradientCache.HISPj7KHQ7();
            C3232OooOOO oooOOO3 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.colorCallbackAnimation = oooOOO3;
            oooOOO3.HISPj7KHQ7(this);
            this.layer.SJowARcXwM(this.colorCallbackAnimation);
        } else if (obj == C3191OooOOOo.BsUTWEAMAI) {
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.blurAnimation;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI2.OooO0OO(eyd3oxazgv);
                return;
            }
            C3232OooOOO oooOOO4 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.blurAnimation = oooOOO4;
            oooOOO4.HISPj7KHQ7(this);
            this.layer.SJowARcXwM(this.blurAnimation);
        }
    }

    public final String getName() {
        return this.name;
    }
}
