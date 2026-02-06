package oOOO0O0O.o00oo0o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3189OooOOO0;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3236SJowARcXwM;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3318OooO00o;
import oOOO0O0O.o00ooO00.C3319OooO0O0;
import oOOO0O0O.o00ooO00.C3320OooO0OO;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3288R7N8DF4OVS extends C3292eyd3OXAZgV {
    private C3217BsUTWEAMAI colorFilterAnimation;
    private C3236SJowARcXwM dropShadowAnimation;
    private final Rect dst = new Rect();
    private C3217BsUTWEAMAI imageAnimation;
    private final RectF layerBounds = new RectF();
    private final C3189OooOOO0 lottieImageAsset;
    private C3319OooO0O0 offscreenLayer;
    private C3318OooO00o offscreenOp;
    private final Paint paint = new Paint(3);
    private final Rect src = new Rect();

    public C3288R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, C3291cWbN6pumKk cwbn6pumkk) {
        super(wja3o2vx62, cwbn6pumkk);
        this.lottieImageAsset = wja3o2vx62.OooOOO0(cwbn6pumkk.OooO0o0());
        if (this.eyd3OXAZgV.DxDJysLV5r() != null) {
            this.dropShadowAnimation = new C3236SJowARcXwM(this, this, this.eyd3OXAZgV.DxDJysLV5r());
        }
    }

    public final void BsUTWEAMAI(RectF rectF, Matrix matrix, boolean z) {
        super.BsUTWEAMAI(rectF, matrix, z);
        if (this.lottieImageAsset != null) {
            float eyd3OXAZgV = C3320OooO0OO.eyd3OXAZgV();
            if (this.Wja3o2vx62.OooOOO()) {
                rectF.set(0.0f, 0.0f, ((float) this.lottieImageAsset.R7N8DF4OVS()) * eyd3OXAZgV, ((float) this.lottieImageAsset.DxDJysLV5r()) * eyd3OXAZgV);
            } else {
                Bitmap OooOO0O = OooOO0O();
                if (OooOO0O != null) {
                    rectF.set(0.0f, 0.0f, ((float) OooOO0O.getWidth()) * eyd3OXAZgV, ((float) OooOO0O.getHeight()) * eyd3OXAZgV);
                } else {
                    rectF.set(0.0f, 0.0f, ((float) this.lottieImageAsset.R7N8DF4OVS()) * eyd3OXAZgV, ((float) this.lottieImageAsset.DxDJysLV5r()) * eyd3OXAZgV);
                }
            }
            this.HISPj7KHQ7.mapRect(rectF);
        }
    }

    public final void OooO0O0(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        Bitmap OooOO0O = OooOO0O();
        if (OooOO0O != null && !OooOO0O.isRecycled() && this.lottieImageAsset != null) {
            float eyd3OXAZgV = C3320OooO0OO.eyd3OXAZgV();
            this.paint.setAlpha(i);
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorFilterAnimation;
            if (bsUTWEAMAI != null) {
                this.paint.setColorFilter((ColorFilter) bsUTWEAMAI.R7N8DF4OVS());
            }
            C3236SJowARcXwM sJowARcXwM = this.dropShadowAnimation;
            if (sJowARcXwM != null) {
                wja3o2vx62 = sJowARcXwM.Wja3o2vx62(matrix, i);
            }
            boolean z = false;
            this.src.set(0, 0, OooOO0O.getWidth(), OooOO0O.getHeight());
            if (this.Wja3o2vx62.OooOOO()) {
                this.dst.set(0, 0, (int) (((float) this.lottieImageAsset.R7N8DF4OVS()) * eyd3OXAZgV), (int) (((float) this.lottieImageAsset.DxDJysLV5r()) * eyd3OXAZgV));
            } else {
                this.dst.set(0, 0, (int) (((float) OooOO0O.getWidth()) * eyd3OXAZgV), (int) (((float) OooOO0O.getHeight()) * eyd3OXAZgV));
            }
            if (wja3o2vx62 != null) {
                z = true;
            }
            if (z) {
                if (this.offscreenLayer == null) {
                    this.offscreenLayer = new C3319OooO0O0();
                }
                if (this.offscreenOp == null) {
                    this.offscreenOp = new C3318OooO00o();
                }
                C3318OooO00o oooO00o = this.offscreenOp;
                oooO00o.HISPj7KHQ7 = 255;
                oooO00o.Wja3o2vx62 = null;
                wja3o2vx62.getClass();
                C3324Wja3o2vx62 wja3o2vx622 = new C3324Wja3o2vx62(wja3o2vx62);
                oooO00o.Wja3o2vx62 = wja3o2vx622;
                wja3o2vx622.SJowARcXwM(i);
                RectF rectF = this.layerBounds;
                Rect rect = this.dst;
                rectF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
                matrix.mapRect(this.layerBounds);
                canvas = this.offscreenLayer.BsUTWEAMAI(canvas, this.layerBounds, this.offscreenOp);
            }
            canvas.save();
            canvas.concat(matrix);
            canvas.drawBitmap(OooOO0O, this.src, this.dst, this.paint);
            if (z) {
                this.offscreenLayer.eyd3OXAZgV();
            }
            canvas.restore();
        }
    }

    public final Bitmap OooOO0O() {
        Bitmap bitmap;
        C3217BsUTWEAMAI bsUTWEAMAI = this.imageAnimation;
        if (bsUTWEAMAI != null && (bitmap = (Bitmap) bsUTWEAMAI.R7N8DF4OVS()) != null) {
            return bitmap;
        }
        Bitmap OooO0o0 = this.Wja3o2vx62.OooO0o0(this.eyd3OXAZgV.OooO0o0());
        if (OooO0o0 != null) {
            return OooO0o0;
        }
        C3189OooOOO0 oooOOO0 = this.lottieImageAsset;
        if (oooOOO0 != null) {
            return oooOOO0.Wja3o2vx62();
        }
        return null;
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        C3236SJowARcXwM sJowARcXwM;
        C3236SJowARcXwM sJowARcXwM2;
        C3236SJowARcXwM sJowARcXwM3;
        C3236SJowARcXwM sJowARcXwM4;
        C3236SJowARcXwM sJowARcXwM5;
        super.eyd3OXAZgV(obj, eyd3oxazgv);
        if (obj == C3191OooOOOo.OooOo0o) {
            if (eyd3oxazgv == null) {
                this.colorFilterAnimation = null;
            } else {
                this.colorFilterAnimation = new C3232OooOOO((Object) null, eyd3oxazgv);
            }
        } else if (obj == C3191OooOOOo.OooOoO) {
            if (eyd3oxazgv == null) {
                this.imageAnimation = null;
            } else {
                this.imageAnimation = new C3232OooOOO((Object) null, eyd3oxazgv);
            }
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
