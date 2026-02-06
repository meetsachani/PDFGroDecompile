package oOOO0O0O.o00oo0o;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00oOooo.C3211HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3224OooO0Oo;
import oOOO0O0O.o00oo0.C3233OooOOO0;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo00O.R7N8DF4OVS;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0O.C3258R7N8DF4OVS;
import oOOO0O0O.o00oo0Oo.C3271OooO0OO;
import oOOO0O0O.o00oo0o0.C3295HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C3292eyd3OXAZgV implements R7N8DF4OVS, C3219HISPj7KHQ7, C3258R7N8DF4OVS {
    private static final int CLIP_SAVE_FLAG = 2;
    private static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
    private static final int MATRIX_SAVE_FLAG = 1;
    private static final int SAVE_FLAGS = 19;
    public float BsUTWEAMAI;
    public final C3233OooOOO0 DxDJysLV5r;
    public final Matrix HISPj7KHQ7;
    public BlurMaskFilter R7N8DF4OVS;
    public final Wja3o2vx62 Wja3o2vx62;
    private final List<C3217BsUTWEAMAI> animations;
    public C3211HISPj7KHQ7 cWbN6pumKk;
    private final RectF canvasBounds;
    private final Matrix canvasMatrix = new Matrix();
    private final Paint clearPaint;
    private final Paint contentPaint;
    private final String drawTraceName;
    private final Paint dstInPaint;
    private final Paint dstOutPaint;
    public final C3291cWbN6pumKk eyd3OXAZgV;
    private C3234OyIbF7L6XB inOutAnimation;
    private C3224OooO0Oo mask;
    private final RectF maskBoundsRect;
    private final Matrix matrix = new Matrix();
    private final RectF matteBoundsRect;
    private C3292eyd3OXAZgV matteLayer;
    private final Paint mattePaint;
    private boolean outlineMasksAndMattes;
    private Paint outlineMasksAndMattesPaint;
    private C3292eyd3OXAZgV parentLayer;
    private List<C3292eyd3OXAZgV> parentLayers;
    private final Path path = new Path();
    private final RectF rect;
    private final RectF tempMaskBoundsRect;
    private boolean visible;

    /* JADX WARNING: type inference failed for: r9v3, types: [oOOO0O0O.o00oo0.OyIbF7L6XB, oOOO0O0O.o00oo0.BsUTWEAMAI] */
    public C3292eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, C3291cWbN6pumKk cwbn6pumkk) {
        boolean z = true;
        this.contentPaint = new Paint(1);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.dstInPaint = new C3211HISPj7KHQ7(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.dstOutPaint = new C3211HISPj7KHQ7(mode2);
        Paint paint = new Paint(1);
        this.mattePaint = paint;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        Paint paint2 = new Paint();
        paint2.setXfermode(new PorterDuffXfermode(mode3));
        this.clearPaint = paint2;
        this.rect = new RectF();
        this.canvasBounds = new RectF();
        this.maskBoundsRect = new RectF();
        this.matteBoundsRect = new RectF();
        this.tempMaskBoundsRect = new RectF();
        this.HISPj7KHQ7 = new Matrix();
        this.animations = new ArrayList();
        this.visible = true;
        this.BsUTWEAMAI = 0.0f;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = cwbn6pumkk;
        this.drawTraceName = cwbn6pumkk.OooO00o() + "#draw";
        if (cwbn6pumkk.OyIbF7L6XB() == Layer$MatteType.INVERT) {
            paint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            paint.setXfermode(new PorterDuffXfermode(mode));
        }
        C3271OooO0OO OooOOOO = cwbn6pumkk.OooOOOO();
        OooOOOO.getClass();
        C3233OooOOO0 oooOOO0 = new C3233OooOOO0(OooOOOO);
        this.DxDJysLV5r = oooOOO0;
        oooOOO0.Wja3o2vx62(this);
        if (cwbn6pumkk.SJowARcXwM() != null && !cwbn6pumkk.SJowARcXwM().isEmpty()) {
            C3224OooO0Oo oooO0Oo = new C3224OooO0Oo(cwbn6pumkk.SJowARcXwM());
            this.mask = oooO0Oo;
            for (C3217BsUTWEAMAI HISPj7KHQ72 : oooO0Oo.HISPj7KHQ7()) {
                HISPj7KHQ72.HISPj7KHQ7(this);
            }
            for (C3217BsUTWEAMAI bsUTWEAMAI : this.mask.eyd3OXAZgV()) {
                SJowARcXwM(bsUTWEAMAI);
                bsUTWEAMAI.HISPj7KHQ7(this);
            }
        }
        C3291cWbN6pumKk cwbn6pumkk2 = this.eyd3OXAZgV;
        if (!cwbn6pumkk2.R7N8DF4OVS().isEmpty()) {
            ? bsUTWEAMAI2 = new C3217BsUTWEAMAI(cwbn6pumkk2.R7N8DF4OVS());
            this.inOutAnimation = bsUTWEAMAI2;
            bsUTWEAMAI2.OooO00o();
            this.inOutAnimation.HISPj7KHQ7(new C3281HISPj7KHQ7(this));
            z = ((Float) this.inOutAnimation.R7N8DF4OVS()).floatValue() != 1.0f ? false : z;
            if (z != this.visible) {
                this.visible = z;
                this.Wja3o2vx62.invalidateSelf();
            }
            SJowARcXwM(this.inOutAnimation);
        } else if (true != this.visible) {
            this.visible = true;
            this.Wja3o2vx62.invalidateSelf();
        }
    }

    public static void R7N8DF4OVS(C3292eyd3OXAZgV eyd3oxazgv) {
        boolean z = eyd3oxazgv.inOutAnimation.OooO0o0() == 1.0f;
        if (z != eyd3oxazgv.visible) {
            eyd3oxazgv.visible = z;
            eyd3oxazgv.Wja3o2vx62.invalidateSelf();
        }
    }

    public void BsUTWEAMAI(RectF rectF, Matrix matrix2, boolean z) {
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        OyIbF7L6XB();
        Matrix matrix3 = this.HISPj7KHQ7;
        matrix3.set(matrix2);
        if (z) {
            List<C3292eyd3OXAZgV> list = this.parentLayers;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix3.preConcat(this.parentLayers.get(size).DxDJysLV5r.R7N8DF4OVS());
                }
            } else {
                C3292eyd3OXAZgV eyd3oxazgv = this.parentLayer;
                if (eyd3oxazgv != null) {
                    matrix3.preConcat(eyd3oxazgv.DxDJysLV5r.R7N8DF4OVS());
                }
            }
        }
        matrix3.preConcat(this.DxDJysLV5r.R7N8DF4OVS());
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        C3292eyd3OXAZgV eyd3oxazgv = this.matteLayer;
        C3291cWbN6pumKk cwbn6pumkk = this.eyd3OXAZgV;
        if (eyd3oxazgv != null) {
            C3254BsUTWEAMAI HISPj7KHQ72 = bsUTWEAMAI2.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV.OooO00o());
            if (bsUTWEAMAI.Wja3o2vx62(i, this.matteLayer.eyd3OXAZgV.OooO00o())) {
                arrayList.add(HISPj7KHQ72.cWbN6pumKk(this.matteLayer));
            }
            if (bsUTWEAMAI.BsUTWEAMAI(i, this.matteLayer.eyd3OXAZgV.OooO00o()) && bsUTWEAMAI.R7N8DF4OVS(i, cwbn6pumkk.OooO00o())) {
                this.matteLayer.OooO0o(bsUTWEAMAI, bsUTWEAMAI.DxDJysLV5r(i, this.matteLayer.eyd3OXAZgV.OooO00o()) + i, arrayList, HISPj7KHQ72);
            }
        }
        if (bsUTWEAMAI.BsUTWEAMAI(i, cwbn6pumkk.OooO00o())) {
            if (!"__container".equals(cwbn6pumkk.OooO00o())) {
                bsUTWEAMAI2 = bsUTWEAMAI2.HISPj7KHQ7(cwbn6pumkk.OooO00o());
                if (bsUTWEAMAI.Wja3o2vx62(i, cwbn6pumkk.OooO00o())) {
                    arrayList.add(bsUTWEAMAI2.cWbN6pumKk(this));
                }
            }
            if (bsUTWEAMAI.R7N8DF4OVS(i, cwbn6pumkk.OooO00o())) {
                OooO0o(bsUTWEAMAI, bsUTWEAMAI.DxDJysLV5r(i, cwbn6pumkk.OooO00o()) + i, arrayList, bsUTWEAMAI2);
            }
        }
    }

    public final void HISPj7KHQ7() {
        this.Wja3o2vx62.invalidateSelf();
    }

    public final void OooO(C3292eyd3OXAZgV eyd3oxazgv) {
        this.parentLayer = eyd3oxazgv;
    }

    public final void OooO00o(Canvas canvas) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("Layer#clearLayer");
        }
        RectF rectF = this.rect;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.clearPaint);
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("Layer#clearLayer");
        }
    }

    public abstract void OooO0O0(Canvas canvas, Matrix matrix2, int i, C3324Wja3o2vx62 wja3o2vx62);

    public C3295HISPj7KHQ7 OooO0OO() {
        return this.eyd3OXAZgV.Wja3o2vx62();
    }

    public final boolean OooO0Oo() {
        C3224OooO0Oo oooO0Oo = this.mask;
        return oooO0Oo != null && !oooO0Oo.HISPj7KHQ7().isEmpty();
    }

    public void OooO0o(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
    }

    public final void OooO0o0(C3217BsUTWEAMAI bsUTWEAMAI) {
        this.animations.remove(bsUTWEAMAI);
    }

    public final void OooO0oO(C3292eyd3OXAZgV eyd3oxazgv) {
        this.matteLayer = eyd3oxazgv;
    }

    public void OooO0oo(boolean z) {
        if (z && this.outlineMasksAndMattesPaint == null) {
            this.outlineMasksAndMattesPaint = new Paint();
        }
        this.outlineMasksAndMattes = z;
    }

    public void OooOO0(float f) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("BaseLayer#setProgress");
            C3204eyd3OXAZgV.HISPj7KHQ7("BaseLayer#setProgress.transform");
        }
        this.DxDJysLV5r.OooO00o(f);
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("BaseLayer#setProgress.transform");
        }
        if (this.mask != null) {
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.HISPj7KHQ7("BaseLayer#setProgress.mask");
            }
            for (int i = 0; i < this.mask.HISPj7KHQ7().size(); i++) {
                ((C3217BsUTWEAMAI) this.mask.HISPj7KHQ7().get(i)).OooO0O0(f);
            }
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("BaseLayer#setProgress.mask");
            }
        }
        if (this.inOutAnimation != null) {
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.HISPj7KHQ7("BaseLayer#setProgress.inout");
            }
            this.inOutAnimation.OooO0O0(f);
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("BaseLayer#setProgress.inout");
            }
        }
        if (this.matteLayer != null) {
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.HISPj7KHQ7("BaseLayer#setProgress.matte");
            }
            this.matteLayer.OooOO0(f);
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("BaseLayer#setProgress.matte");
            }
        }
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("BaseLayer#setProgress.animations." + this.animations.size());
        }
        for (int i2 = 0; i2 < this.animations.size(); i2++) {
            this.animations.get(i2).OooO0O0(f);
        }
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("BaseLayer#setProgress.animations." + this.animations.size());
            C3204eyd3OXAZgV.Wja3o2vx62("BaseLayer#setProgress");
        }
    }

    public final void OyIbF7L6XB() {
        if (this.parentLayers == null) {
            if (this.parentLayer == null) {
                this.parentLayers = Collections.emptyList();
                return;
            }
            this.parentLayers = new ArrayList();
            for (C3292eyd3OXAZgV eyd3oxazgv = this.parentLayer; eyd3oxazgv != null; eyd3oxazgv = eyd3oxazgv.parentLayer) {
                this.parentLayers.add(eyd3oxazgv);
            }
        }
    }

    public final void SJowARcXwM(C3217BsUTWEAMAI bsUTWEAMAI) {
        if (bsUTWEAMAI != null) {
            this.animations.add(bsUTWEAMAI);
        }
    }

    public final void Wja3o2vx62(List list, List list2) {
    }

    /* JADX WARNING: type inference failed for: r1v64, types: [android.graphics.Paint, oOOO0O0O.o00oOooo.HISPj7KHQ7] */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0066, code lost:
        r2 = (java.lang.Integer) r2.R7N8DF4OVS();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0183, code lost:
        if (r12 != 4) goto L_0x018e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(android.graphics.Canvas r21, android.graphics.Matrix r22, int r23, oOOO0O0O.o00ooO00.C3324Wja3o2vx62 r24) {
        /*
            r20 = this;
            r0 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            java.lang.String r1 = r0.drawTraceName
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r1)
            boolean r1 = r0.visible
            if (r1 == 0) goto L_0x0590
            oOOO0O0O.o00oo0o.cWbN6pumKk r11 = r0.eyd3OXAZgV
            boolean r1 = r11.OooOOOo()
            if (r1 == 0) goto L_0x001d
            goto L_0x0590
        L_0x001d:
            r20.OyIbF7L6XB()
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            java.lang.String r2 = "Layer#parentMatrix"
            if (r1 == 0) goto L_0x002b
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r2)
        L_0x002b:
            android.graphics.Matrix r1 = r0.matrix
            r1.reset()
            android.graphics.Matrix r1 = r0.matrix
            r1.set(r8)
            java.util.List<oOOO0O0O.o00oo0o.eyd3OXAZgV> r1 = r0.parentLayers
            int r1 = r1.size()
            r12 = 1
            int r1 = r1 - r12
        L_0x003d:
            if (r1 < 0) goto L_0x0055
            android.graphics.Matrix r3 = r0.matrix
            java.util.List<oOOO0O0O.o00oo0o.eyd3OXAZgV> r4 = r0.parentLayers
            java.lang.Object r4 = r4.get(r1)
            oOOO0O0O.o00oo0o.eyd3OXAZgV r4 = (oOOO0O0O.o00oo0o.C3292eyd3OXAZgV) r4
            oOOO0O0O.o00oo0.OooOOO0 r4 = r4.DxDJysLV5r
            android.graphics.Matrix r4 = r4.R7N8DF4OVS()
            r3.preConcat(r4)
            int r1 = r1 + -1
            goto L_0x003d
        L_0x0055:
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x005e
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
        L_0x005e:
            oOOO0O0O.o00oo0.OooOOO0 r1 = r0.DxDJysLV5r
            oOOO0O0O.o00oo0.BsUTWEAMAI r2 = r1.SJowARcXwM()
            if (r2 == 0) goto L_0x0073
            java.lang.Object r2 = r2.R7N8DF4OVS()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L_0x0073
            int r2 = r2.intValue()
            goto L_0x0075
        L_0x0073:
            r2 = 100
        L_0x0075:
            float r3 = (float) r9
            r4 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 / r4
            float r2 = (float) r2
            float r3 = r3 * r2
            r2 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r2
            float r3 = r3 * r4
            int r13 = (int) r3
            oOOO0O0O.o00oo0o.eyd3OXAZgV r2 = r0.matteLayer
            r14 = 0
            if (r2 == 0) goto L_0x0087
            r2 = r12
            goto L_0x0088
        L_0x0087:
            r2 = r14
        L_0x0088:
            com.airbnb.lottie.Wja3o2vx62 r15 = r0.Wja3o2vx62
            java.lang.String r16 = "Layer#drawLayer"
            if (r2 != 0) goto L_0x00d2
            boolean r2 = r20.OooO0Oo()
            if (r2 != 0) goto L_0x00d2
            com.airbnb.lottie.model.content.LBlendMode r2 = r11.HISPj7KHQ7()
            com.airbnb.lottie.model.content.LBlendMode r3 = com.airbnb.lottie.model.content.LBlendMode.NORMAL
            if (r2 != r3) goto L_0x00d2
            android.graphics.Matrix r2 = r0.matrix
            android.graphics.Matrix r1 = r1.R7N8DF4OVS()
            r2.preConcat(r1)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x00ae
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r16)
        L_0x00ae:
            android.graphics.Matrix r1 = r0.matrix
            r0.OooO0O0(r7, r1, r13, r10)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x00bc
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r16)
        L_0x00bc:
            java.lang.String r1 = r0.drawTraceName
            float r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r1)
            oOOO0O0O.o00oOoo0.cWbN6pumKk r2 = r15.OooO0oo()
            oOOO0O0O.o00oOoo0.OooOo00 r2 = r2.OooO0o0()
            java.lang.String r3 = r11.OooO00o()
            r2.HISPj7KHQ7(r3, r1)
            return
        L_0x00d2:
            boolean r2 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            java.lang.String r3 = "Layer#computeBounds"
            if (r2 == 0) goto L_0x00dd
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r3)
        L_0x00dd:
            android.graphics.RectF r2 = r0.rect
            android.graphics.Matrix r4 = r0.matrix
            r0.BsUTWEAMAI(r2, r4, r14)
            android.graphics.RectF r2 = r0.rect
            oOOO0O0O.o00oo0o.eyd3OXAZgV r4 = r0.matteLayer
            if (r4 == 0) goto L_0x00ec
            r4 = r12
            goto L_0x00ed
        L_0x00ec:
            r4 = r14
        L_0x00ed:
            r5 = 0
            if (r4 != 0) goto L_0x00f1
            goto L_0x0111
        L_0x00f1:
            com.airbnb.lottie.model.layer.Layer$MatteType r4 = r11.OyIbF7L6XB()
            com.airbnb.lottie.model.layer.Layer$MatteType r6 = com.airbnb.lottie.model.layer.Layer$MatteType.INVERT
            if (r4 != r6) goto L_0x00fa
            goto L_0x0111
        L_0x00fa:
            android.graphics.RectF r4 = r0.matteBoundsRect
            r4.set(r5, r5, r5, r5)
            oOOO0O0O.o00oo0o.eyd3OXAZgV r4 = r0.matteLayer
            android.graphics.RectF r6 = r0.matteBoundsRect
            r4.BsUTWEAMAI(r6, r8, r12)
            android.graphics.RectF r4 = r0.matteBoundsRect
            boolean r4 = r2.intersect(r4)
            if (r4 != 0) goto L_0x0111
            r2.set(r5, r5, r5, r5)
        L_0x0111:
            android.graphics.Matrix r2 = r0.matrix
            android.graphics.Matrix r1 = r1.R7N8DF4OVS()
            r2.preConcat(r1)
            android.graphics.RectF r1 = r0.rect
            android.graphics.Matrix r2 = r0.matrix
            android.graphics.RectF r4 = r0.maskBoundsRect
            r4.set(r5, r5, r5, r5)
            boolean r4 = r20.OooO0Oo()
            if (r4 != 0) goto L_0x012e
        L_0x0129:
            r19 = r15
        L_0x012b:
            r2 = 0
            goto L_0x01f2
        L_0x012e:
            oOOO0O0O.o00oo0.OooO0Oo r4 = r0.mask
            java.util.List r4 = r4.Wja3o2vx62()
            int r4 = r4.size()
            r6 = 0
        L_0x0139:
            if (r6 >= r4) goto L_0x01e4
            oOOO0O0O.o00oo0.OooO0Oo r5 = r0.mask
            java.util.List r5 = r5.Wja3o2vx62()
            java.lang.Object r5 = r5.get(r6)
            oOOO0O0O.o00oo0o0.cWbN6pumKk r5 = (oOOO0O0O.o00oo0o0.C3303cWbN6pumKk) r5
            oOOO0O0O.o00oo0.OooO0Oo r14 = r0.mask
            java.util.List r14 = r14.HISPj7KHQ7()
            java.lang.Object r14 = r14.get(r6)
            oOOO0O0O.o00oo0.BsUTWEAMAI r14 = (oOOO0O0O.o00oo0.C3217BsUTWEAMAI) r14
            java.lang.Object r14 = r14.R7N8DF4OVS()
            android.graphics.Path r14 = (android.graphics.Path) r14
            if (r14 != 0) goto L_0x0163
        L_0x015b:
            r17 = r2
            r18 = r4
            r19 = r15
            goto L_0x01d9
        L_0x0163:
            android.graphics.Path r12 = r0.path
            r12.set(r14)
            android.graphics.Path r12 = r0.path
            r12.transform(r2)
            int[] r12 = oOOO0O0O.o00oo0o.C3290Wja3o2vx62.Wja3o2vx62
            com.airbnb.lottie.model.content.Mask$MaskMode r14 = r5.HISPj7KHQ7()
            int r14 = r14.ordinal()
            r12 = r12[r14]
            r14 = 1
            if (r12 == r14) goto L_0x0129
            r14 = 2
            if (r12 == r14) goto L_0x0129
            r14 = 3
            if (r12 == r14) goto L_0x0186
            r14 = 4
            if (r12 == r14) goto L_0x0187
            goto L_0x018e
        L_0x0186:
            r14 = 4
        L_0x0187:
            boolean r5 = r5.DxDJysLV5r()
            if (r5 == 0) goto L_0x018e
            goto L_0x0129
        L_0x018e:
            android.graphics.Path r5 = r0.path
            android.graphics.RectF r12 = r0.tempMaskBoundsRect
            r14 = 0
            r5.computeBounds(r12, r14)
            if (r6 != 0) goto L_0x01a0
            android.graphics.RectF r5 = r0.maskBoundsRect
            android.graphics.RectF r12 = r0.tempMaskBoundsRect
            r5.set(r12)
            goto L_0x015b
        L_0x01a0:
            android.graphics.RectF r5 = r0.maskBoundsRect
            float r12 = r5.left
            android.graphics.RectF r14 = r0.tempMaskBoundsRect
            float r14 = r14.left
            float r12 = java.lang.Math.min(r12, r14)
            android.graphics.RectF r14 = r0.maskBoundsRect
            float r14 = r14.top
            r17 = r2
            android.graphics.RectF r2 = r0.tempMaskBoundsRect
            float r2 = r2.top
            float r2 = java.lang.Math.min(r14, r2)
            android.graphics.RectF r14 = r0.maskBoundsRect
            float r14 = r14.right
            r18 = r4
            android.graphics.RectF r4 = r0.tempMaskBoundsRect
            float r4 = r4.right
            float r4 = java.lang.Math.max(r14, r4)
            android.graphics.RectF r14 = r0.maskBoundsRect
            float r14 = r14.bottom
            r19 = r15
            android.graphics.RectF r15 = r0.tempMaskBoundsRect
            float r15 = r15.bottom
            float r14 = java.lang.Math.max(r14, r15)
            r5.set(r12, r2, r4, r14)
        L_0x01d9:
            int r6 = r6 + 1
            r2 = r17
            r4 = r18
            r15 = r19
            r12 = 1
            goto L_0x0139
        L_0x01e4:
            r19 = r15
            android.graphics.RectF r2 = r0.maskBoundsRect
            boolean r2 = r1.intersect(r2)
            if (r2 != 0) goto L_0x012b
            r2 = 0
            r1.set(r2, r2, r2, r2)
        L_0x01f2:
            android.graphics.RectF r1 = r0.canvasBounds
            int r4 = r21.getWidth()
            float r4 = (float) r4
            int r5 = r21.getHeight()
            float r5 = (float) r5
            r1.set(r2, r2, r4, r5)
            android.graphics.Matrix r1 = r0.canvasMatrix
            r7.getMatrix(r1)
            android.graphics.Matrix r1 = r0.canvasMatrix
            boolean r1 = r1.isIdentity()
            if (r1 != 0) goto L_0x021a
            android.graphics.Matrix r1 = r0.canvasMatrix
            r1.invert(r1)
            android.graphics.Matrix r1 = r0.canvasMatrix
            android.graphics.RectF r2 = r0.canvasBounds
            r1.mapRect(r2)
        L_0x021a:
            android.graphics.RectF r1 = r0.rect
            android.graphics.RectF r2 = r0.canvasBounds
            boolean r1 = r1.intersect(r2)
            if (r1 != 0) goto L_0x022a
            android.graphics.RectF r1 = r0.rect
            r2 = 0
            r1.set(r2, r2, r2, r2)
        L_0x022a:
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x0233
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r3)
        L_0x0233:
            android.graphics.RectF r1 = r0.rect
            float r1 = r1.width()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x0541
            android.graphics.RectF r1 = r0.rect
            float r1 = r1.height()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x0541
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            java.lang.String r12 = "Layer#saveLayer"
            if (r1 == 0) goto L_0x0254
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r12)
        L_0x0254:
            android.graphics.Paint r1 = r0.contentPaint
            r14 = 255(0xff, float:3.57E-43)
            r1.setAlpha(r14)
            android.graphics.Paint r1 = r0.contentPaint
            com.airbnb.lottie.model.content.LBlendMode r3 = r11.HISPj7KHQ7()
            androidx.core.graphics.BlendModeCompat r3 = r3.toNativeBlendMode()
            oOOO0O0O.o000Oo00.DxDJysLV5r.HISPj7KHQ7(r1, r3)
            android.graphics.RectF r1 = r0.rect
            android.graphics.Paint r3 = r0.contentPaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r1, r3)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x0278
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r12)
        L_0x0278:
            com.airbnb.lottie.model.content.LBlendMode r1 = r11.HISPj7KHQ7()
            com.airbnb.lottie.model.content.LBlendMode r3 = com.airbnb.lottie.model.content.LBlendMode.MULTIPLY
            if (r1 == r3) goto L_0x0285
            r20.OooO00o(r21)
            r14 = 3
            goto L_0x02b0
        L_0x0285:
            oOOO0O0O.o00oOooo.HISPj7KHQ7 r1 = r0.cWbN6pumKk
            if (r1 != 0) goto L_0x0294
            oOOO0O0O.o00oOooo.HISPj7KHQ7 r1 = new oOOO0O0O.o00oOooo.HISPj7KHQ7
            r1.<init>()
            r0.cWbN6pumKk = r1
            r3 = -1
            r1.setColor(r3)
        L_0x0294:
            android.graphics.RectF r1 = r0.rect
            float r3 = r1.left
            float r3 = r3 - r2
            float r4 = r1.top
            float r4 = r4 - r2
            float r5 = r1.right
            float r5 = r5 + r2
            float r1 = r1.bottom
            float r6 = r1 + r2
            oOOO0O0O.o00oOooo.HISPj7KHQ7 r15 = r0.cWbN6pumKk
            r1 = r21
            r2 = r3
            r3 = r4
            r4 = r5
            r14 = 3
            r5 = r6
            r6 = r15
            r1.drawRect(r2, r3, r4, r5, r6)
        L_0x02b0:
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x02b9
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r16)
        L_0x02b9:
            android.graphics.Matrix r1 = r0.matrix
            r0.OooO0O0(r7, r1, r13, r10)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x02c7
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r16)
        L_0x02c7:
            boolean r1 = r20.OooO0Oo()
            java.lang.String r2 = "Layer#restoreLayer"
            if (r1 == 0) goto L_0x04e9
            android.graphics.Matrix r1 = r0.matrix
            boolean r3 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r3 == 0) goto L_0x02da
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r12)
        L_0x02da:
            android.graphics.RectF r3 = r0.rect
            android.graphics.Paint r4 = r0.dstInPaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r3, r4)
            boolean r3 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r3 == 0) goto L_0x02ea
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r12)
        L_0x02ea:
            r3 = 0
        L_0x02eb:
            oOOO0O0O.o00oo0.OooO0Oo r4 = r0.mask
            java.util.List r4 = r4.Wja3o2vx62()
            int r4 = r4.size()
            if (r3 >= r4) goto L_0x04d4
            oOOO0O0O.o00oo0.OooO0Oo r4 = r0.mask
            java.util.List r4 = r4.Wja3o2vx62()
            java.lang.Object r4 = r4.get(r3)
            oOOO0O0O.o00oo0o0.cWbN6pumKk r4 = (oOOO0O0O.o00oo0o0.C3303cWbN6pumKk) r4
            oOOO0O0O.o00oo0.OooO0Oo r5 = r0.mask
            java.util.List r5 = r5.HISPj7KHQ7()
            java.lang.Object r5 = r5.get(r3)
            oOOO0O0O.o00oo0.BsUTWEAMAI r5 = (oOOO0O0O.o00oo0.C3217BsUTWEAMAI) r5
            oOOO0O0O.o00oo0.OooO0Oo r6 = r0.mask
            java.util.List r6 = r6.eyd3OXAZgV()
            java.lang.Object r6 = r6.get(r3)
            oOOO0O0O.o00oo0.BsUTWEAMAI r6 = (oOOO0O0O.o00oo0.C3217BsUTWEAMAI) r6
            int[] r10 = oOOO0O0O.o00oo0o.C3290Wja3o2vx62.Wja3o2vx62
            com.airbnb.lottie.model.content.Mask$MaskMode r13 = r4.HISPj7KHQ7()
            int r13 = r13.ordinal()
            r10 = r10[r13]
            r13 = 1
            if (r10 == r13) goto L_0x048f
            r15 = 1076048691(0x40233333, float:2.55)
            r13 = 2
            if (r10 == r13) goto L_0x041c
            if (r10 == r14) goto L_0x03a4
            r13 = 4
            if (r10 == r13) goto L_0x0339
        L_0x0335:
            r5 = 255(0xff, float:3.57E-43)
            goto L_0x04d0
        L_0x0339:
            boolean r4 = r4.DxDJysLV5r()
            if (r4 == 0) goto L_0x037a
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.contentPaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r4, r10)
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.contentPaint
            r7.drawRect(r4, r10)
            java.lang.Object r4 = r5.R7N8DF4OVS()
            android.graphics.Path r4 = (android.graphics.Path) r4
            android.graphics.Path r5 = r0.path
            r5.set(r4)
            android.graphics.Path r4 = r0.path
            r4.transform(r1)
            android.graphics.Paint r4 = r0.contentPaint
            java.lang.Object r5 = r6.R7N8DF4OVS()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            float r5 = (float) r5
            float r5 = r5 * r15
            int r5 = (int) r5
            r4.setAlpha(r5)
            android.graphics.Path r4 = r0.path
            android.graphics.Paint r5 = r0.dstOutPaint
            r7.drawPath(r4, r5)
            r21.restore()
            goto L_0x0335
        L_0x037a:
            java.lang.Object r4 = r5.R7N8DF4OVS()
            android.graphics.Path r4 = (android.graphics.Path) r4
            android.graphics.Path r5 = r0.path
            r5.set(r4)
            android.graphics.Path r4 = r0.path
            r4.transform(r1)
            android.graphics.Paint r4 = r0.contentPaint
            java.lang.Object r5 = r6.R7N8DF4OVS()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            float r5 = (float) r5
            float r5 = r5 * r15
            int r5 = (int) r5
            r4.setAlpha(r5)
            android.graphics.Path r4 = r0.path
            android.graphics.Paint r5 = r0.contentPaint
            r7.drawPath(r4, r5)
            goto L_0x0335
        L_0x03a4:
            r13 = 4
            boolean r4 = r4.DxDJysLV5r()
            if (r4 == 0) goto L_0x03e7
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.dstInPaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r4, r10)
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.contentPaint
            r7.drawRect(r4, r10)
            android.graphics.Paint r4 = r0.dstOutPaint
            java.lang.Object r6 = r6.R7N8DF4OVS()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            float r6 = (float) r6
            float r6 = r6 * r15
            int r6 = (int) r6
            r4.setAlpha(r6)
            java.lang.Object r4 = r5.R7N8DF4OVS()
            android.graphics.Path r4 = (android.graphics.Path) r4
            android.graphics.Path r5 = r0.path
            r5.set(r4)
            android.graphics.Path r4 = r0.path
            r4.transform(r1)
            android.graphics.Path r4 = r0.path
            android.graphics.Paint r5 = r0.dstOutPaint
            r7.drawPath(r4, r5)
            r21.restore()
            goto L_0x0335
        L_0x03e7:
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.dstInPaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r4, r10)
            java.lang.Object r4 = r5.R7N8DF4OVS()
            android.graphics.Path r4 = (android.graphics.Path) r4
            android.graphics.Path r5 = r0.path
            r5.set(r4)
            android.graphics.Path r4 = r0.path
            r4.transform(r1)
            android.graphics.Paint r4 = r0.contentPaint
            java.lang.Object r5 = r6.R7N8DF4OVS()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            float r5 = (float) r5
            float r5 = r5 * r15
            int r5 = (int) r5
            r4.setAlpha(r5)
            android.graphics.Path r4 = r0.path
            android.graphics.Paint r5 = r0.contentPaint
            r7.drawPath(r4, r5)
            r21.restore()
            goto L_0x0335
        L_0x041c:
            r13 = 4
            if (r3 != 0) goto L_0x0434
            android.graphics.Paint r10 = r0.contentPaint
            r13 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r10.setColor(r13)
            android.graphics.Paint r10 = r0.contentPaint
            r13 = 255(0xff, float:3.57E-43)
            r10.setAlpha(r13)
            android.graphics.RectF r10 = r0.rect
            android.graphics.Paint r13 = r0.contentPaint
            r7.drawRect(r10, r13)
        L_0x0434:
            boolean r4 = r4.DxDJysLV5r()
            if (r4 == 0) goto L_0x0476
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.dstOutPaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r4, r10)
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r10 = r0.contentPaint
            r7.drawRect(r4, r10)
            android.graphics.Paint r4 = r0.dstOutPaint
            java.lang.Object r6 = r6.R7N8DF4OVS()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            float r6 = (float) r6
            float r6 = r6 * r15
            int r6 = (int) r6
            r4.setAlpha(r6)
            java.lang.Object r4 = r5.R7N8DF4OVS()
            android.graphics.Path r4 = (android.graphics.Path) r4
            android.graphics.Path r5 = r0.path
            r5.set(r4)
            android.graphics.Path r4 = r0.path
            r4.transform(r1)
            android.graphics.Path r4 = r0.path
            android.graphics.Paint r5 = r0.dstOutPaint
            r7.drawPath(r4, r5)
            r21.restore()
            goto L_0x0335
        L_0x0476:
            java.lang.Object r4 = r5.R7N8DF4OVS()
            android.graphics.Path r4 = (android.graphics.Path) r4
            android.graphics.Path r5 = r0.path
            r5.set(r4)
            android.graphics.Path r4 = r0.path
            r4.transform(r1)
            android.graphics.Path r4 = r0.path
            android.graphics.Paint r5 = r0.dstOutPaint
            r7.drawPath(r4, r5)
            goto L_0x0335
        L_0x048f:
            oOOO0O0O.o00oo0.OooO0Oo r4 = r0.mask
            java.util.List r4 = r4.HISPj7KHQ7()
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x049c
            goto L_0x04bd
        L_0x049c:
            r4 = 0
        L_0x049d:
            oOOO0O0O.o00oo0.OooO0Oo r5 = r0.mask
            java.util.List r5 = r5.Wja3o2vx62()
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x04c2
            oOOO0O0O.o00oo0.OooO0Oo r5 = r0.mask
            java.util.List r5 = r5.Wja3o2vx62()
            java.lang.Object r5 = r5.get(r4)
            oOOO0O0O.o00oo0o0.cWbN6pumKk r5 = (oOOO0O0O.o00oo0o0.C3303cWbN6pumKk) r5
            com.airbnb.lottie.model.content.Mask$MaskMode r5 = r5.HISPj7KHQ7()
            com.airbnb.lottie.model.content.Mask$MaskMode r6 = com.airbnb.lottie.model.content.Mask$MaskMode.MASK_MODE_NONE
            if (r5 == r6) goto L_0x04bf
        L_0x04bd:
            goto L_0x0335
        L_0x04bf:
            int r4 = r4 + 1
            goto L_0x049d
        L_0x04c2:
            android.graphics.Paint r4 = r0.contentPaint
            r5 = 255(0xff, float:3.57E-43)
            r4.setAlpha(r5)
            android.graphics.RectF r4 = r0.rect
            android.graphics.Paint r6 = r0.contentPaint
            r7.drawRect(r4, r6)
        L_0x04d0:
            int r3 = r3 + 1
            goto L_0x02eb
        L_0x04d4:
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x04dd
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r2)
        L_0x04dd:
            r21.restore()
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x04e9
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
        L_0x04e9:
            oOOO0O0O.o00oo0o.eyd3OXAZgV r1 = r0.matteLayer
            if (r1 == 0) goto L_0x052c
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            java.lang.String r3 = "Layer#drawMatte"
            if (r1 == 0) goto L_0x04fb
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r3)
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r12)
        L_0x04fb:
            android.graphics.RectF r1 = r0.rect
            android.graphics.Paint r4 = r0.mattePaint
            oOOO0O0O.o00ooO00.C3320OooO0OO.cWbN6pumKk(r7, r1, r4)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x050b
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r12)
        L_0x050b:
            r20.OooO00o(r21)
            oOOO0O0O.o00oo0o.eyd3OXAZgV r1 = r0.matteLayer
            r4 = 0
            r1.cWbN6pumKk(r7, r8, r9, r4)
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x051d
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r2)
        L_0x051d:
            r21.restore()
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x052c
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r3)
        L_0x052c:
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x0535
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r2)
        L_0x0535:
            r21.restore()
            boolean r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r1 == 0) goto L_0x0541
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
        L_0x0541:
            boolean r1 = r0.outlineMasksAndMattes
            if (r1 == 0) goto L_0x057a
            android.graphics.Paint r1 = r0.outlineMasksAndMattesPaint
            if (r1 == 0) goto L_0x057a
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r1.setStyle(r2)
            android.graphics.Paint r1 = r0.outlineMasksAndMattesPaint
            r2 = -251901(0xfffffffffffc2803, float:NaN)
            r1.setColor(r2)
            android.graphics.Paint r1 = r0.outlineMasksAndMattesPaint
            r2 = 1082130432(0x40800000, float:4.0)
            r1.setStrokeWidth(r2)
            android.graphics.RectF r1 = r0.rect
            android.graphics.Paint r2 = r0.outlineMasksAndMattesPaint
            r7.drawRect(r1, r2)
            android.graphics.Paint r1 = r0.outlineMasksAndMattesPaint
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r1.setStyle(r2)
            android.graphics.Paint r1 = r0.outlineMasksAndMattesPaint
            r2 = 1357638635(0x50ebebeb, float:3.1664855E10)
            r1.setColor(r2)
            android.graphics.RectF r1 = r0.rect
            android.graphics.Paint r2 = r0.outlineMasksAndMattesPaint
            r7.drawRect(r1, r2)
        L_0x057a:
            java.lang.String r1 = r0.drawTraceName
            float r1 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r1)
            oOOO0O0O.o00oOoo0.cWbN6pumKk r2 = r19.OooO0oo()
            oOOO0O0O.o00oOoo0.OooOo00 r2 = r2.OooO0o0()
            java.lang.String r3 = r11.OooO00o()
            r2.HISPj7KHQ7(r3, r1)
            return
        L_0x0590:
            java.lang.String r1 = r0.drawTraceName
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo0o.C3292eyd3OXAZgV.cWbN6pumKk(android.graphics.Canvas, android.graphics.Matrix, int, oOOO0O0O.o00ooO00.Wja3o2vx62):void");
    }

    public void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        this.DxDJysLV5r.eyd3OXAZgV(obj, eyd3oxazgv);
    }

    public final String getName() {
        return this.eyd3OXAZgV.OooO00o();
    }
}
