package oOOO0O0O.o00oo0o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.moloco.sdk.internal.publisher.C6889OooOOOo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0791OooOo00;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3230OooOO0O;
import oOOO0O0O.o00oo0.C3231OooOO0o;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3233OooOOO0;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo00O.BsUTWEAMAI;
import oOOO0O0O.o00oo0O.C3255DxDJysLV5r;
import oOOO0O0O.o00oo0O.C3260Wja3o2vx62;
import oOOO0O0O.o00oo0O.C3262eyd3OXAZgV;
import oOOO0O0O.o00oo0Oo.C3267DxDJysLV5r;
import oOOO0O0O.o00oo0Oo.C3268HISPj7KHQ7;
import oOOO0O0O.o00oo0Oo.C3270OooO0O0;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

/* renamed from: oOOO0O0O.o00oo0o.OooO0o0  reason: case insensitive filesystem */
public final class C3286OooO0o0 extends C3292eyd3OXAZgV {
    private final C0795SJowARcXwM codePointCache;
    private C3217BsUTWEAMAI colorAnimation;
    private C3217BsUTWEAMAI colorCallbackAnimation;
    private final C3203cWbN6pumKk composition;
    private final Map<C3255DxDJysLV5r, List<BsUTWEAMAI>> contentsForCharacter;
    private final Paint fillPaint;
    private final Wja3o2vx62 lottieDrawable;
    private final Matrix matrix = new Matrix();
    private C3217BsUTWEAMAI opacityAnimation;
    private final RectF rectF = new RectF();
    private final StringBuilder stringBuilder = new StringBuilder(2);
    private C3217BsUTWEAMAI strokeColorAnimation;
    private C3217BsUTWEAMAI strokeColorCallbackAnimation;
    private final Paint strokePaint;
    private C3217BsUTWEAMAI strokeWidthAnimation;
    private C3217BsUTWEAMAI strokeWidthCallbackAnimation;
    private final C3231OooOO0o textAnimation;
    private C3217BsUTWEAMAI textRangeEndAnimation;
    private C3217BsUTWEAMAI textRangeOffsetAnimation;
    private C3217BsUTWEAMAI textRangeStartAnimation;
    private TextRangeUnits textRangeUnits;
    private C3217BsUTWEAMAI textSizeCallbackAnimation;
    private final List<C3285OooO0Oo> textSubLines;
    private C3217BsUTWEAMAI trackingAnimation;
    private C3217BsUTWEAMAI trackingCallbackAnimation;
    private C3217BsUTWEAMAI typefaceCallbackAnimation;

    /* JADX WARNING: type inference failed for: r0v9, types: [oOOO0O0O.o00oo0.BsUTWEAMAI, oOOO0O0O.o00oo0.OooOO0o] */
    public C3286OooO0o0(Wja3o2vx62 wja3o2vx62, C3291cWbN6pumKk cwbn6pumkk) {
        super(wja3o2vx62, cwbn6pumkk);
        com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI bsUTWEAMAI;
        com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI bsUTWEAMAI2;
        C3267DxDJysLV5r dxDJysLV5r;
        com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI bsUTWEAMAI3;
        C3267DxDJysLV5r dxDJysLV5r2;
        com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI bsUTWEAMAI4;
        C3267DxDJysLV5r dxDJysLV5r3;
        C6889OooOOOo oooOOOo;
        C3267DxDJysLV5r dxDJysLV5r4;
        C6889OooOOOo oooOOOo2;
        C3276Wja3o2vx62 wja3o2vx622;
        C6889OooOOOo oooOOOo3;
        C3276Wja3o2vx62 wja3o2vx623;
        C6889OooOOOo oooOOOo4;
        C3268HISPj7KHQ7 hISPj7KHQ7;
        C6889OooOOOo oooOOOo5;
        C3268HISPj7KHQ7 hISPj7KHQ72;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        this.strokePaint = paint2;
        this.contentsForCharacter = new HashMap();
        this.codePointCache = new C0795SJowARcXwM();
        this.textSubLines = new ArrayList();
        this.textRangeUnits = TextRangeUnits.INDEX;
        this.lottieDrawable = wja3o2vx62;
        this.composition = cwbn6pumkk.eyd3OXAZgV();
        ? bsUTWEAMAI5 = new C3217BsUTWEAMAI((List) cwbn6pumkk.OooOO0O().o0000OO);
        this.textAnimation = bsUTWEAMAI5;
        bsUTWEAMAI5.HISPj7KHQ7(this);
        SJowARcXwM(bsUTWEAMAI5);
        C3270OooO0O0 OooOO0o = cwbn6pumkk.OooOO0o();
        if (!(OooOO0o == null || (oooOOOo5 = OooOO0o.HISPj7KHQ7) == null || (hISPj7KHQ72 = (C3268HISPj7KHQ7) oooOOOo5.HISPj7KHQ7) == null)) {
            C3217BsUTWEAMAI eyd3OXAZgV = hISPj7KHQ72.eyd3OXAZgV();
            this.colorAnimation = eyd3OXAZgV;
            eyd3OXAZgV.HISPj7KHQ7(this);
            SJowARcXwM(this.colorAnimation);
        }
        if (!(OooOO0o == null || (oooOOOo4 = OooOO0o.HISPj7KHQ7) == null || (hISPj7KHQ7 = (C3268HISPj7KHQ7) oooOOOo4.Wja3o2vx62) == null)) {
            C3217BsUTWEAMAI eyd3OXAZgV2 = hISPj7KHQ7.eyd3OXAZgV();
            this.strokeColorAnimation = eyd3OXAZgV2;
            eyd3OXAZgV2.HISPj7KHQ7(this);
            SJowARcXwM(this.strokeColorAnimation);
        }
        if (!(OooOO0o == null || (oooOOOo3 = OooOO0o.HISPj7KHQ7) == null || (wja3o2vx623 = (C3276Wja3o2vx62) oooOOOo3.eyd3OXAZgV) == null)) {
            C3234OyIbF7L6XB OooOOoo = wja3o2vx623.eyd3OXAZgV();
            this.strokeWidthAnimation = OooOOoo;
            OooOOoo.HISPj7KHQ7(this);
            SJowARcXwM(this.strokeWidthAnimation);
        }
        if (!(OooOO0o == null || (oooOOOo2 = OooOO0o.HISPj7KHQ7) == null || (wja3o2vx622 = (C3276Wja3o2vx62) oooOOOo2.DxDJysLV5r) == null)) {
            C3234OyIbF7L6XB OooOOoo2 = wja3o2vx622.eyd3OXAZgV();
            this.trackingAnimation = OooOOoo2;
            OooOOoo2.HISPj7KHQ7(this);
            SJowARcXwM(this.trackingAnimation);
        }
        if (!(OooOO0o == null || (oooOOOo = OooOO0o.HISPj7KHQ7) == null || (dxDJysLV5r4 = (C3267DxDJysLV5r) oooOOOo.BsUTWEAMAI) == null)) {
            C3217BsUTWEAMAI eyd3OXAZgV3 = dxDJysLV5r4.eyd3OXAZgV();
            this.opacityAnimation = eyd3OXAZgV3;
            eyd3OXAZgV3.HISPj7KHQ7(this);
            SJowARcXwM(this.opacityAnimation);
        }
        if (!(OooOO0o == null || (bsUTWEAMAI4 = OooOO0o.Wja3o2vx62) == null || (dxDJysLV5r3 = (C3267DxDJysLV5r) bsUTWEAMAI4.o0000OO) == null)) {
            C3217BsUTWEAMAI eyd3OXAZgV4 = dxDJysLV5r3.eyd3OXAZgV();
            this.textRangeStartAnimation = eyd3OXAZgV4;
            eyd3OXAZgV4.HISPj7KHQ7(this);
            SJowARcXwM(this.textRangeStartAnimation);
        }
        if (!(OooOO0o == null || (bsUTWEAMAI3 = OooOO0o.Wja3o2vx62) == null || (dxDJysLV5r2 = (C3267DxDJysLV5r) bsUTWEAMAI3.o0000OOO) == null)) {
            C3217BsUTWEAMAI eyd3OXAZgV5 = dxDJysLV5r2.eyd3OXAZgV();
            this.textRangeEndAnimation = eyd3OXAZgV5;
            eyd3OXAZgV5.HISPj7KHQ7(this);
            SJowARcXwM(this.textRangeEndAnimation);
        }
        if (!(OooOO0o == null || (bsUTWEAMAI2 = OooOO0o.Wja3o2vx62) == null || (dxDJysLV5r = (C3267DxDJysLV5r) bsUTWEAMAI2.o0000OOo) == null)) {
            C3217BsUTWEAMAI eyd3OXAZgV6 = dxDJysLV5r.eyd3OXAZgV();
            this.textRangeOffsetAnimation = eyd3OXAZgV6;
            eyd3OXAZgV6.HISPj7KHQ7(this);
            SJowARcXwM(this.textRangeOffsetAnimation);
        }
        if (OooOO0o != null && (bsUTWEAMAI = OooOO0o.Wja3o2vx62) != null) {
            this.textRangeUnits = (TextRangeUnits) bsUTWEAMAI.o0000Oo0;
        }
    }

    public static void OooOO0o(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
            }
        }
    }

    public static void OooOOO0(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Paint.Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    public final void BsUTWEAMAI(RectF rectF2, Matrix matrix2, boolean z) {
        super.BsUTWEAMAI(rectF2, matrix2, z);
        rectF2.set(0.0f, 0.0f, (float) this.composition.Wja3o2vx62().width(), (float) this.composition.Wja3o2vx62().height());
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x028e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0O0(android.graphics.Canvas r25, android.graphics.Matrix r26, int r27, oOOO0O0O.o00ooO00.C3324Wja3o2vx62 r28) {
        /*
            r24 = this;
            r7 = r24
            r8 = r25
            r9 = r27
            oOOO0O0O.o00oo0.OooOO0o r0 = r7.textAnimation
            java.lang.Object r0 = r0.R7N8DF4OVS()
            r10 = r0
            oOOO0O0O.o00oo0O.Wja3o2vx62 r10 = (oOOO0O0O.o00oo0O.C3260Wja3o2vx62) r10
            oOOO0O0O.o00oOoo0.cWbN6pumKk r0 = r7.composition
            java.util.Map r0 = r0.cWbN6pumKk()
            java.lang.String r1 = r10.Wja3o2vx62
            java.lang.Object r0 = r0.get(r1)
            r11 = r0
            oOOO0O0O.o00oo0O.eyd3OXAZgV r11 = (oOOO0O0O.o00oo0O.C3262eyd3OXAZgV) r11
            if (r11 != 0) goto L_0x0021
            return
        L_0x0021:
            r25.save()
            r25.concat(r26)
            r12 = 0
            r7.OooOO0O(r10, r9, r12)
            com.airbnb.lottie.Wja3o2vx62 r0 = r7.lottieDrawable
            boolean r0 = r0.OoooooO()
            java.lang.String r1 = "\n"
            java.lang.String r2 = "\u0003"
            java.lang.String r3 = "\r"
            java.lang.String r4 = "\r\n"
            r5 = -1
            r6 = 1092616192(0x41200000, float:10.0)
            r14 = 1120403456(0x42c80000, float:100.0)
            if (r0 == 0) goto L_0x01ea
            oOOO0O0O.o00oo0.BsUTWEAMAI r0 = r7.textSizeCallbackAnimation
            if (r0 == 0) goto L_0x004f
            java.lang.Object r0 = r0.R7N8DF4OVS()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x0051
        L_0x004f:
            float r0 = r10.eyd3OXAZgV
        L_0x0051:
            float r14 = r0 / r14
            oOOO0O0O.o00ooO00.C3320OooO0OO.DxDJysLV5r(r26)
            java.lang.String r0 = r10.HISPj7KHQ7
            java.lang.String r0 = r0.replaceAll(r4, r3)
            java.lang.String r0 = r0.replaceAll(r2, r3)
            java.lang.String r0 = r0.replaceAll(r1, r3)
            java.lang.String[] r0 = r0.split(r3)
            java.util.List r15 = java.util.Arrays.asList(r0)
            int r4 = r15.size()
            int r0 = r10.BsUTWEAMAI
            float r0 = (float) r0
            float r0 = r0 / r6
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r7.trackingCallbackAnimation
            if (r1 == 0) goto L_0x0086
            java.lang.Object r1 = r1.R7N8DF4OVS()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L_0x0082:
            float r0 = r0 + r1
        L_0x0083:
            r16 = r0
            goto L_0x0095
        L_0x0086:
            oOOO0O0O.o00oo0.BsUTWEAMAI r1 = r7.trackingAnimation
            if (r1 == 0) goto L_0x0083
            java.lang.Object r1 = r1.R7N8DF4OVS()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L_0x0082
        L_0x0095:
            r17 = r5
            r6 = r12
        L_0x0098:
            if (r6 >= r4) goto L_0x03e1
            java.lang.Object r0 = r15.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r10.OooO0Oo
            if (r0 != 0) goto L_0x00a7
            r2 = 0
            goto L_0x00aa
        L_0x00a7:
            float r0 = r0.x
            r2 = r0
        L_0x00aa:
            r18 = 1
            r0 = r24
            r3 = r11
            r19 = r4
            r4 = r14
            r5 = r16
            r20 = r6
            r6 = r18
            java.util.List r0 = r0.OooOOo0(r1, r2, r3, r4, r5, r6)
            r1 = r12
        L_0x00bd:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x01e3
            java.lang.Object r2 = r0.get(r1)
            oOOO0O0O.o00oo0o.OooO0Oo r2 = (oOOO0O0O.o00oo0o.C3285OooO0Oo) r2
            int r3 = r17 + 1
            r25.save()
            float r4 = r2.width
            boolean r4 = r7.OooOOOo(r8, r10, r3, r4)
            if (r4 == 0) goto L_0x01d5
            java.lang.String r2 = r2.text
            r4 = r12
        L_0x00dd:
            int r5 = r2.length()
            if (r4 >= r5) goto L_0x01d5
            char r5 = r2.charAt(r4)
            java.lang.String r6 = r11.HISPj7KHQ7()
            java.lang.String r13 = r11.eyd3OXAZgV()
            int r5 = oOOO0O0O.o00oo0O.C3255DxDJysLV5r.eyd3OXAZgV(r5, r6, r13)
            oOOO0O0O.o00oOoo0.cWbN6pumKk r6 = r7.composition
            oOOO0O0O.OoooOo0.OooOOoo r6 = r6.eyd3OXAZgV()
            r6.getClass()
            java.lang.Object r5 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r6, r5)
            oOOO0O0O.o00oo0O.DxDJysLV5r r5 = (oOOO0O0O.o00oo0O.C3255DxDJysLV5r) r5
            if (r5 != 0) goto L_0x010c
            r26 = r0
            r21 = r2
            r17 = r3
            goto L_0x01ca
        L_0x010c:
            r7.OooOO0O(r10, r9, r4)
            java.util.Map<oOOO0O0O.o00oo0O.DxDJysLV5r, java.util.List<oOOO0O0O.o00oo00O.BsUTWEAMAI>> r6 = r7.contentsForCharacter
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x0126
            java.util.Map<oOOO0O0O.o00oo0O.DxDJysLV5r, java.util.List<oOOO0O0O.o00oo00O.BsUTWEAMAI>> r6 = r7.contentsForCharacter
            java.lang.Object r6 = r6.get(r5)
            java.util.List r6 = (java.util.List) r6
            r26 = r0
            r21 = r2
            r17 = r3
            goto L_0x0169
        L_0x0126:
            java.util.List r6 = r5.HISPj7KHQ7()
            int r13 = r6.size()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r13)
            r26 = r0
            r0 = 0
        L_0x0136:
            if (r0 >= r13) goto L_0x015f
            java.lang.Object r17 = r6.get(r0)
            r21 = r2
            r2 = r17
            oOOO0O0O.o00oo0o0.OooO0o r2 = (oOOO0O0O.o00oo0o0.OooO0o) r2
            r17 = r3
            oOOO0O0O.o00oo00O.BsUTWEAMAI r3 = new oOOO0O0O.o00oo00O.BsUTWEAMAI
            r22 = r6
            com.airbnb.lottie.Wja3o2vx62 r6 = r7.lottieDrawable
            r23 = r13
            oOOO0O0O.o00oOoo0.cWbN6pumKk r13 = r7.composition
            r3.<init>(r6, r7, r2, r13)
            r12.add(r3)
            int r0 = r0 + 1
            r3 = r17
            r2 = r21
            r6 = r22
            r13 = r23
            goto L_0x0136
        L_0x015f:
            r21 = r2
            r17 = r3
            java.util.Map<oOOO0O0O.o00oo0O.DxDJysLV5r, java.util.List<oOOO0O0O.o00oo00O.BsUTWEAMAI>> r0 = r7.contentsForCharacter
            r0.put(r5, r12)
            r6 = r12
        L_0x0169:
            r0 = 0
        L_0x016a:
            int r2 = r6.size()
            if (r0 >= r2) goto L_0x01b9
            java.lang.Object r2 = r6.get(r0)
            oOOO0O0O.o00oo00O.BsUTWEAMAI r2 = (oOOO0O0O.o00oo00O.BsUTWEAMAI) r2
            android.graphics.Path r2 = r2.getPath()
            android.graphics.RectF r3 = r7.rectF
            r12 = 0
            r2.computeBounds(r3, r12)
            android.graphics.Matrix r3 = r7.matrix
            r3.reset()
            android.graphics.Matrix r3 = r7.matrix
            float r12 = r10.cWbN6pumKk
            float r12 = -r12
            float r13 = oOOO0O0O.o00ooO00.C3320OooO0OO.eyd3OXAZgV()
            float r13 = r13 * r12
            r12 = 0
            r3.preTranslate(r12, r13)
            android.graphics.Matrix r3 = r7.matrix
            r3.preScale(r14, r14)
            android.graphics.Matrix r3 = r7.matrix
            r2.transform(r3)
            boolean r3 = r10.OooO0O0
            if (r3 == 0) goto L_0x01ac
            android.graphics.Paint r3 = r7.fillPaint
            OooOOO0(r2, r3, r8)
            android.graphics.Paint r3 = r7.strokePaint
            OooOOO0(r2, r3, r8)
            goto L_0x01b6
        L_0x01ac:
            android.graphics.Paint r3 = r7.strokePaint
            OooOOO0(r2, r3, r8)
            android.graphics.Paint r3 = r7.fillPaint
            OooOOO0(r2, r3, r8)
        L_0x01b6:
            int r0 = r0 + 1
            goto L_0x016a
        L_0x01b9:
            double r2 = r5.Wja3o2vx62()
            float r0 = (float) r2
            float r0 = r0 * r14
            float r2 = oOOO0O0O.o00ooO00.C3320OooO0OO.eyd3OXAZgV()
            float r2 = r2 * r0
            float r2 = r2 + r16
            r0 = 0
            r8.translate(r2, r0)
        L_0x01ca:
            int r4 = r4 + 1
            r0 = r26
            r3 = r17
            r2 = r21
            r12 = 0
            goto L_0x00dd
        L_0x01d5:
            r26 = r0
            r17 = r3
            r25.restore()
            int r1 = r1 + 1
            r0 = r26
            r12 = 0
            goto L_0x00bd
        L_0x01e3:
            int r6 = r20 + 1
            r4 = r19
            r12 = 0
            goto L_0x0098
        L_0x01ea:
            oOOO0O0O.o00oo0.BsUTWEAMAI r0 = r7.typefaceCallbackAnimation
            if (r0 == 0) goto L_0x01f7
            java.lang.Object r0 = r0.R7N8DF4OVS()
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L_0x01f7
            goto L_0x0204
        L_0x01f7:
            com.airbnb.lottie.Wja3o2vx62 r0 = r7.lottieDrawable
            android.graphics.Typeface r0 = r0.OooOo0o(r11)
            if (r0 == 0) goto L_0x0200
            goto L_0x0204
        L_0x0200:
            android.graphics.Typeface r0 = r11.DxDJysLV5r()
        L_0x0204:
            if (r0 != 0) goto L_0x0208
            goto L_0x03e1
        L_0x0208:
            java.lang.String r12 = r10.HISPj7KHQ7
            com.airbnb.lottie.Wja3o2vx62 r13 = r7.lottieDrawable
            r13.getClass()
            android.graphics.Paint r13 = r7.fillPaint
            r13.setTypeface(r0)
            oOOO0O0O.o00oo0.BsUTWEAMAI r0 = r7.textSizeCallbackAnimation
            if (r0 == 0) goto L_0x0223
            java.lang.Object r0 = r0.R7N8DF4OVS()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L_0x0225
        L_0x0223:
            float r0 = r10.eyd3OXAZgV
        L_0x0225:
            android.graphics.Paint r13 = r7.fillPaint
            float r15 = oOOO0O0O.o00ooO00.C3320OooO0OO.eyd3OXAZgV()
            float r15 = r15 * r0
            r13.setTextSize(r15)
            android.graphics.Paint r13 = r7.strokePaint
            android.graphics.Paint r15 = r7.fillPaint
            android.graphics.Typeface r15 = r15.getTypeface()
            r13.setTypeface(r15)
            android.graphics.Paint r13 = r7.strokePaint
            android.graphics.Paint r15 = r7.fillPaint
            float r15 = r15.getTextSize()
            r13.setTextSize(r15)
            int r13 = r10.BsUTWEAMAI
            float r13 = (float) r13
            float r13 = r13 / r6
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = r7.trackingCallbackAnimation
            if (r6 == 0) goto L_0x0259
            java.lang.Object r6 = r6.R7N8DF4OVS()
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
        L_0x0257:
            float r13 = r13 + r6
            goto L_0x0268
        L_0x0259:
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = r7.trackingAnimation
            if (r6 == 0) goto L_0x0268
            java.lang.Object r6 = r6.R7N8DF4OVS()
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            goto L_0x0257
        L_0x0268:
            float r6 = oOOO0O0O.o00ooO00.C3320OooO0OO.eyd3OXAZgV()
            float r6 = r6 * r13
            float r6 = r6 * r0
            float r13 = r6 / r14
            java.lang.String r0 = r12.replaceAll(r4, r3)
            java.lang.String r0 = r0.replaceAll(r2, r3)
            java.lang.String r0 = r0.replaceAll(r1, r3)
            java.lang.String[] r0 = r0.split(r3)
            java.util.List r12 = java.util.Arrays.asList(r0)
            int r14 = r12.size()
            r15 = r5
            r6 = 0
            r16 = 0
        L_0x028c:
            if (r6 >= r14) goto L_0x03e1
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r10.OooO0Oo
            if (r0 != 0) goto L_0x029b
            r2 = 0
            goto L_0x029e
        L_0x029b:
            float r0 = r0.x
            r2 = r0
        L_0x029e:
            r4 = 0
            r17 = 0
            r0 = r24
            r3 = r11
            r5 = r13
            r19 = r6
            r6 = r17
            java.util.List r0 = r0.OooOOo0(r1, r2, r3, r4, r5, r6)
            r1 = 0
        L_0x02ae:
            int r2 = r0.size()
            if (r1 >= r2) goto L_0x03d8
            java.lang.Object r2 = r0.get(r1)
            oOOO0O0O.o00oo0o.OooO0Oo r2 = (oOOO0O0O.o00oo0o.C3285OooO0Oo) r2
            int r15 = r15 + 1
            r25.save()
            oOOO0O0O.o00oo0.OooOO0o r3 = r7.textAnimation
            if (r3 != 0) goto L_0x02d0
            oOOO0O0O.o00oo0.BsUTWEAMAI r3 = r7.textSizeCallbackAnimation
            if (r3 != 0) goto L_0x02d0
            oOOO0O0O.o00oo0.BsUTWEAMAI r3 = r7.trackingCallbackAnimation
            if (r3 != 0) goto L_0x02d0
            float r3 = r2.width
            goto L_0x02da
        L_0x02d0:
            android.graphics.Paint r3 = r7.fillPaint
            java.lang.String r4 = r2.text
            float r3 = r3.measureText(r4)
        L_0x02da:
            boolean r3 = r7.OooOOOo(r8, r10, r15, r3)
            if (r3 == 0) goto L_0x03ba
            java.lang.String r3 = r2.text
            r4 = 0
        L_0x02e5:
            int r5 = r3.length()
            if (r4 >= r5) goto L_0x03ba
            int r5 = r3.codePointAt(r4)
            int r6 = java.lang.Character.charCount(r5)
            int r6 = r6 + r4
            r26 = r0
        L_0x02f6:
            int r0 = r3.length()
            if (r6 >= r0) goto L_0x0340
            int r0 = r3.codePointAt(r6)
            r17 = r11
            int r11 = java.lang.Character.getType(r0)
            r20 = r12
            r12 = 16
            if (r11 == r12) goto L_0x0333
            int r11 = java.lang.Character.getType(r0)
            r12 = 27
            if (r11 == r12) goto L_0x0333
            int r11 = java.lang.Character.getType(r0)
            r12 = 6
            if (r11 == r12) goto L_0x0333
            int r11 = java.lang.Character.getType(r0)
            r12 = 28
            if (r11 == r12) goto L_0x0333
            int r11 = java.lang.Character.getType(r0)
            r12 = 8
            if (r11 == r12) goto L_0x0333
            int r11 = java.lang.Character.getType(r0)
            r12 = 19
            if (r11 != r12) goto L_0x0344
        L_0x0333:
            int r11 = java.lang.Character.charCount(r0)
            int r6 = r6 + r11
            int r5 = r5 * 31
            int r5 = r5 + r0
            r11 = r17
            r12 = r20
            goto L_0x02f6
        L_0x0340:
            r17 = r11
            r20 = r12
        L_0x0344:
            oOOO0O0O.OoooOo0.SJowARcXwM r0 = r7.codePointCache
            long r11 = (long) r5
            int r0 = r0.BsUTWEAMAI(r11)
            if (r0 < 0) goto L_0x0358
            oOOO0O0O.OoooOo0.SJowARcXwM r0 = r7.codePointCache
            java.lang.Object r0 = r0.DxDJysLV5r(r11)
            java.lang.String r0 = (java.lang.String) r0
            r21 = r3
            goto L_0x0382
        L_0x0358:
            java.lang.StringBuilder r0 = r7.stringBuilder
            r5 = 0
            r0.setLength(r5)
            r0 = r4
        L_0x035f:
            if (r0 >= r6) goto L_0x0375
            int r5 = r3.codePointAt(r0)
            r21 = r3
            java.lang.StringBuilder r3 = r7.stringBuilder
            r3.appendCodePoint(r5)
            int r3 = java.lang.Character.charCount(r5)
            int r0 = r0 + r3
            r3 = r21
            r5 = 0
            goto L_0x035f
        L_0x0375:
            r21 = r3
            java.lang.StringBuilder r0 = r7.stringBuilder
            java.lang.String r0 = r0.toString()
            oOOO0O0O.OoooOo0.SJowARcXwM r3 = r7.codePointCache
            r3.cWbN6pumKk(r11, r0)
        L_0x0382:
            int r3 = r16 + r4
            r7.OooOO0O(r10, r9, r3)
            boolean r3 = r10.OooO0O0
            if (r3 == 0) goto L_0x0396
            android.graphics.Paint r3 = r7.fillPaint
            OooOO0o(r0, r3, r8)
            android.graphics.Paint r3 = r7.strokePaint
            OooOO0o(r0, r3, r8)
            goto L_0x03a0
        L_0x0396:
            android.graphics.Paint r3 = r7.strokePaint
            OooOO0o(r0, r3, r8)
            android.graphics.Paint r3 = r7.fillPaint
            OooOO0o(r0, r3, r8)
        L_0x03a0:
            android.graphics.Paint r3 = r7.fillPaint
            float r3 = r3.measureText(r0)
            float r3 = r3 + r13
            r5 = 0
            r8.translate(r3, r5)
            int r0 = r0.length()
            int r4 = r4 + r0
            r0 = r26
            r11 = r17
            r12 = r20
            r3 = r21
            goto L_0x02e5
        L_0x03ba:
            r26 = r0
            r17 = r11
            r20 = r12
            r5 = 0
            java.lang.String r0 = r2.text
            int r0 = r0.length()
            int r16 = r0 + r16
            r25.restore()
            int r1 = r1 + 1
            r0 = r26
            r11 = r17
            r12 = r20
            goto L_0x02ae
        L_0x03d8:
            r17 = r11
            r20 = r12
            r5 = 0
            int r6 = r19 + 1
            goto L_0x028c
        L_0x03e1:
            r25.restore()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo0o.C3286OooO0o0.OooO0O0(android.graphics.Canvas, android.graphics.Matrix, int, oOOO0O0O.o00ooO00.Wja3o2vx62):void");
    }

    public final void OooOO0O(C3260Wja3o2vx62 wja3o2vx62, int i, int i2) {
        C3217BsUTWEAMAI bsUTWEAMAI = this.colorCallbackAnimation;
        if (bsUTWEAMAI != null) {
            this.fillPaint.setColor(((Integer) bsUTWEAMAI.R7N8DF4OVS()).intValue());
        } else if (this.colorAnimation == null || !OooOOOO(i2)) {
            this.fillPaint.setColor(wja3o2vx62.SJowARcXwM);
        } else {
            this.fillPaint.setColor(((Integer) this.colorAnimation.R7N8DF4OVS()).intValue());
        }
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.strokeColorCallbackAnimation;
        if (bsUTWEAMAI2 != null) {
            this.strokePaint.setColor(((Integer) bsUTWEAMAI2.R7N8DF4OVS()).intValue());
        } else if (this.strokeColorAnimation == null || !OooOOOO(i2)) {
            this.strokePaint.setColor(wja3o2vx62.OyIbF7L6XB);
        } else {
            this.strokePaint.setColor(((Integer) this.strokeColorAnimation.R7N8DF4OVS()).intValue());
        }
        C3233OooOOO0 oooOOO0 = this.DxDJysLV5r;
        int i3 = 100;
        int intValue = oooOOO0.SJowARcXwM() == null ? 100 : ((Integer) oooOOO0.SJowARcXwM().R7N8DF4OVS()).intValue();
        if (this.opacityAnimation != null && OooOOOO(i2)) {
            i3 = ((Integer) this.opacityAnimation.R7N8DF4OVS()).intValue();
        }
        int round = Math.round((((((float) i3) / 100.0f) * ((((float) intValue) * 255.0f) / 100.0f)) * ((float) i)) / 255.0f);
        this.fillPaint.setAlpha(round);
        this.strokePaint.setAlpha(round);
        C3217BsUTWEAMAI bsUTWEAMAI3 = this.strokeWidthCallbackAnimation;
        if (bsUTWEAMAI3 != null) {
            this.strokePaint.setStrokeWidth(((Float) bsUTWEAMAI3.R7N8DF4OVS()).floatValue());
        } else if (this.strokeWidthAnimation == null || !OooOOOO(i2)) {
            this.strokePaint.setStrokeWidth(C3320OooO0OO.eyd3OXAZgV() * wja3o2vx62.OooO00o);
        } else {
            this.strokePaint.setStrokeWidth(((Float) this.strokeWidthAnimation.R7N8DF4OVS()).floatValue());
        }
    }

    public final C3285OooO0Oo OooOOO(int i) {
        for (int size = this.textSubLines.size(); size < i; size++) {
            this.textSubLines.add(new C3285OooO0Oo());
        }
        return this.textSubLines.get(i - 1);
    }

    public final boolean OooOOOO(int i) {
        int length = ((C3260Wja3o2vx62) this.textAnimation.R7N8DF4OVS()).HISPj7KHQ7.length();
        C3217BsUTWEAMAI bsUTWEAMAI = this.textRangeStartAnimation;
        if (bsUTWEAMAI == null || this.textRangeEndAnimation == null) {
            return true;
        }
        int min = Math.min(((Integer) bsUTWEAMAI.R7N8DF4OVS()).intValue(), ((Integer) this.textRangeEndAnimation.R7N8DF4OVS()).intValue());
        int max = Math.max(((Integer) this.textRangeStartAnimation.R7N8DF4OVS()).intValue(), ((Integer) this.textRangeEndAnimation.R7N8DF4OVS()).intValue());
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.textRangeOffsetAnimation;
        if (bsUTWEAMAI2 != null) {
            int intValue = ((Integer) bsUTWEAMAI2.R7N8DF4OVS()).intValue();
            min += intValue;
            max += intValue;
        }
        if (this.textRangeUnits == TextRangeUnits.INDEX) {
            return i >= min && i < max;
        }
        float f = (((float) i) / ((float) length)) * 100.0f;
        return f >= ((float) min) && f < ((float) max);
    }

    public final boolean OooOOOo(Canvas canvas, C3260Wja3o2vx62 wja3o2vx62, int i, float f) {
        PointF pointF = wja3o2vx62.OooO0OO;
        PointF pointF2 = wja3o2vx62.OooO0Oo;
        float eyd3OXAZgV = C3320OooO0OO.eyd3OXAZgV();
        float f2 = 0.0f;
        float f3 = (((float) i) * wja3o2vx62.R7N8DF4OVS * eyd3OXAZgV) + (pointF == null ? 0.0f : (wja3o2vx62.R7N8DF4OVS * eyd3OXAZgV) + pointF.y);
        if (this.lottieDrawable.OooO0o() && pointF2 != null && pointF != null && f3 >= pointF.y + pointF2.y + wja3o2vx62.eyd3OXAZgV) {
            return false;
        }
        float f4 = pointF == null ? 0.0f : pointF.x;
        if (pointF2 != null) {
            f2 = pointF2.x;
        }
        int i2 = C3284OooO0OO.HISPj7KHQ7[wja3o2vx62.DxDJysLV5r.ordinal()];
        if (i2 == 1) {
            canvas.translate(f4, f3);
        } else if (i2 == 2) {
            canvas.translate((f4 + f2) - f, f3);
        } else if (i2 == 3) {
            canvas.translate(((f2 / 2.0f) + f4) - (f / 2.0f), f3);
        }
        return true;
    }

    public final List OooOOo0(String str, float f, C3262eyd3OXAZgV eyd3oxazgv, float f2, float f3, boolean z) {
        float f4;
        String str2 = str;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str2.charAt(i4);
            if (z) {
                int eyd3OXAZgV = C3255DxDJysLV5r.eyd3OXAZgV(charAt, eyd3oxazgv.HISPj7KHQ7(), eyd3oxazgv.eyd3OXAZgV());
                C0789OooOOoo eyd3OXAZgV2 = this.composition.eyd3OXAZgV();
                eyd3OXAZgV2.getClass();
                C3255DxDJysLV5r dxDJysLV5r = (C3255DxDJysLV5r) C0791OooOo00.eyd3OXAZgV(eyd3OXAZgV2, eyd3OXAZgV);
                if (dxDJysLV5r == null) {
                } else {
                    f4 = (C3320OooO0OO.eyd3OXAZgV() * ((float) dxDJysLV5r.Wja3o2vx62()) * f2) + f3;
                }
            } else {
                f4 = this.fillPaint.measureText(str2.substring(i4, i4 + 1)) + f3;
            }
            if (charAt == ' ') {
                z2 = true;
                f7 = f4;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f6 = f4;
            } else {
                f6 += f4;
            }
            f5 += f4;
            if (f > 0.0f && f5 >= f && charAt != ' ') {
                i++;
                C3285OooO0Oo OooOOO = OooOOO(i);
                if (i3 == i2) {
                    String substring = str2.substring(i2, i4);
                    String trim = substring.trim();
                    OooOOO.eyd3OXAZgV(trim, (f5 - f4) - (((float) (trim.length() - substring.length())) * f7));
                    i2 = i4;
                    i3 = i2;
                    f5 = f4;
                    f6 = f5;
                } else {
                    String substring2 = str2.substring(i2, i3 - 1);
                    String trim2 = substring2.trim();
                    OooOOO.eyd3OXAZgV(trim2, ((f5 - f6) - (((float) (substring2.length() - trim2.length())) * f7)) - f7);
                    f5 = f6;
                    i2 = i3;
                }
            }
        }
        if (f5 > 0.0f) {
            i++;
            OooOOO(i).eyd3OXAZgV(str2.substring(i2), f5);
        }
        return this.textSubLines.subList(0, i);
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [oOOO0O0O.o00ooO0.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00oo0O.Wja3o2vx62, java.lang.Object] */
    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        PointF pointF = C3191OooOOOo.HISPj7KHQ7;
        if (obj == 1) {
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorCallbackAnimation;
            if (bsUTWEAMAI != null) {
                OooO0o0(bsUTWEAMAI);
            }
            if (eyd3oxazgv == null) {
                this.colorCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.colorCallbackAnimation = oooOOO;
            oooOOO.HISPj7KHQ7(this);
            SJowARcXwM(this.colorCallbackAnimation);
        } else if (obj == 2) {
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.strokeColorCallbackAnimation;
            if (bsUTWEAMAI2 != null) {
                OooO0o0(bsUTWEAMAI2);
            }
            if (eyd3oxazgv == null) {
                this.strokeColorCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO2 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.strokeColorCallbackAnimation = oooOOO2;
            oooOOO2.HISPj7KHQ7(this);
            SJowARcXwM(this.strokeColorCallbackAnimation);
        } else if (obj == C3191OooOOOo.OooO0o0) {
            C3217BsUTWEAMAI bsUTWEAMAI3 = this.strokeWidthCallbackAnimation;
            if (bsUTWEAMAI3 != null) {
                OooO0o0(bsUTWEAMAI3);
            }
            if (eyd3oxazgv == null) {
                this.strokeWidthCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO3 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.strokeWidthCallbackAnimation = oooOOO3;
            oooOOO3.HISPj7KHQ7(this);
            SJowARcXwM(this.strokeWidthCallbackAnimation);
        } else if (obj == C3191OooOOOo.OooO0o) {
            C3217BsUTWEAMAI bsUTWEAMAI4 = this.trackingCallbackAnimation;
            if (bsUTWEAMAI4 != null) {
                OooO0o0(bsUTWEAMAI4);
            }
            if (eyd3oxazgv == null) {
                this.trackingCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO4 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.trackingCallbackAnimation = oooOOO4;
            oooOOO4.HISPj7KHQ7(this);
            SJowARcXwM(this.trackingCallbackAnimation);
        } else if (obj == C3191OooOOOo.OooOOo) {
            C3217BsUTWEAMAI bsUTWEAMAI5 = this.textSizeCallbackAnimation;
            if (bsUTWEAMAI5 != null) {
                OooO0o0(bsUTWEAMAI5);
            }
            if (eyd3oxazgv == null) {
                this.textSizeCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO5 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.textSizeCallbackAnimation = oooOOO5;
            oooOOO5.HISPj7KHQ7(this);
            SJowARcXwM(this.textSizeCallbackAnimation);
        } else if (obj == C3191OooOOOo.OooOoO0) {
            C3217BsUTWEAMAI bsUTWEAMAI6 = this.typefaceCallbackAnimation;
            if (bsUTWEAMAI6 != null) {
                OooO0o0(bsUTWEAMAI6);
            }
            if (eyd3oxazgv == null) {
                this.typefaceCallbackAnimation = null;
                return;
            }
            C3232OooOOO oooOOO6 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.typefaceCallbackAnimation = oooOOO6;
            oooOOO6.HISPj7KHQ7(this);
            SJowARcXwM(this.typefaceCallbackAnimation);
        } else if (obj == C3191OooOOOo.OooOoOO) {
            C3231OooOO0o oooOO0o = this.textAnimation;
            oooOO0o.getClass();
            oooOO0o.OooO0OO(new C3230OooOO0O(new Object(), eyd3oxazgv, new Object()));
        }
    }
}
