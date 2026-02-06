package oOOO0O0O.o00oo0o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0.C3236SJowARcXwM;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3318OooO00o;
import oOOO0O0O.o00ooO00.C3319OooO0O0;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3279BsUTWEAMAI extends C3292eyd3OXAZgV {
    private boolean clipToCompositionBounds = true;
    private C3236SJowARcXwM dropShadowAnimation;
    private Boolean hasMasks;
    private Boolean hasMatte;
    private final RectF layerBounds = new RectF();
    private final List<C3292eyd3OXAZgV> layers = new ArrayList();
    private final RectF newClipRect = new RectF();
    private final C3319OooO0O0 offscreenLayer = new C3319OooO0O0();
    private final C3318OooO00o offscreenOp = new C3318OooO00o();
    private float progress;
    private final RectF rect = new RectF();
    private C3217BsUTWEAMAI timeRemapping;

    public C3279BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, C3291cWbN6pumKk cwbn6pumkk, List list, C3203cWbN6pumKk cwbn6pumkk2) {
        super(wja3o2vx62, cwbn6pumkk);
        C3292eyd3OXAZgV eyd3oxazgv;
        C3292eyd3OXAZgV eyd3oxazgv2;
        C3276Wja3o2vx62 OooOOO0 = cwbn6pumkk.OooOOO0();
        if (OooOOO0 != null) {
            C3234OyIbF7L6XB OooOOoo = OooOOO0.eyd3OXAZgV();
            this.timeRemapping = OooOOoo;
            SJowARcXwM(OooOOoo);
            this.timeRemapping.HISPj7KHQ7(this);
        } else {
            this.timeRemapping = null;
        }
        C0795SJowARcXwM sJowARcXwM = new C0795SJowARcXwM(cwbn6pumkk2.OooO0O0().size());
        int size = list.size() - 1;
        C3292eyd3OXAZgV eyd3oxazgv3 = null;
        while (true) {
            if (size >= 0) {
                C3291cWbN6pumKk cwbn6pumkk3 = (C3291cWbN6pumKk) list.get(size);
                switch (C3290Wja3o2vx62.HISPj7KHQ7[cwbn6pumkk3.cWbN6pumKk().ordinal()]) {
                    case 1:
                        eyd3oxazgv2 = new C3287OyIbF7L6XB(wja3o2vx62, cwbn6pumkk3, this, cwbn6pumkk2);
                        break;
                    case 2:
                        eyd3oxazgv2 = new C3279BsUTWEAMAI(wja3o2vx62, cwbn6pumkk3, cwbn6pumkk2.OooO0o(cwbn6pumkk3.OooO0o0()), cwbn6pumkk2);
                        break;
                    case 3:
                        eyd3oxazgv2 = new C3282OooO00o(wja3o2vx62, cwbn6pumkk3);
                        break;
                    case 4:
                        eyd3oxazgv2 = new C3288R7N8DF4OVS(wja3o2vx62, cwbn6pumkk3);
                        break;
                    case 5:
                        eyd3oxazgv2 = new C3292eyd3OXAZgV(wja3o2vx62, cwbn6pumkk3);
                        break;
                    case 6:
                        eyd3oxazgv2 = new C3286OooO0o0(wja3o2vx62, cwbn6pumkk3);
                        break;
                    default:
                        C3316DxDJysLV5r.eyd3OXAZgV("Unknown layer type " + cwbn6pumkk3.cWbN6pumKk());
                        eyd3oxazgv2 = null;
                        break;
                }
                if (eyd3oxazgv2 != null) {
                    sJowARcXwM.cWbN6pumKk(eyd3oxazgv2.eyd3OXAZgV.BsUTWEAMAI(), eyd3oxazgv2);
                    if (eyd3oxazgv3 != null) {
                        eyd3oxazgv3.OooO0oO(eyd3oxazgv2);
                        eyd3oxazgv3 = null;
                    } else {
                        this.layers.add(0, eyd3oxazgv2);
                        int i = C3280DxDJysLV5r.HISPj7KHQ7[cwbn6pumkk3.OyIbF7L6XB().ordinal()];
                        if (i == 1 || i == 2) {
                            eyd3oxazgv3 = eyd3oxazgv2;
                        }
                    }
                }
                size--;
            } else {
                for (int i2 = 0; i2 < sJowARcXwM.OyIbF7L6XB(); i2++) {
                    C3292eyd3OXAZgV eyd3oxazgv4 = (C3292eyd3OXAZgV) sJowARcXwM.DxDJysLV5r(sJowARcXwM.R7N8DF4OVS(i2));
                    if (!(eyd3oxazgv4 == null || (eyd3oxazgv = (C3292eyd3OXAZgV) sJowARcXwM.DxDJysLV5r(eyd3oxazgv4.eyd3OXAZgV.OooO0O0())) == null)) {
                        eyd3oxazgv4.OooO(eyd3oxazgv);
                    }
                }
                if (this.eyd3OXAZgV.DxDJysLV5r() != null) {
                    this.dropShadowAnimation = new C3236SJowARcXwM(this, this, this.eyd3OXAZgV.DxDJysLV5r());
                    return;
                }
                return;
            }
        }
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix, boolean z) {
        super.BsUTWEAMAI(rectF, matrix, z);
        for (int size = this.layers.size() - 1; size >= 0; size--) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.layers.get(size).BsUTWEAMAI(this.rect, this.HISPj7KHQ7, true);
            rectF.union(this.rect);
        }
    }

    public final void OooO0O0(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        Canvas canvas2;
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("CompositionLayer#draw");
        }
        boolean z = false;
        boolean z2 = (wja3o2vx62 == null && this.dropShadowAnimation == null) ? false : true;
        Wja3o2vx62 wja3o2vx622 = this.Wja3o2vx62;
        if ((wja3o2vx622.OooOoO() && this.layers.size() > 1 && i != 255) || (z2 && wja3o2vx622.OooOoOO())) {
            z = true;
        }
        int i2 = z ? 255 : i;
        C3236SJowARcXwM sJowARcXwM = this.dropShadowAnimation;
        if (sJowARcXwM != null) {
            wja3o2vx62 = sJowARcXwM.Wja3o2vx62(matrix, i2);
        }
        boolean z3 = this.clipToCompositionBounds;
        C3291cWbN6pumKk cwbn6pumkk = this.eyd3OXAZgV;
        if (z3 || !"__container".equals(cwbn6pumkk.OooO00o())) {
            this.newClipRect.set(0.0f, 0.0f, cwbn6pumkk.OooO0Oo(), cwbn6pumkk.OooO0OO());
            matrix.mapRect(this.newClipRect);
        } else {
            this.newClipRect.setEmpty();
            for (C3292eyd3OXAZgV BsUTWEAMAI : this.layers) {
                BsUTWEAMAI.BsUTWEAMAI(this.layerBounds, matrix, true);
                this.newClipRect.union(this.layerBounds);
            }
        }
        if (z) {
            C3318OooO00o oooO00o = this.offscreenOp;
            oooO00o.HISPj7KHQ7 = 255;
            oooO00o.Wja3o2vx62 = null;
            oooO00o.HISPj7KHQ7 = i;
            if (wja3o2vx62 != null) {
                wja3o2vx62.Wja3o2vx62(oooO00o);
                wja3o2vx62 = null;
            }
            canvas2 = this.offscreenLayer.BsUTWEAMAI(canvas, this.newClipRect, this.offscreenOp);
        } else {
            canvas2 = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.newClipRect)) {
            for (int size = this.layers.size() - 1; size >= 0; size--) {
                this.layers.get(size).cWbN6pumKk(canvas2, matrix, i2, wja3o2vx62);
            }
        }
        if (z) {
            this.offscreenLayer.eyd3OXAZgV();
        }
        canvas.restore();
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("CompositionLayer#draw");
        }
    }

    public final void OooO0o(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2) {
        for (int i2 = 0; i2 < this.layers.size(); i2++) {
            this.layers.get(i2).DxDJysLV5r(bsUTWEAMAI, i, arrayList, bsUTWEAMAI2);
        }
    }

    public final void OooO0oo(boolean z) {
        super.OooO0oo(z);
        for (C3292eyd3OXAZgV OooO0oo : this.layers) {
            OooO0oo.OooO0oo(z);
        }
    }

    public final void OooOO0(float f) {
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("CompositionLayer#setProgress");
        }
        this.progress = f;
        super.OooOO0(f);
        C3217BsUTWEAMAI bsUTWEAMAI = this.timeRemapping;
        C3291cWbN6pumKk cwbn6pumkk = this.eyd3OXAZgV;
        if (bsUTWEAMAI != null) {
            f = ((cwbn6pumkk.eyd3OXAZgV().OyIbF7L6XB() * ((Float) this.timeRemapping.R7N8DF4OVS()).floatValue()) - cwbn6pumkk.eyd3OXAZgV().OooO0oO()) / (this.Wja3o2vx62.OooO0oo().BsUTWEAMAI() + 0.01f);
        }
        if (this.timeRemapping == null) {
            f -= cwbn6pumkk.OooOO0();
        }
        if (cwbn6pumkk.OooOOO() != 0.0f && !"__container".equals(cwbn6pumkk.OooO00o())) {
            f /= cwbn6pumkk.OooOOO();
        }
        for (int size = this.layers.size() - 1; size >= 0; size--) {
            this.layers.get(size).OooOO0(f);
        }
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("CompositionLayer#setProgress");
        }
    }

    public final float OooOO0O() {
        return this.progress;
    }

    public final void OooOO0o(boolean z) {
        this.clipToCompositionBounds = z;
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        C3236SJowARcXwM sJowARcXwM;
        C3236SJowARcXwM sJowARcXwM2;
        C3236SJowARcXwM sJowARcXwM3;
        C3236SJowARcXwM sJowARcXwM4;
        C3236SJowARcXwM sJowARcXwM5;
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        if (obj == C3191OooOOOo.OooOOo0) {
            if (eyd3oxazgv == null) {
                C3217BsUTWEAMAI bsUTWEAMAI = this.timeRemapping;
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.OooO0OO((C3314eyd3OXAZgV) null);
                    return;
                }
                return;
            }
            C3232OooOOO oooOOO = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.timeRemapping = oooOOO;
            oooOOO.HISPj7KHQ7(this);
            SJowARcXwM(this.timeRemapping);
        } else if (obj == 5 && (sJowARcXwM5 = this.dropShadowAnimation) != null) {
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
