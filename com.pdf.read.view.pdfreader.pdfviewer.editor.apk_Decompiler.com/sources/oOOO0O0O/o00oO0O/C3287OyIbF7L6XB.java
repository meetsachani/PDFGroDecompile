package oOOO0O0O.o00oo0o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import java.util.ArrayList;
import java.util.Collections;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo0.C3236SJowARcXwM;
import oOOO0O0O.o00oo00O.BsUTWEAMAI;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o0.C3295HISPj7KHQ7;
import oOOO0O0O.o00oo0o0.OooO0o;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3287OyIbF7L6XB extends C3292eyd3OXAZgV {
    private final C3279BsUTWEAMAI compositionLayer;
    private final BsUTWEAMAI contentGroup;
    private C3236SJowARcXwM dropShadowAnimation;

    public C3287OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, C3291cWbN6pumKk cwbn6pumkk, C3279BsUTWEAMAI bsUTWEAMAI, C3203cWbN6pumKk cwbn6pumkk2) {
        super(wja3o2vx62, cwbn6pumkk);
        this.compositionLayer = bsUTWEAMAI;
        BsUTWEAMAI bsUTWEAMAI2 = new BsUTWEAMAI(wja3o2vx62, this, new OooO0o("__container", cwbn6pumkk.OooO0o(), false), cwbn6pumkk2);
        this.contentGroup = bsUTWEAMAI2;
        bsUTWEAMAI2.Wja3o2vx62(Collections.emptyList(), Collections.emptyList());
        if (this.eyd3OXAZgV.DxDJysLV5r() != null) {
            this.dropShadowAnimation = new C3236SJowARcXwM(this, this, this.eyd3OXAZgV.DxDJysLV5r());
        }
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix, boolean z) {
        super.BsUTWEAMAI(rectF, matrix, z);
        this.contentGroup.BsUTWEAMAI(rectF, this.HISPj7KHQ7, z);
    }

    public final void OooO0O0(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        C3236SJowARcXwM sJowARcXwM = this.dropShadowAnimation;
        if (sJowARcXwM != null) {
            wja3o2vx62 = sJowARcXwM.Wja3o2vx62(matrix, i);
        }
        this.contentGroup.cWbN6pumKk(canvas, matrix, i, wja3o2vx62);
    }

    public final C3295HISPj7KHQ7 OooO0OO() {
        C3295HISPj7KHQ7 Wja3o2vx62 = this.eyd3OXAZgV.Wja3o2vx62();
        return Wja3o2vx62 != null ? Wja3o2vx62 : this.compositionLayer.eyd3OXAZgV.Wja3o2vx62();
    }

    public final void OooO0o(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        this.contentGroup.DxDJysLV5r(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2);
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        C3236SJowARcXwM sJowARcXwM;
        C3236SJowARcXwM sJowARcXwM2;
        C3236SJowARcXwM sJowARcXwM3;
        C3236SJowARcXwM sJowARcXwM4;
        C3236SJowARcXwM sJowARcXwM5;
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        PointF pointF = C3191OooOOOo.HISPj7KHQ7;
        if (obj == 5 && (sJowARcXwM5 = this.dropShadowAnimation) != null) {
            sJowARcXwM5.eyd3OXAZgV(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOOoo && (sJowARcXwM4 = this.dropShadowAnimation) != null) {
            sJowARcXwM4.R7N8DF4OVS(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOo00 && (sJowARcXwM3 = this.dropShadowAnimation) != null) {
            sJowARcXwM3.DxDJysLV5r(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOo0 && (sJowARcXwM2 = this.dropShadowAnimation) != null) {
            sJowARcXwM2.BsUTWEAMAI(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OooOo0O && (sJowARcXwM = this.dropShadowAnimation) != null) {
            sJowARcXwM.cWbN6pumKk(eyd3oxazgv);
        }
    }
}
