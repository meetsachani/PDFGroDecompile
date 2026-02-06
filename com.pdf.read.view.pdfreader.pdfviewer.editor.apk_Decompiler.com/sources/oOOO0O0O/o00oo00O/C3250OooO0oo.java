package oOOO0O0O.o00oo00O;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.OyIbF7L6XB;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo00O.OooO0oo  reason: case insensitive filesystem */
public final class C3250OooO0oo implements OooO0o, C3219HISPj7KHQ7, OooO0OO {
    private static final float POLYGON_MAGIC_NUMBER = 0.25f;
    private static final float POLYSTAR_MAGIC_NUMBER = 0.47829f;
    private final boolean hidden;
    private final C3217BsUTWEAMAI innerRadiusAnimation;
    private final C3217BsUTWEAMAI innerRoundednessAnimation;
    private boolean isPathValid;
    private final boolean isReversed;
    private final Path lastSegmentPath = new Path();
    private final PathMeasure lastSegmentPathMeasure = new PathMeasure();
    private final float[] lastSegmentPosition = new float[2];
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final C3217BsUTWEAMAI outerRadiusAnimation;
    private final C3217BsUTWEAMAI outerRoundednessAnimation;
    private final Path path = new Path();
    private final C3217BsUTWEAMAI pointsAnimation;
    private final C3217BsUTWEAMAI positionAnimation;
    private final C3217BsUTWEAMAI rotationAnimation;
    private final C3253eyd3OXAZgV trimPaths = new C3253eyd3OXAZgV();
    private final PolystarShape$Type type;

    public C3250OooO0oo(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, OyIbF7L6XB oyIbF7L6XB) {
        this.lottieDrawable = wja3o2vx62;
        this.name = oyIbF7L6XB.DxDJysLV5r();
        PolystarShape$Type OooO00o = oyIbF7L6XB.OooO00o();
        this.type = OooO00o;
        this.hidden = oyIbF7L6XB.OooO0O0();
        this.isReversed = oyIbF7L6XB.OooO0OO();
        C3234OyIbF7L6XB OooOOoo = oyIbF7L6XB.cWbN6pumKk().eyd3OXAZgV();
        this.pointsAnimation = OooOOoo;
        C3217BsUTWEAMAI eyd3OXAZgV = oyIbF7L6XB.SJowARcXwM().eyd3OXAZgV();
        this.positionAnimation = eyd3OXAZgV;
        C3234OyIbF7L6XB OooOOoo2 = oyIbF7L6XB.OyIbF7L6XB().eyd3OXAZgV();
        this.rotationAnimation = OooOOoo2;
        C3234OyIbF7L6XB OooOOoo3 = oyIbF7L6XB.BsUTWEAMAI().eyd3OXAZgV();
        this.outerRadiusAnimation = OooOOoo3;
        C3234OyIbF7L6XB OooOOoo4 = oyIbF7L6XB.R7N8DF4OVS().eyd3OXAZgV();
        this.outerRoundednessAnimation = OooOOoo4;
        PolystarShape$Type polystarShape$Type = PolystarShape$Type.STAR;
        if (OooO00o == polystarShape$Type) {
            this.innerRadiusAnimation = oyIbF7L6XB.Wja3o2vx62().eyd3OXAZgV();
            this.innerRoundednessAnimation = oyIbF7L6XB.eyd3OXAZgV().eyd3OXAZgV();
        } else {
            this.innerRadiusAnimation = null;
            this.innerRoundednessAnimation = null;
        }
        eyd3oxazgv.SJowARcXwM(OooOOoo);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        eyd3oxazgv.SJowARcXwM(OooOOoo2);
        eyd3oxazgv.SJowARcXwM(OooOOoo3);
        eyd3oxazgv.SJowARcXwM(OooOOoo4);
        if (OooO00o == polystarShape$Type) {
            eyd3oxazgv.SJowARcXwM(this.innerRadiusAnimation);
            eyd3oxazgv.SJowARcXwM(this.innerRoundednessAnimation);
        }
        OooOOoo.HISPj7KHQ7(this);
        eyd3OXAZgV.HISPj7KHQ7(this);
        OooOOoo2.HISPj7KHQ7(this);
        OooOOoo3.HISPj7KHQ7(this);
        OooOOoo4.HISPj7KHQ7(this);
        if (OooO00o == polystarShape$Type) {
            this.innerRadiusAnimation.HISPj7KHQ7(this);
            this.innerRoundednessAnimation.HISPj7KHQ7(this);
        }
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        C3321OyIbF7L6XB.cWbN6pumKk(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2, this);
    }

    public final void HISPj7KHQ7() {
        this.isPathValid = false;
        this.lottieDrawable.invalidateSelf();
    }

    public final void Wja3o2vx62(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) arrayList.get(i);
                if (dxDJysLV5r instanceof OooOOO) {
                    OooOOO oooOOO = (OooOOO) dxDJysLV5r;
                    if (oooOOO.OyIbF7L6XB() == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                        this.trimPaths.HISPj7KHQ7(oooOOO);
                        oooOOO.eyd3OXAZgV(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        C3217BsUTWEAMAI bsUTWEAMAI;
        C3217BsUTWEAMAI bsUTWEAMAI2;
        if (obj == C3191OooOOOo.OooO) {
            this.pointsAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOO0) {
            this.rotationAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OyIbF7L6XB) {
            this.positionAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOO0O && (bsUTWEAMAI2 = this.innerRadiusAnimation) != null) {
            bsUTWEAMAI2.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOO0o) {
            this.outerRadiusAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOOO0 && (bsUTWEAMAI = this.innerRoundednessAnimation) != null) {
            bsUTWEAMAI.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOOO) {
            this.outerRoundednessAnimation.OooO0OO(eyd3oxazgv);
        }
    }

    public final String getName() {
        return this.name;
    }

    /* JADX WARNING: Removed duplicated region for block: B:70:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x02a6  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x02d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Path getPath() {
        /*
            r43 = this;
            r0 = r43
            boolean r1 = r0.isPathValid
            if (r1 == 0) goto L_0x0009
            android.graphics.Path r1 = r0.path
            return r1
        L_0x0009:
            android.graphics.Path r1 = r0.path
            r1.reset()
            boolean r1 = r0.hidden
            r2 = 1
            if (r1 == 0) goto L_0x0018
            r0.isPathValid = r2
            android.graphics.Path r1 = r0.path
            return r1
        L_0x0018:
            int[] r1 = oOOO0O0O.o00oo00O.C3249OooO0oO.HISPj7KHQ7
            com.airbnb.lottie.model.content.PolystarShape$Type r3 = r0.type
            int r3 = r3.ordinal()
            r1 = r1[r3]
            r9 = 1120403456(0x42c80000, float:100.0)
            r10 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            r12 = 4636033603912859648(0x4056800000000000, double:90.0)
            if (r1 == r2) goto L_0x0199
            r14 = 2
            if (r1 == r14) goto L_0x0035
            goto L_0x0392
        L_0x0035:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.pointsAnimation
            java.lang.Object r1 = r1.R7N8DF4OVS()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            double r14 = (double) r1
            double r14 = java.lang.Math.floor(r14)
            int r1 = (int) r14
            oOOO0O0O.o00oo0.BsUTWEAMAI r14 = r0.rotationAnimation
            if (r14 != 0) goto L_0x004e
            r14 = 0
            goto L_0x0059
        L_0x004e:
            java.lang.Object r14 = r14.R7N8DF4OVS()
            java.lang.Float r14 = (java.lang.Float) r14
            float r14 = r14.floatValue()
            double r14 = (double) r14
        L_0x0059:
            double r14 = r14 - r12
            double r12 = java.lang.Math.toRadians(r14)
            double r14 = (double) r1
            double r10 = r10 / r14
            float r1 = (float) r10
            oOOO0O0O.o00oo0.BsUTWEAMAI r10 = r0.outerRoundednessAnimation
            java.lang.Object r10 = r10.R7N8DF4OVS()
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            float r10 = r10 / r9
            oOOO0O0O.o00oo0.BsUTWEAMAI r9 = r0.outerRadiusAnimation
            java.lang.Object r9 = r9.R7N8DF4OVS()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            double r5 = (double) r9
            double r16 = java.lang.Math.cos(r12)
            r11 = r9
            double r8 = r16 * r5
            float r8 = (float) r8
            double r16 = java.lang.Math.sin(r12)
            double r2 = r16 * r5
            float r2 = (float) r2
            android.graphics.Path r3 = r0.path
            r3.moveTo(r8, r2)
            double r3 = (double) r1
            double r12 = r12 + r3
            double r14 = java.lang.Math.ceil(r14)
            r9 = r8
            r1 = 0
        L_0x0097:
            double r7 = (double) r1
            int r16 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r16 >= 0) goto L_0x0181
            double r16 = java.lang.Math.cos(r12)
            r22 = r3
            double r3 = r16 * r5
            float r3 = (float) r3
            double r16 = java.lang.Math.sin(r12)
            r31 = r12
            double r12 = r16 * r5
            float r4 = (float) r12
            r12 = 0
            int r13 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r13 == 0) goto L_0x015c
            double r12 = (double) r2
            r16 = r5
            double r5 = (double) r9
            double r5 = java.lang.Math.atan2(r12, r5)
            r12 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r5 = r5 - r12
            float r5 = (float) r5
            double r5 = (double) r5
            double r12 = java.lang.Math.cos(r5)
            float r12 = (float) r12
            double r5 = java.lang.Math.sin(r5)
            float r5 = (float) r5
            r13 = r1
            r6 = r2
            double r1 = (double) r4
            r24 = r7
            r8 = r6
            double r6 = (double) r3
            double r1 = java.lang.Math.atan2(r1, r6)
            r6 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r1 = r1 - r6
            float r1 = (float) r1
            double r1 = (double) r1
            double r6 = java.lang.Math.cos(r1)
            float r6 = (float) r6
            double r1 = java.lang.Math.sin(r1)
            float r1 = (float) r1
            float r2 = r11 * r10
            r7 = 1048576000(0x3e800000, float:0.25)
            float r2 = r2 * r7
            float r12 = r12 * r2
            float r5 = r5 * r2
            float r6 = r6 * r2
            float r2 = r2 * r1
            r18 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r26 = r14 - r18
            int r1 = (r24 > r26 ? 1 : (r24 == r26 ? 0 : -1))
            if (r1 != 0) goto L_0x0147
            android.graphics.Path r1 = r0.lastSegmentPath
            r1.reset()
            android.graphics.Path r1 = r0.lastSegmentPath
            r1.moveTo(r9, r8)
            android.graphics.Path r1 = r0.lastSegmentPath
            float r7 = r9 - r12
            float r5 = r8 - r5
            float r6 = r6 + r3
            float r2 = r2 + r4
            r24 = r1
            r25 = r7
            r26 = r5
            r27 = r6
            r28 = r2
            r29 = r3
            r30 = r4
            r24.cubicTo(r25, r26, r27, r28, r29, r30)
            android.graphics.PathMeasure r1 = r0.lastSegmentPathMeasure
            android.graphics.Path r8 = r0.lastSegmentPath
            r9 = 0
            r1.setPath(r8, r9)
            android.graphics.PathMeasure r1 = r0.lastSegmentPathMeasure
            float r8 = r1.getLength()
            r12 = 1065351538(0x3f7ff972, float:0.9999)
            float r8 = r8 * r12
            float[] r12 = r0.lastSegmentPosition
            r9 = 0
            r1.getPosTan(r8, r12, r9)
            android.graphics.Path r1 = r0.path
            float[] r8 = r0.lastSegmentPosition
            r9 = 0
            r29 = r8[r9]
            r12 = 1
            r30 = r8[r12]
            r24 = r1
            r24.cubicTo(r25, r26, r27, r28, r29, r30)
            r1 = r9
            goto L_0x0170
        L_0x0147:
            r1 = 0
            android.graphics.Path r7 = r0.path
            float r25 = r9 - r12
            float r26 = r8 - r5
            float r27 = r3 + r6
            float r28 = r4 + r2
            r24 = r7
            r29 = r3
            r30 = r4
            r24.cubicTo(r25, r26, r27, r28, r29, r30)
            goto L_0x0170
        L_0x015c:
            r13 = r1
            r16 = r5
            r24 = r7
            r1 = 0
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r14 - r5
            int r2 = (r24 > r7 ? 1 : (r24 == r7 ? 0 : -1))
            if (r2 != 0) goto L_0x016b
            goto L_0x0174
        L_0x016b:
            android.graphics.Path r2 = r0.path
            r2.lineTo(r3, r4)
        L_0x0170:
            double r5 = r31 + r22
            r31 = r5
        L_0x0174:
            int r2 = r13 + 1
            r1 = r2
            r9 = r3
            r2 = r4
            r5 = r16
            r3 = r22
            r12 = r31
            goto L_0x0097
        L_0x0181:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.positionAnimation
            java.lang.Object r1 = r1.R7N8DF4OVS()
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            android.graphics.Path r2 = r0.path
            float r3 = r1.x
            float r1 = r1.y
            r2.offset(r3, r1)
            android.graphics.Path r1 = r0.path
            r1.close()
            goto L_0x0392
        L_0x0199:
            r1 = 0
            oOOO0O0O.o00oo0.BsUTWEAMAI r2 = r0.pointsAnimation
            java.lang.Object r2 = r2.R7N8DF4OVS()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            oOOO0O0O.o00oo0.BsUTWEAMAI r3 = r0.rotationAnimation
            if (r3 != 0) goto L_0x01ad
            r14 = 0
            goto L_0x01b8
        L_0x01ad:
            java.lang.Object r3 = r3.R7N8DF4OVS()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            double r14 = (double) r3
        L_0x01b8:
            double r14 = r14 - r12
            double r3 = java.lang.Math.toRadians(r14)
            double r5 = (double) r2
            double r10 = r10 / r5
            float r7 = (float) r10
            boolean r8 = r0.isReversed
            if (r8 == 0) goto L_0x01c7
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r7 = r7 * r8
        L_0x01c7:
            r8 = 1073741824(0x40000000, float:2.0)
            float r10 = r7 / r8
            int r11 = (int) r2
            float r11 = (float) r11
            float r2 = r2 - r11
            r11 = 0
            int r12 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r12 == 0) goto L_0x01d9
            r11 = 1065353216(0x3f800000, float:1.0)
            float r11 = r11 - r2
            float r11 = r11 * r10
            double r13 = (double) r11
            double r3 = r3 + r13
        L_0x01d9:
            oOOO0O0O.o00oo0.BsUTWEAMAI r11 = r0.outerRadiusAnimation
            java.lang.Object r11 = r11.R7N8DF4OVS()
            java.lang.Float r11 = (java.lang.Float) r11
            float r11 = r11.floatValue()
            oOOO0O0O.o00oo0.BsUTWEAMAI r13 = r0.innerRadiusAnimation
            java.lang.Object r13 = r13.R7N8DF4OVS()
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            oOOO0O0O.o00oo0.BsUTWEAMAI r14 = r0.innerRoundednessAnimation
            if (r14 == 0) goto L_0x0201
            java.lang.Object r14 = r14.R7N8DF4OVS()
            java.lang.Float r14 = (java.lang.Float) r14
            float r14 = r14.floatValue()
            float r14 = r14 / r9
            goto L_0x0202
        L_0x0201:
            r14 = 0
        L_0x0202:
            oOOO0O0O.o00oo0.BsUTWEAMAI r15 = r0.outerRoundednessAnimation
            if (r15 == 0) goto L_0x0213
            java.lang.Object r15 = r15.R7N8DF4OVS()
            java.lang.Float r15 = (java.lang.Float) r15
            float r15 = r15.floatValue()
            float r9 = r15 / r9
            goto L_0x0214
        L_0x0213:
            r9 = 0
        L_0x0214:
            if (r12 == 0) goto L_0x023a
            float r15 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.Wja3o2vx62(r11, r13, r2, r13)
            r17 = r9
            double r8 = (double) r15
            double r22 = java.lang.Math.cos(r3)
            r24 = r2
            double r1 = r22 * r8
            float r1 = (float) r1
            double r22 = java.lang.Math.sin(r3)
            double r8 = r8 * r22
            float r2 = (float) r8
            android.graphics.Path r8 = r0.path
            r8.moveTo(r1, r2)
            float r8 = r7 * r24
            r9 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r9
            double r8 = (double) r8
            double r3 = r3 + r8
            goto L_0x0257
        L_0x023a:
            r24 = r2
            r17 = r9
            double r1 = (double) r11
            double r8 = java.lang.Math.cos(r3)
            double r8 = r8 * r1
            float r8 = (float) r8
            double r22 = java.lang.Math.sin(r3)
            double r1 = r1 * r22
            float r2 = (float) r1
            android.graphics.Path r1 = r0.path
            r1.moveTo(r8, r2)
            r9 = r2
            double r1 = (double) r10
            double r3 = r3 + r1
            r1 = r8
            r2 = r9
            r15 = 0
        L_0x0257:
            double r5 = java.lang.Math.ceil(r5)
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r5 = r5 * r8
            r25 = r10
            r8 = 0
            r20 = 0
        L_0x0263:
            double r9 = (double) r8
            int r26 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r26 >= 0) goto L_0x037c
            if (r20 == 0) goto L_0x026f
            r26 = r11
        L_0x026c:
            r21 = 0
            goto L_0x0272
        L_0x026f:
            r26 = r13
            goto L_0x026c
        L_0x0272:
            int r27 = (r15 > r21 ? 1 : (r15 == r21 ? 0 : -1))
            if (r27 == 0) goto L_0x028e
            r22 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r28 = r5 - r22
            int r28 = (r9 > r28 ? 1 : (r9 == r28 ? 0 : -1))
            if (r28 != 0) goto L_0x028b
            float r28 = r7 * r24
            r16 = 1073741824(0x40000000, float:2.0)
            float r28 = r28 / r16
            r42 = r28
            r28 = r7
            r7 = r42
            goto L_0x0296
        L_0x028b:
            r16 = 1073741824(0x40000000, float:2.0)
            goto L_0x0292
        L_0x028e:
            r16 = 1073741824(0x40000000, float:2.0)
            r22 = 4611686018427387904(0x4000000000000000, double:2.0)
        L_0x0292:
            r28 = r7
            r7 = r25
        L_0x0296:
            if (r27 == 0) goto L_0x02a6
            r18 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r29 = r5 - r18
            int r27 = (r9 > r29 ? 1 : (r9 == r29 ? 0 : -1))
            if (r27 != 0) goto L_0x02a6
            r29 = r9
            r27 = r11
            r11 = r15
            goto L_0x02ac
        L_0x02a6:
            r29 = r9
            r27 = r11
            r11 = r26
        L_0x02ac:
            double r9 = (double) r11
            double r31 = java.lang.Math.cos(r3)
            r33 = r5
            double r5 = r31 * r9
            float r5 = (float) r5
            double r31 = java.lang.Math.sin(r3)
            double r9 = r9 * r31
            float r6 = (float) r9
            r9 = 0
            int r10 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r10 != 0) goto L_0x02d5
            int r10 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            if (r10 != 0) goto L_0x02d5
            android.graphics.Path r1 = r0.path
            r1.lineTo(r5, r6)
            r31 = r12
            r21 = r13
            r26 = r14
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L_0x0366
        L_0x02d5:
            double r10 = (double) r2
            r21 = r13
            r26 = r14
            double r13 = (double) r1
            double r10 = java.lang.Math.atan2(r10, r13)
            r13 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r10 = r10 - r13
            float r10 = (float) r10
            double r10 = (double) r10
            double r13 = java.lang.Math.cos(r10)
            float r13 = (float) r13
            double r10 = java.lang.Math.sin(r10)
            float r10 = (float) r10
            r14 = r10
            double r9 = (double) r6
            r31 = r12
            double r11 = (double) r5
            double r9 = java.lang.Math.atan2(r9, r11)
            r11 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r9 = r9 - r11
            float r9 = (float) r9
            double r9 = (double) r9
            double r11 = java.lang.Math.cos(r9)
            float r11 = (float) r11
            double r9 = java.lang.Math.sin(r9)
            float r9 = (float) r9
            if (r20 == 0) goto L_0x0311
            r10 = r26
            goto L_0x0313
        L_0x0311:
            r10 = r17
        L_0x0313:
            if (r20 == 0) goto L_0x0318
            r12 = r17
            goto L_0x031a
        L_0x0318:
            r12 = r26
        L_0x031a:
            if (r20 == 0) goto L_0x031f
            r35 = r21
            goto L_0x0321
        L_0x031f:
            r35 = r27
        L_0x0321:
            if (r20 == 0) goto L_0x0326
            r36 = r27
            goto L_0x0328
        L_0x0326:
            r36 = r21
        L_0x0328:
            float r35 = r35 * r10
            r10 = 1056236141(0x3ef4e26d, float:0.47829)
            float r35 = r35 * r10
            float r13 = r13 * r35
            float r35 = r35 * r14
            float r36 = r36 * r12
            float r36 = r36 * r10
            float r11 = r11 * r36
            float r36 = r36 * r9
            if (r31 == 0) goto L_0x0343
            if (r8 != 0) goto L_0x0346
            float r13 = r13 * r24
            float r35 = r35 * r24
        L_0x0343:
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L_0x0352
        L_0x0346:
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r18 = r33 - r9
            int r12 = (r29 > r18 ? 1 : (r29 == r18 ? 0 : -1))
            if (r12 != 0) goto L_0x0352
            float r11 = r11 * r24
            float r36 = r36 * r24
        L_0x0352:
            android.graphics.Path r12 = r0.path
            float r1 = r1 - r13
            float r37 = r2 - r35
            float r38 = r5 + r11
            float r39 = r6 + r36
            r35 = r12
            r36 = r1
            r40 = r5
            r41 = r6
            r35.cubicTo(r36, r37, r38, r39, r40, r41)
        L_0x0366:
            double r1 = (double) r7
            double r3 = r3 + r1
            r20 = r20 ^ 1
            int r8 = r8 + 1
            r1 = r5
            r2 = r6
            r13 = r21
            r14 = r26
            r11 = r27
            r7 = r28
            r12 = r31
            r5 = r33
            goto L_0x0263
        L_0x037c:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r0.positionAnimation
            java.lang.Object r1 = r1.R7N8DF4OVS()
            android.graphics.PointF r1 = (android.graphics.PointF) r1
            android.graphics.Path r2 = r0.path
            float r3 = r1.x
            float r1 = r1.y
            r2.offset(r3, r1)
            android.graphics.Path r1 = r0.path
            r1.close()
        L_0x0392:
            android.graphics.Path r1 = r0.path
            r1.close()
            oOOO0O0O.o00oo00O.eyd3OXAZgV r1 = r0.trimPaths
            android.graphics.Path r2 = r0.path
            r1.Wja3o2vx62(r2)
            r1 = 1
            r0.isPathValid = r1
            android.graphics.Path r1 = r0.path
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo00O.C3250OooO0oo.getPath():android.graphics.Path");
    }
}
