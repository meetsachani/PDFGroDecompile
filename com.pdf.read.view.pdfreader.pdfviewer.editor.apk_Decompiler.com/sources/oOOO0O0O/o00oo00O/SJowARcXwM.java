package oOOO0O0O.o00oo00O;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3232OooOOO;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0.C3235R7N8DF4OVS;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3297OooO0o0;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;

public final class SJowARcXwM implements R7N8DF4OVS, C3219HISPj7KHQ7, OooO0OO {
    public float HISPj7KHQ7;
    private C3217BsUTWEAMAI blurAnimation;
    private final C3217BsUTWEAMAI colorAnimation;
    private C3217BsUTWEAMAI colorFilterAnimation;
    private final boolean hidden;
    private final C3292eyd3OXAZgV layer;
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final C3217BsUTWEAMAI opacityAnimation;
    private final Paint paint = new Paint(1);
    private final Path path;
    private final List<OooO0o> paths = new ArrayList();

    public SJowARcXwM(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, C3297OooO0o0 oooO0o0) {
        Path path2 = new Path();
        this.path = path2;
        this.layer = eyd3oxazgv;
        this.name = oooO0o0.DxDJysLV5r();
        this.hidden = oooO0o0.R7N8DF4OVS();
        this.lottieDrawable = wja3o2vx62;
        if (eyd3oxazgv.OooO0OO() != null) {
            C3234OyIbF7L6XB OooOOoo = eyd3oxazgv.OooO0OO().HISPj7KHQ7.eyd3OXAZgV();
            this.blurAnimation = OooOOoo;
            OooOOoo.HISPj7KHQ7(this);
            eyd3oxazgv.SJowARcXwM(this.blurAnimation);
        }
        if (oooO0o0.Wja3o2vx62() == null || oooO0o0.BsUTWEAMAI() == null) {
            this.colorAnimation = null;
            this.opacityAnimation = null;
            return;
        }
        path2.setFillType(oooO0o0.eyd3OXAZgV());
        C3217BsUTWEAMAI eyd3OXAZgV = oooO0o0.Wja3o2vx62().eyd3OXAZgV();
        this.colorAnimation = eyd3OXAZgV;
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        C3217BsUTWEAMAI eyd3OXAZgV2 = oooO0o0.BsUTWEAMAI().eyd3OXAZgV();
        this.opacityAnimation = eyd3OXAZgV2;
        eyd3OXAZgV2.HISPj7KHQ7(this);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV2);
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

    public final void Wja3o2vx62(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            C3245DxDJysLV5r dxDJysLV5r = (C3245DxDJysLV5r) list2.get(i);
            if (dxDJysLV5r instanceof OooO0o) {
                this.paths.add((OooO0o) dxDJysLV5r);
            }
        }
    }

    public final void cWbN6pumKk(Canvas canvas, Matrix matrix, int i, C3324Wja3o2vx62 wja3o2vx62) {
        BlurMaskFilter blurMaskFilter;
        if (!this.hidden) {
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.HISPj7KHQ7("FillContent#draw");
            }
            C3235R7N8DF4OVS r7n8df4ovs = (C3235R7N8DF4OVS) this.colorAnimation;
            int OooO0o0 = r7n8df4ovs.OooO0o0(r7n8df4ovs.Wja3o2vx62(), r7n8df4ovs.DxDJysLV5r());
            float intValue = ((float) ((Integer) this.opacityAnimation.R7N8DF4OVS()).intValue()) / 100.0f;
            this.paint.setColor((C3321OyIbF7L6XB.eyd3OXAZgV((int) (((float) i) * intValue)) << 24) | (OooO0o0 & 16777215));
            C3217BsUTWEAMAI bsUTWEAMAI = this.colorFilterAnimation;
            if (bsUTWEAMAI != null) {
                this.paint.setColorFilter((ColorFilter) bsUTWEAMAI.R7N8DF4OVS());
            }
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.blurAnimation;
            if (bsUTWEAMAI2 != null) {
                float floatValue = ((Float) bsUTWEAMAI2.R7N8DF4OVS()).floatValue();
                if (floatValue == 0.0f) {
                    this.paint.setMaskFilter((MaskFilter) null);
                } else if (floatValue != this.HISPj7KHQ7) {
                    C3292eyd3OXAZgV eyd3oxazgv = this.layer;
                    if (eyd3oxazgv.BsUTWEAMAI == floatValue) {
                        blurMaskFilter = eyd3oxazgv.R7N8DF4OVS;
                    } else {
                        BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                        eyd3oxazgv.R7N8DF4OVS = blurMaskFilter2;
                        eyd3oxazgv.BsUTWEAMAI = floatValue;
                        blurMaskFilter = blurMaskFilter2;
                    }
                    this.paint.setMaskFilter(blurMaskFilter);
                }
                this.HISPj7KHQ7 = floatValue;
            }
            if (wja3o2vx62 != null) {
                wja3o2vx62.eyd3OXAZgV((int) (intValue * 255.0f), this.paint);
            } else {
                this.paint.clearShadowLayer();
            }
            this.path.reset();
            for (int i2 = 0; i2 < this.paths.size(); i2++) {
                this.path.addPath(this.paths.get(i2).getPath(), matrix);
            }
            canvas.drawPath(this.path, this.paint);
            if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
                C3204eyd3OXAZgV.Wja3o2vx62("FillContent#draw");
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        PointF pointF = C3191OooOOOo.HISPj7KHQ7;
        if (obj == 1) {
            this.colorAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == 4) {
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
        } else if (obj == C3191OooOOOo.BsUTWEAMAI) {
            C3217BsUTWEAMAI bsUTWEAMAI2 = this.blurAnimation;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI2.OooO0OO(eyd3oxazgv);
                return;
            }
            C3232OooOOO oooOOO2 = new C3232OooOOO((Object) null, eyd3oxazgv);
            this.blurAnimation = oooOOO2;
            oooOOO2.HISPj7KHQ7(this);
            this.layer.SJowARcXwM(this.blurAnimation);
        }
    }

    public final String getName() {
        return this.name;
    }
}
