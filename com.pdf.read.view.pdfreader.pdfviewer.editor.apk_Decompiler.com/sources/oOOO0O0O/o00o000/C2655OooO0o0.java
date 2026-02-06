package oOOO0O0O.o00o000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00o000.OooO0o0  reason: case insensitive filesystem */
public final class C2655OooO0o0 {
    private static final Matrix IDENTITY_MATRIX = new Matrix();
    public float BsUTWEAMAI;
    public float DxDJysLV5r;
    public Paint HISPj7KHQ7;
    public Boolean OooO00o;
    public final C0798eyd3OXAZgV OooO0O0;
    public String OyIbF7L6XB;
    public float R7N8DF4OVS;
    public int SJowARcXwM;
    public Paint Wja3o2vx62;
    public float cWbN6pumKk;
    public final C2651OooO0O0 eyd3OXAZgV;
    private int mChangingConfigurations;
    private final Matrix mFinalPathMatrix;
    private final Path mPath;
    private PathMeasure mPathMeasure;
    private final Path mRenderPath;

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public C2655OooO0o0() {
        this.mFinalPathMatrix = new Matrix();
        this.DxDJysLV5r = 0.0f;
        this.BsUTWEAMAI = 0.0f;
        this.R7N8DF4OVS = 0.0f;
        this.cWbN6pumKk = 0.0f;
        this.SJowARcXwM = 255;
        this.OyIbF7L6XB = null;
        this.OooO00o = null;
        this.OooO0O0 = new C0787OooOOo();
        this.eyd3OXAZgV = new C2651OooO0O0();
        this.mPath = new Path();
        this.mRenderPath = new Path();
    }

    public final void HISPj7KHQ7(Canvas canvas, int i, int i2) {
        Wja3o2vx62(this.eyd3OXAZgV, IDENTITY_MATRIX, canvas, i, i2);
    }

    /* JADX WARNING: type inference failed for: r11v0 */
    /* JADX WARNING: type inference failed for: r11v1, types: [boolean] */
    /* JADX WARNING: type inference failed for: r11v2 */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00ed, code lost:
        if (r0.OooO0O0 != 1.0f) goto L_0x00f2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00o000.C2651OooO0O0 r19, android.graphics.Matrix r20, android.graphics.Canvas r21, int r22, int r23) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            r8 = r21
            r9 = 1
            android.graphics.Matrix r0 = r7.HISPj7KHQ7
            r1 = r20
            r0.set(r1)
            android.graphics.Matrix r0 = r7.DxDJysLV5r
            android.graphics.Matrix r10 = r7.HISPj7KHQ7
            r10.preConcat(r0)
            r21.save()
            r11 = 0
            r12 = r11
        L_0x001a:
            java.util.ArrayList r0 = r7.Wja3o2vx62
            int r1 = r0.size()
            if (r12 >= r1) goto L_0x0228
            java.lang.Object r0 = r0.get(r12)
            oOOO0O0O.o00o000.OooO0OO r0 = (oOOO0O0O.o00o000.C2652OooO0OO) r0
            boolean r1 = r0 instanceof oOOO0O0O.o00o000.C2651OooO0O0
            if (r1 == 0) goto L_0x003f
            r1 = r0
            oOOO0O0O.o00o000.OooO0O0 r1 = (oOOO0O0O.o00o000.C2651OooO0O0) r1
            r0 = r18
            r2 = r10
            r3 = r21
            r4 = r22
            r5 = r23
            r0.Wja3o2vx62(r1, r2, r3, r4, r5)
        L_0x003b:
            r1 = r22
            goto L_0x0224
        L_0x003f:
            boolean r1 = r0 instanceof oOOO0O0O.o00o000.C2653OooO0Oo
            if (r1 == 0) goto L_0x003b
            oOOO0O0O.o00o000.OooO0Oo r0 = (oOOO0O0O.o00o000.C2653OooO0Oo) r0
            r1 = r22
            float r2 = (float) r1
            float r3 = r6.R7N8DF4OVS
            float r2 = r2 / r3
            r3 = r23
            float r4 = (float) r3
            float r5 = r6.cWbN6pumKk
            float r4 = r4 / r5
            float r5 = java.lang.Math.min(r2, r4)
            android.graphics.Matrix r13 = r6.mFinalPathMatrix
            r13.set(r10)
            android.graphics.Matrix r13 = r6.mFinalPathMatrix
            r13.postScale(r2, r4)
            r13 = 4
            float[] r13 = new float[r13]
            r13 = {0, 1065353216, 1065353216, 0} // fill-array
            r10.mapVectors(r13)
            r14 = r13[r11]
            double r14 = (double) r14
            r4 = r13[r9]
            double r2 = (double) r4
            double r2 = java.lang.Math.hypot(r14, r2)
            float r2 = (float) r2
            r3 = 2
            r4 = r13[r3]
            double r14 = (double) r4
            r4 = 3
            r3 = r13[r4]
            r17 = r5
            double r4 = (double) r3
            double r3 = java.lang.Math.hypot(r14, r4)
            float r3 = (float) r3
            r4 = r13[r11]
            r5 = r13[r9]
            r14 = 2
            r14 = r13[r14]
            r15 = 3
            r13 = r13[r15]
            float r4 = r4 * r13
            float r5 = r5 * r14
            float r4 = r4 - r5
            float r2 = java.lang.Math.max(r2, r3)
            r16 = 0
            int r3 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r3 <= 0) goto L_0x00a0
            float r3 = java.lang.Math.abs(r4)
            float r2 = r3 / r2
            goto L_0x00a2
        L_0x00a0:
            r2 = r16
        L_0x00a2:
            int r3 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r3 != 0) goto L_0x00a8
            goto L_0x0224
        L_0x00a8:
            android.graphics.Path r3 = r6.mPath
            r0.getClass()
            r3.reset()
            oOOO0O0O.o000Oo00.BsUTWEAMAI[] r4 = r0.HISPj7KHQ7
            if (r4 == 0) goto L_0x00b7
            oOOO0O0O.o000Oo00.BsUTWEAMAI.BsUTWEAMAI(r4, r3)
        L_0x00b7:
            android.graphics.Path r3 = r6.mPath
            android.graphics.Path r4 = r6.mRenderPath
            r4.reset()
            boolean r4 = r0 instanceof oOOO0O0O.o00o000.C2658OyIbF7L6XB
            if (r4 == 0) goto L_0x00de
            android.graphics.Path r2 = r6.mRenderPath
            int r0 = r0.eyd3OXAZgV
            if (r0 != 0) goto L_0x00cb
            android.graphics.Path$FillType r0 = android.graphics.Path.FillType.WINDING
            goto L_0x00cd
        L_0x00cb:
            android.graphics.Path$FillType r0 = android.graphics.Path.FillType.EVEN_ODD
        L_0x00cd:
            r2.setFillType(r0)
            android.graphics.Path r0 = r6.mRenderPath
            android.graphics.Matrix r2 = r6.mFinalPathMatrix
            r0.addPath(r3, r2)
            android.graphics.Path r0 = r6.mRenderPath
            r8.clipPath(r0)
            goto L_0x0224
        L_0x00de:
            oOOO0O0O.o00o000.OooO00o r0 = (oOOO0O0O.o00o000.C2650OooO00o) r0
            float r4 = r0.OooO00o
            r5 = 0
            int r13 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r13 != 0) goto L_0x00f0
            float r5 = r0.OooO0O0
            r13 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 == 0) goto L_0x0130
            goto L_0x00f2
        L_0x00f0:
            r13 = 1065353216(0x3f800000, float:1.0)
        L_0x00f2:
            float r5 = r0.OooO0OO
            float r4 = r4 + r5
            float r4 = r4 % r13
            float r14 = r0.OooO0O0
            float r14 = r14 + r5
            float r14 = r14 % r13
            android.graphics.PathMeasure r5 = r6.mPathMeasure
            if (r5 != 0) goto L_0x0105
            android.graphics.PathMeasure r5 = new android.graphics.PathMeasure
            r5.<init>()
            r6.mPathMeasure = r5
        L_0x0105:
            android.graphics.PathMeasure r5 = r6.mPathMeasure
            android.graphics.Path r13 = r6.mPath
            r5.setPath(r13, r11)
            android.graphics.PathMeasure r5 = r6.mPathMeasure
            float r5 = r5.getLength()
            float r4 = r4 * r5
            float r14 = r14 * r5
            r3.reset()
            int r13 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r13 <= 0) goto L_0x0127
            android.graphics.PathMeasure r13 = r6.mPathMeasure
            r13.getSegment(r4, r5, r3, r9)
            android.graphics.PathMeasure r4 = r6.mPathMeasure
            r5 = 0
            r4.getSegment(r5, r14, r3, r9)
            goto L_0x012d
        L_0x0127:
            r5 = 0
            android.graphics.PathMeasure r13 = r6.mPathMeasure
            r13.getSegment(r4, r14, r3, r9)
        L_0x012d:
            r3.rLineTo(r5, r5)
        L_0x0130:
            android.graphics.Path r4 = r6.mRenderPath
            android.graphics.Matrix r5 = r6.mFinalPathMatrix
            r4.addPath(r3, r5)
            oOOO0O0O.o000OOoO.DxDJysLV5r r3 = r0.cWbN6pumKk
            boolean r3 = r3.SJowARcXwM()
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r5 = 0
            r13 = 255(0xff, float:3.57E-43)
            r14 = 1132396544(0x437f0000, float:255.0)
            if (r3 == 0) goto L_0x01aa
            oOOO0O0O.o000OOoO.DxDJysLV5r r3 = r0.cWbN6pumKk
            android.graphics.Paint r15 = r6.Wja3o2vx62
            if (r15 != 0) goto L_0x0159
            android.graphics.Paint r15 = new android.graphics.Paint
            r15.<init>(r9)
            r6.Wja3o2vx62 = r15
            android.graphics.Paint$Style r11 = android.graphics.Paint.Style.FILL
            r15.setStyle(r11)
        L_0x0159:
            android.graphics.Paint r11 = r6.Wja3o2vx62
            boolean r15 = r3.DxDJysLV5r()
            if (r15 == 0) goto L_0x0178
            android.graphics.Shader r3 = r3.eyd3OXAZgV()
            android.graphics.Matrix r15 = r6.mFinalPathMatrix
            r3.setLocalMatrix(r15)
            r11.setShader(r3)
            float r3 = r0.OyIbF7L6XB
            float r3 = r3 * r14
            int r3 = java.lang.Math.round(r3)
            r11.setAlpha(r3)
            goto L_0x0194
        L_0x0178:
            r11.setShader(r5)
            r11.setAlpha(r13)
            int r3 = r3.Wja3o2vx62()
            float r15 = r0.OyIbF7L6XB
            android.graphics.PorterDuff$Mode r16 = oOOO0O0O.o00o000.C2657OooO0oo.o0000OOO
            int r13 = android.graphics.Color.alpha(r3)
            r3 = r3 & r4
            float r13 = (float) r13
            float r13 = r13 * r15
            int r13 = (int) r13
            int r13 = r13 << 24
            r3 = r3 | r13
            r11.setColor(r3)
        L_0x0194:
            r11.setColorFilter(r5)
            android.graphics.Path r3 = r6.mRenderPath
            int r13 = r0.eyd3OXAZgV
            if (r13 != 0) goto L_0x01a0
            android.graphics.Path$FillType r13 = android.graphics.Path.FillType.WINDING
            goto L_0x01a2
        L_0x01a0:
            android.graphics.Path$FillType r13 = android.graphics.Path.FillType.EVEN_ODD
        L_0x01a2:
            r3.setFillType(r13)
            android.graphics.Path r3 = r6.mRenderPath
            r8.drawPath(r3, r11)
        L_0x01aa:
            oOOO0O0O.o000OOoO.DxDJysLV5r r3 = r0.BsUTWEAMAI
            boolean r3 = r3.SJowARcXwM()
            if (r3 == 0) goto L_0x0224
            oOOO0O0O.o000OOoO.DxDJysLV5r r3 = r0.BsUTWEAMAI
            android.graphics.Paint r11 = r6.HISPj7KHQ7
            if (r11 != 0) goto L_0x01c4
            android.graphics.Paint r11 = new android.graphics.Paint
            r11.<init>(r9)
            r6.HISPj7KHQ7 = r11
            android.graphics.Paint$Style r13 = android.graphics.Paint.Style.STROKE
            r11.setStyle(r13)
        L_0x01c4:
            android.graphics.Paint r11 = r6.HISPj7KHQ7
            android.graphics.Paint$Join r13 = r0.OooO0o0
            if (r13 == 0) goto L_0x01cd
            r11.setStrokeJoin(r13)
        L_0x01cd:
            android.graphics.Paint$Cap r13 = r0.OooO0Oo
            if (r13 == 0) goto L_0x01d4
            r11.setStrokeCap(r13)
        L_0x01d4:
            float r13 = r0.OooO0o
            r11.setStrokeMiter(r13)
            boolean r13 = r3.DxDJysLV5r()
            if (r13 == 0) goto L_0x01f6
            android.graphics.Shader r3 = r3.eyd3OXAZgV()
            android.graphics.Matrix r4 = r6.mFinalPathMatrix
            r3.setLocalMatrix(r4)
            r11.setShader(r3)
            float r3 = r0.SJowARcXwM
            float r3 = r3 * r14
            int r3 = java.lang.Math.round(r3)
            r11.setAlpha(r3)
            goto L_0x0214
        L_0x01f6:
            r11.setShader(r5)
            r13 = 255(0xff, float:3.57E-43)
            r11.setAlpha(r13)
            int r3 = r3.Wja3o2vx62()
            float r13 = r0.SJowARcXwM
            android.graphics.PorterDuff$Mode r14 = oOOO0O0O.o00o000.C2657OooO0oo.o0000OOO
            int r14 = android.graphics.Color.alpha(r3)
            r3 = r3 & r4
            float r4 = (float) r14
            float r4 = r4 * r13
            int r4 = (int) r4
            int r4 = r4 << 24
            r3 = r3 | r4
            r11.setColor(r3)
        L_0x0214:
            r11.setColorFilter(r5)
            float r5 = r17 * r2
            float r0 = r0.R7N8DF4OVS
            float r0 = r0 * r5
            r11.setStrokeWidth(r0)
            android.graphics.Path r0 = r6.mRenderPath
            r8.drawPath(r0, r11)
        L_0x0224:
            int r12 = r12 + r9
            r11 = 0
            goto L_0x001a
        L_0x0228:
            r21.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o000.C2655OooO0o0.Wja3o2vx62(oOOO0O0O.o00o000.OooO0O0, android.graphics.Matrix, android.graphics.Canvas, int, int):void");
    }

    public float getAlpha() {
        return ((float) getRootAlpha()) / 255.0f;
    }

    public int getRootAlpha() {
        return this.SJowARcXwM;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.SJowARcXwM = i;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public C2655OooO0o0(C2655OooO0o0 oooO0o0) {
        this.mFinalPathMatrix = new Matrix();
        this.DxDJysLV5r = 0.0f;
        this.BsUTWEAMAI = 0.0f;
        this.R7N8DF4OVS = 0.0f;
        this.cWbN6pumKk = 0.0f;
        this.SJowARcXwM = 255;
        this.OyIbF7L6XB = null;
        this.OooO00o = null;
        ? oooOOo = new C0787OooOOo();
        this.OooO0O0 = oooOOo;
        this.eyd3OXAZgV = new C2651OooO0O0(oooO0o0.eyd3OXAZgV, oooOOo);
        this.mPath = new Path(oooO0o0.mPath);
        this.mRenderPath = new Path(oooO0o0.mRenderPath);
        this.DxDJysLV5r = oooO0o0.DxDJysLV5r;
        this.BsUTWEAMAI = oooO0o0.BsUTWEAMAI;
        this.R7N8DF4OVS = oooO0o0.R7N8DF4OVS;
        this.cWbN6pumKk = oooO0o0.cWbN6pumKk;
        this.mChangingConfigurations = oooO0o0.mChangingConfigurations;
        this.SJowARcXwM = oooO0o0.SJowARcXwM;
        this.OyIbF7L6XB = oooO0o0.OyIbF7L6XB;
        String str = oooO0o0.OyIbF7L6XB;
        if (str != null) {
            oooOOo.put(str, this);
        }
        this.OooO00o = oooO0o0.OooO00o;
    }
}
