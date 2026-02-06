package androidx.compose.ui.graphics.colorspace;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000o0.C1125DxDJysLV5r;
import oOOO0O0O.o00000o0.C1127OooO0Oo;
import oOOO0O0O.o00000o0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class Wja3o2vx62 extends C1125DxDJysLV5r {
    private static final Function1<Double, Double> DoubleIdentity = Rgb$Companion$DoubleIdentity$1.INSTANCE;
    private final Function1<Double, Double> eotf;
    private final Function1<Double, Double> eotfOrig;
    private final float[] inverseTransform;
    private final boolean isSrgb;
    private final boolean isWideGamut;
    /* access modifiers changed from: private */
    public final float max;
    /* access modifiers changed from: private */
    public final float min;
    private final Function1<Double, Double> oetf;
    private final Function1<Double, Double> oetfOrig;
    private final float[] primaries;
    private final OooO0OO transferParameters;
    private final float[] transform;
    private final C1127OooO0Oo whitePoint;

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x022d, code lost:
        if (oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r4[4] - r4[0], r4[5] - r4[1], r10[4], r10[5]) >= 0.0f) goto L_0x023f;
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0249  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(java.lang.String r34, float[] r35, oOOO0O0O.o00000o0.C1127OooO0Oo r36, float[] r37, kotlin.jvm.functions.Function1 r38, kotlin.jvm.functions.Function1 r39, float r40, float r41, oOOO0O0O.o00000o0.OooO0OO r42, int r43) {
        /*
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = r35
            r3 = r36
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r43
            r12 = 9
            r13 = 0
            r16 = 4
            r17 = 5
            r10 = 6
            r11 = 1
            java.lang.String r15 = "name"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r15)
            java.lang.String r15 = "primaries"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r15)
            java.lang.String r15 = "whitePoint"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r15)
            java.lang.String r15 = "oetf"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r15)
            java.lang.String r15 = "eotf"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r15)
            long r14 = oOOO0O0O.o00000o0.C1134eyd3OXAZgV.Rgb
            r0.<init>(r1, r14, r9)
            r0.whitePoint = r3
            r0.min = r7
            r0.max = r8
            r1 = r42
            r0.transferParameters = r1
            r0.oetfOrig = r5
            androidx.compose.ui.graphics.colorspace.Rgb$oetf$1 r1 = new androidx.compose.ui.graphics.colorspace.Rgb$oetf$1
            r1.<init>(r0)
            r0.oetf = r1
            r0.eotfOrig = r6
            androidx.compose.ui.graphics.colorspace.Rgb$eotf$1 r1 = new androidx.compose.ui.graphics.colorspace.Rgb$eotf$1
            r1.<init>(r0)
            r0.eotf = r1
            int r1 = r2.length
            if (r1 == r10) goto L_0x0068
            int r1 = r2.length
            if (r1 != r12) goto L_0x0060
            goto L_0x0068
        L_0x0060:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ"
            r1.<init>(r2)
            throw r1
        L_0x0068:
            int r1 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x02cd
            float[] r1 = new float[r10]
            int r14 = r2.length
            if (r14 != r12) goto L_0x00ae
            r14 = r2[r13]
            r15 = r2[r11]
            float r22 = r14 + r15
            r21 = 2
            r23 = r2[r21]
            float r22 = r22 + r23
            float r14 = r14 / r22
            r1[r13] = r14
            float r15 = r15 / r22
            r1[r11] = r15
            r14 = 3
            r15 = r2[r14]
            r20 = r2[r16]
            float r22 = r15 + r20
            r23 = r2[r17]
            float r22 = r22 + r23
            float r15 = r15 / r22
            r21 = 2
            r1[r21] = r15
            float r20 = r20 / r22
            r1[r14] = r20
            r14 = r2[r10]
            r15 = 7
            r22 = r2[r15]
            float r15 = r14 + r22
            r18 = 8
            r2 = r2[r18]
            float r15 = r15 + r2
            float r14 = r14 / r15
            r1[r16] = r14
            float r22 = r22 / r15
            r1[r17] = r22
            goto L_0x00b1
        L_0x00ae:
            java.lang.System.arraycopy(r2, r13, r1, r13, r10)
        L_0x00b1:
            r0.primaries = r1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r4 != 0) goto L_0x0145
            r4 = r1[r13]
            r14 = r1[r11]
            r15 = 2
            r22 = r1[r15]
            r15 = 3
            r23 = r1[r15]
            r15 = r1[r16]
            r24 = r1[r17]
            float r25 = r36.HISPj7KHQ7()
            float r26 = r36.Wja3o2vx62()
            float r10 = (float) r11
            float r27 = r10 - r4
            float r27 = r27 / r14
            float r28 = r10 - r22
            float r28 = r28 / r23
            float r29 = r10 - r15
            float r29 = r29 / r24
            float r10 = r10 - r25
            float r10 = r10 / r26
            float r30 = r4 / r14
            float r31 = r22 / r23
            float r32 = r15 / r24
            float r25 = r25 / r26
            float r10 = r10 - r27
            float r31 = r31 - r30
            float r10 = r10 * r31
            float r25 = r25 - r30
            float r28 = r28 - r27
            float r26 = r25 * r28
            float r10 = r10 - r26
            float r29 = r29 - r27
            float r29 = r29 * r31
            float r32 = r32 - r30
            float r28 = r28 * r32
            float r29 = r29 - r28
            float r10 = r10 / r29
            float r32 = r32 * r10
            float r25 = r25 - r32
            float r25 = r25 / r31
            float r26 = r2 - r25
            float r26 = r26 - r10
            float r27 = r26 / r14
            float r28 = r25 / r23
            float r29 = r10 / r24
            float r30 = r27 * r4
            float r4 = r2 - r4
            float r4 = r4 - r14
            float r4 = r4 * r27
            float r14 = r28 * r22
            float r22 = r2 - r22
            float r22 = r22 - r23
            float r22 = r22 * r28
            float r23 = r29 * r15
            float r15 = r2 - r15
            float r15 = r15 - r24
            float r15 = r15 * r29
            float[] r12 = new float[r12]
            r12[r13] = r30
            r12[r11] = r26
            r21 = 2
            r12[r21] = r4
            r4 = 3
            r12[r4] = r14
            r12[r16] = r25
            r12[r17] = r22
            r4 = 6
            r12[r4] = r23
            r4 = 7
            r12[r4] = r10
            r4 = 8
            r12[r4] = r15
            r0.transform = r12
            goto L_0x014a
        L_0x0145:
            int r10 = r4.length
            if (r10 != r12) goto L_0x02b8
            r0.transform = r4
        L_0x014a:
            float[] r4 = r0.transform
            float[] r4 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo0oO(r4)
            r0.inverseTransform = r4
            float r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0Oo(r1)
            float[] r10 = androidx.compose.ui.graphics.colorspace.HISPj7KHQ7.OooO0o()
            float r10 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooO0Oo(r10)
            float r4 = r4 / r10
            r10 = 1063675494(0x3f666666, float:0.9)
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 <= 0) goto L_0x0233
            float[] r4 = androidx.compose.ui.graphics.colorspace.HISPj7KHQ7.OooOO0O()
            r12 = r1[r13]
            r14 = r4[r13]
            float r12 = r12 - r14
            r15 = r1[r11]
            r18 = r4[r11]
            float r15 = r15 - r18
            r19 = 2
            r22 = r1[r19]
            r23 = r4[r19]
            float r22 = r22 - r23
            r19 = 3
            r23 = r1[r19]
            r24 = r4[r19]
            float r23 = r23 - r24
            r19 = r1[r16]
            r24 = r4[r16]
            float r19 = r19 - r24
            r25 = r1[r17]
            r26 = r4[r17]
            float r25 = r25 - r26
            r2 = 6
            float[] r10 = new float[r2]
            r10[r13] = r12
            r10[r11] = r15
            r2 = 2
            r10[r2] = r22
            r2 = 3
            r10[r2] = r23
            r10[r16] = r19
            r10[r17] = r25
            r2 = r10[r13]
            r12 = r10[r11]
            float r14 = r14 - r24
            float r15 = r18 - r26
            float r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r2, r12, r14, r15)
            r12 = 0
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 < 0) goto L_0x0233
            r2 = r4[r13]
            r14 = 2
            r15 = r4[r14]
            float r2 = r2 - r15
            r15 = r4[r11]
            r18 = 3
            r19 = r4[r18]
            float r15 = r15 - r19
            r14 = r10[r13]
            r13 = r10[r11]
            float r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r2, r15, r14, r13)
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 >= 0) goto L_0x01ce
            goto L_0x0230
        L_0x01ce:
            r2 = 2
            r12 = r10[r2]
            r13 = r10[r18]
            r14 = r4[r2]
            r15 = 0
            r20 = r4[r15]
            float r14 = r14 - r20
            r15 = r4[r18]
            r20 = r4[r11]
            float r15 = r15 - r20
            float r12 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r12, r13, r14, r15)
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 < 0) goto L_0x0230
            r12 = r4[r2]
            r14 = r4[r16]
            float r12 = r12 - r14
            r14 = r4[r18]
            r15 = r4[r17]
            float r14 = r14 - r15
            r15 = r10[r2]
            r11 = r10[r18]
            float r11 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r12, r14, r15, r11)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L_0x0200
            goto L_0x0230
        L_0x0200:
            r11 = r10[r16]
            r12 = r10[r17]
            r13 = r4[r16]
            r2 = r4[r2]
            float r13 = r13 - r2
            r2 = r4[r17]
            r14 = r4[r18]
            float r2 = r2 - r14
            float r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r11, r12, r13, r2)
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x0230
            r2 = r4[r16]
            r15 = 0
            r12 = r4[r15]
            float r2 = r2 - r12
            r12 = r4[r17]
            r13 = 1
            r4 = r4[r13]
            float r12 = r12 - r4
            r4 = r10[r16]
            r10 = r10[r17]
            float r2 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOo0O(r2, r12, r4, r10)
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x0231
            goto L_0x023f
        L_0x0230:
            r15 = 0
        L_0x0231:
            r2 = 0
            goto L_0x0235
        L_0x0233:
            r15 = r13
            goto L_0x0231
        L_0x0235:
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0241
            r2 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0241
        L_0x023f:
            r2 = 1
            goto L_0x0242
        L_0x0241:
            r2 = r15
        L_0x0242:
            r0.isWideGamut = r2
            if (r9 != 0) goto L_0x0249
            r13 = 1
            goto L_0x02b5
        L_0x0249:
            float[] r2 = androidx.compose.ui.graphics.colorspace.HISPj7KHQ7.OooOO0O()
            java.lang.String r4 = "b"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r4)
            if (r1 != r2) goto L_0x0256
        L_0x0254:
            r10 = 1
            goto L_0x0279
        L_0x0256:
            r4 = r15
            r9 = 6
        L_0x0258:
            if (r4 >= r9) goto L_0x0254
            r10 = r1[r4]
            r11 = r2[r4]
            int r10 = java.lang.Float.compare(r10, r11)
            if (r10 == 0) goto L_0x0276
            r10 = r1[r4]
            r11 = r2[r4]
            float r10 = r10 - r11
            float r10 = java.lang.Math.abs(r10)
            r11 = 981668463(0x3a83126f, float:0.001)
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L_0x0276
        L_0x0274:
            r13 = r15
            goto L_0x02b5
        L_0x0276:
            r10 = 1
            int r4 = r4 + r10
            goto L_0x0258
        L_0x0279:
            oOOO0O0O.o00000o0.OooO0Oo r1 = oOOO0O0O.o00000o0.C1131SJowARcXwM.BsUTWEAMAI()
            boolean r1 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOO0(r3, r1)
            if (r1 != 0) goto L_0x0284
            goto L_0x0274
        L_0x0284:
            r1 = 0
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0274
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0274
            androidx.compose.ui.graphics.colorspace.Wja3o2vx62 r1 = androidx.compose.ui.graphics.colorspace.HISPj7KHQ7.OooOO0()
            r2 = 0
        L_0x0295:
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r4 > 0) goto L_0x02b4
            kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> r4 = r1.oetfOrig
            boolean r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOOO(r2, r5, r4)
            if (r4 != 0) goto L_0x02a4
            goto L_0x0274
        L_0x02a4:
            kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> r4 = r1.eotfOrig
            boolean r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OooOOO(r2, r6, r4)
            if (r4 != 0) goto L_0x02ad
            goto L_0x0274
        L_0x02ad:
            r7 = 4571171282956062736(0x3f70101010101010, double:0.00392156862745098)
            double r2 = r2 + r7
            goto L_0x0295
        L_0x02b4:
            r13 = r10
        L_0x02b5:
            r0.isSrgb = r13
            return
        L_0x02b8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Transform must have 9 entries! Has "
            r2.<init>(r3)
            int r3 = r4.length
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x02cd:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid range: min="
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r3 = ", max="
            r2.append(r3)
            r2.append(r8)
            java.lang.String r3 = "; min must be strictly < max"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Wja3o2vx62.<init>(java.lang.String, float[], oOOO0O0O.o00000o0.OooO0Oo, float[], kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, float, float, oOOO0O0O.o00000o0.OooO0OO, int):void");
    }

    public final float BsUTWEAMAI(int i) {
        return this.min;
    }

    public final float DxDJysLV5r(int i) {
        return this.max;
    }

    public final float[] HISPj7KHQ7(float[] fArr) {
        C8255OooO0o0.OooOOO0(fArr, "v");
        C8259OooOO0O.OoooOoo(this.inverseTransform, fArr);
        fArr[0] = (float) this.oetf.invoke(Double.valueOf((double) fArr[0])).doubleValue();
        fArr[1] = (float) this.oetf.invoke(Double.valueOf((double) fArr[1])).doubleValue();
        fArr[2] = (float) this.oetf.invoke(Double.valueOf((double) fArr[2])).doubleValue();
        return fArr;
    }

    public final C1127OooO0Oo OooO() {
        return this.whitePoint;
    }

    public final Function1 OooO0OO() {
        return this.eotf;
    }

    public final Function1 OooO0Oo() {
        return this.eotfOrig;
    }

    public final Function1 OooO0o() {
        return this.oetf;
    }

    public final float[] OooO0o0() {
        return this.inverseTransform;
    }

    public final Function1 OooO0oO() {
        return this.oetfOrig;
    }

    public final float[] OooO0oo() {
        return this.transform;
    }

    public final float[] OyIbF7L6XB(float[] fArr) {
        fArr[0] = (float) this.eotf.invoke(Double.valueOf((double) fArr[0])).doubleValue();
        fArr[1] = (float) this.eotf.invoke(Double.valueOf((double) fArr[1])).doubleValue();
        fArr[2] = (float) this.eotf.invoke(Double.valueOf((double) fArr[2])).doubleValue();
        C8259OooOO0O.OoooOoo(this.transform, fArr);
        return fArr;
    }

    public final boolean SJowARcXwM() {
        return this.isSrgb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(Wja3o2vx62.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass())) || !super.equals(obj)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        if (Float.compare(wja3o2vx62.min, this.min) != 0 || Float.compare(wja3o2vx62.max, this.max) != 0 || !C8255OooO0o0.OooO0o(this.whitePoint, wja3o2vx62.whitePoint) || !Arrays.equals(this.primaries, wja3o2vx62.primaries)) {
            return false;
        }
        OooO0OO oooO0OO = this.transferParameters;
        if (oooO0OO != null) {
            return oooO0OO.equals(wja3o2vx62.transferParameters);
        }
        if (wja3o2vx62.transferParameters == null) {
            return true;
        }
        if (!C8255OooO0o0.OooO0o(this.oetfOrig, wja3o2vx62.oetfOrig)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.eotfOrig, wja3o2vx62.eotfOrig);
    }

    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.primaries) + ((this.whitePoint.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.min;
        int i = 0;
        int floatToIntBits = (hashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.max;
        int floatToIntBits2 = (floatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        OooO0OO oooO0OO = this.transferParameters;
        if (oooO0OO != null) {
            i = oooO0OO.hashCode();
        }
        int i2 = floatToIntBits2 + i;
        if (this.transferParameters != null) {
            return i2;
        }
        return this.eotfOrig.hashCode() + ((this.oetfOrig.hashCode() + (i2 * 31)) * 31);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(java.lang.String r12, float[] r13, oOOO0O0O.o00000o0.C1127OooO0Oo r14, oOOO0O0O.o00000o0.OooO0OO r15, int r16) {
        /*
            r11 = this;
            r9 = r15
            java.lang.String r0 = "whitePoint"
            r3 = r14
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            double r0 = r15.BsUTWEAMAI()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0020
            double r0 = r15.R7N8DF4OVS()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0020
            androidx.compose.ui.graphics.colorspace.Rgb$1 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$1
            r0.<init>(r15)
        L_0x001e:
            r6 = r0
            goto L_0x0026
        L_0x0020:
            androidx.compose.ui.graphics.colorspace.Rgb$2 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$2
            r0.<init>(r15)
            goto L_0x001e
        L_0x0026:
            double r0 = r15.BsUTWEAMAI()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x003d
            double r0 = r15.R7N8DF4OVS()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x003d
            androidx.compose.ui.graphics.colorspace.Rgb$3 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$3
            r0.<init>(r15)
        L_0x003b:
            r7 = r0
            goto L_0x0043
        L_0x003d:
            androidx.compose.ui.graphics.colorspace.Rgb$4 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$4
            r0.<init>(r15)
            goto L_0x003b
        L_0x0043:
            r8 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r10 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r6
            r6 = r7
            r7 = r10
            r9 = r15
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Wja3o2vx62.<init>(java.lang.String, float[], oOOO0O0O.o00000o0.OooO0Oo, oOOO0O0O.o00000o0.OooO0OO, int):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(java.lang.String r16, float[] r17, oOOO0O0O.o00000o0.C1127OooO0Oo r18, double r19, float r21, float r22, int r23) {
        /*
            r15 = this;
            r1 = r19
            java.lang.String r0 = "whitePoint"
            r11 = r18
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0013
            kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> r3 = DoubleIdentity
        L_0x0011:
            r12 = r3
            goto L_0x0019
        L_0x0013:
            androidx.compose.ui.graphics.colorspace.Rgb$5 r3 = new androidx.compose.ui.graphics.colorspace.Rgb$5
            r3.<init>(r1)
            goto L_0x0011
        L_0x0019:
            if (r0 != 0) goto L_0x001f
            kotlin.jvm.functions.Function1<java.lang.Double, java.lang.Double> r0 = DoubleIdentity
        L_0x001d:
            r13 = r0
            goto L_0x0025
        L_0x001f:
            androidx.compose.ui.graphics.colorspace.Rgb$6 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$6
            r0.<init>(r1)
            goto L_0x001d
        L_0x0025:
            oOOO0O0O.o00000o0.OooO0OO r14 = new oOOO0O0O.o00000o0.OooO0OO
            r7 = 0
            r9 = 0
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r5 = 0
            r0 = r14
            r1 = r19
            r0.<init>(r1, r3, r5, r7, r9)
            r5 = 0
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r6 = r12
            r7 = r13
            r8 = r21
            r9 = r22
            r10 = r14
            r11 = r23
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Wja3o2vx62.<init>(java.lang.String, float[], oOOO0O0O.o00000o0.OooO0Oo, double, float, float, int):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(Wja3o2vx62 wja3o2vx62, float[] fArr, C1127OooO0Oo oooO0Oo) {
        this(wja3o2vx62.cWbN6pumKk(), wja3o2vx62.primaries, oooO0Oo, fArr, wja3o2vx62.oetfOrig, wja3o2vx62.eotfOrig, wja3o2vx62.min, wja3o2vx62.max, wja3o2vx62.transferParameters, -1);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "colorSpace");
        C8255OooO0o0.OooOOO0(oooO0Oo, "whitePoint");
    }
}
