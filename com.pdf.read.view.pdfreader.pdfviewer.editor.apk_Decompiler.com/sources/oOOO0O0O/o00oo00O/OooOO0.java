package oOOO0O0O.o00oo00O;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3233OooOOO0;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0Oo.C3271OooO0OO;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.OooO0O0;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

public final class OooOO0 implements R7N8DF4OVS, OooO0o, OooO0O0, C3219HISPj7KHQ7, OooO0OO {
    private BsUTWEAMAI contentGroup;
    private final C3217BsUTWEAMAI copies;
    private final boolean hidden;
    private final C3292eyd3OXAZgV layer;
    private final Wja3o2vx62 lottieDrawable;
    private final Matrix matrix = new Matrix();
    private final String name;
    private final C3217BsUTWEAMAI offset;
    private final Path path = new Path();
    private final C3233OooOOO0 transform;

    public OooOO0(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, OooO0O0 oooO0O0) {
        this.lottieDrawable = wja3o2vx62;
        this.layer = eyd3oxazgv;
        this.name = oooO0O0.eyd3OXAZgV();
        this.hidden = oooO0O0.R7N8DF4OVS();
        C3234OyIbF7L6XB OooOOoo = oooO0O0.Wja3o2vx62().eyd3OXAZgV();
        this.copies = OooOOoo;
        eyd3oxazgv.SJowARcXwM(OooOOoo);
        OooOOoo.HISPj7KHQ7(this);
        C3234OyIbF7L6XB OooOOoo2 = oooO0O0.DxDJysLV5r().eyd3OXAZgV();
        this.offset = OooOOoo2;
        eyd3oxazgv.SJowARcXwM(OooOOoo2);
        OooOOoo2.HISPj7KHQ7(this);
        C3271OooO0OO BsUTWEAMAI = oooO0O0.BsUTWEAMAI();
        BsUTWEAMAI.getClass();
        C3233OooOOO0 oooOOO0 = new C3233OooOOO0(BsUTWEAMAI);
        this.transform = oooOOO0;
        oooOOO0.HISPj7KHQ7(eyd3oxazgv);
        oooOOO0.Wja3o2vx62(this);
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix2, boolean z) {
        this.contentGroup.BsUTWEAMAI(rectF, matrix2, z);
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        C3321OyIbF7L6XB.cWbN6pumKk(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2, this);
        for (int i2 = 0; i2 < this.contentGroup.R7N8DF4OVS().size(); i2++) {
            C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) this.contentGroup.R7N8DF4OVS().get(i2);
            if (dxDJysLV5r instanceof OooO0OO) {
                C3321OyIbF7L6XB.cWbN6pumKk(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2, (OooO0OO) dxDJysLV5r);
            }
        }
    }

    public final void HISPj7KHQ7() {
        this.lottieDrawable.invalidateSelf();
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0005 A[LOOP:0: B:3:0x0005->B:6:0x000f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(java.util.ListIterator r9) {
        /*
            r8 = this;
            oOOO0O0O.o00oo00O.BsUTWEAMAI r0 = r8.contentGroup
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r9.previous()
            if (r0 == r8) goto L_0x0012
            goto L_0x0005
        L_0x0012:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0017:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x002a
            java.lang.Object r0 = r9.previous()
            oOOO0O0O.o00oo00O.DxDJysLV5r r0 = (oOOO0O0O.o00oo00O.C3245DxDJysLV5r) r0
            r6.add(r0)
            r9.remove()
            goto L_0x0017
        L_0x002a:
            java.util.Collections.reverse(r6)
            oOOO0O0O.o00oo00O.BsUTWEAMAI r9 = new oOOO0O0O.o00oo00O.BsUTWEAMAI
            com.airbnb.lottie.Wja3o2vx62 r2 = r8.lottieDrawable
            oOOO0O0O.o00oo0o.eyd3OXAZgV r3 = r8.layer
            boolean r5 = r8.hidden
            r7 = 0
            java.lang.String r4 = "Repeater"
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.contentGroup = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo00O.OooOO0.R7N8DF4OVS(java.util.ListIterator):void");
    }

    public final void Wja3o2vx62(List list, List list2) {
        this.contentGroup.Wja3o2vx62(list, list2);
    }

    public final void cWbN6pumKk(Canvas canvas, Matrix matrix2, int i, C3324Wja3o2vx62 wja3o2vx62) {
        float floatValue = ((Float) this.copies.R7N8DF4OVS()).floatValue();
        float floatValue2 = ((Float) this.offset.R7N8DF4OVS()).floatValue();
        float floatValue3 = ((Float) this.transform.OyIbF7L6XB().R7N8DF4OVS()).floatValue() / 100.0f;
        float floatValue4 = ((Float) this.transform.BsUTWEAMAI().R7N8DF4OVS()).floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.matrix.set(matrix2);
            float f = (float) i2;
            this.matrix.preConcat(this.transform.cWbN6pumKk(f + floatValue2));
            this.contentGroup.cWbN6pumKk(canvas, this.matrix, (int) (C3321OyIbF7L6XB.R7N8DF4OVS(floatValue3, floatValue4, f / floatValue) * ((float) i)), wja3o2vx62);
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        if (!this.transform.eyd3OXAZgV(obj, eyd3oxazgv)) {
            if (obj == C3191OooOOOo.OooO0oO) {
                this.copies.OooO0OO(eyd3oxazgv);
            } else if (obj == C3191OooOOOo.OooO0oo) {
                this.offset.OooO0OO(eyd3oxazgv);
            }
        }
    }

    public final String getName() {
        return this.name;
    }

    public final Path getPath() {
        Path path2 = this.contentGroup.getPath();
        this.path.reset();
        float floatValue = ((Float) this.copies.R7N8DF4OVS()).floatValue();
        float floatValue2 = ((Float) this.offset.R7N8DF4OVS()).floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.matrix.set(this.transform.cWbN6pumKk(((float) i) + floatValue2));
            this.path.addPath(path2, this.matrix);
        }
        return this.path;
    }
}
