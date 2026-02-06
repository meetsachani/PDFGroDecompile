package oOOO0O0O.o00oo00O;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.OooO00o;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

public final class OooO implements C3219HISPj7KHQ7, OooO0OO, OooO0o {
    private final C3217BsUTWEAMAI cornerRadiusAnimation;
    private final boolean hidden;
    private boolean isPathValid;
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final Path path = new Path();
    private final C3217BsUTWEAMAI positionAnimation;
    private final RectF rect = new RectF();
    private C3217BsUTWEAMAI roundedCornersAnimation = null;
    private final C3217BsUTWEAMAI sizeAnimation;
    private final C3253eyd3OXAZgV trimPaths = new C3253eyd3OXAZgV();

    public OooO(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, OooO00o oooO00o) {
        this.name = oooO00o.eyd3OXAZgV();
        this.hidden = oooO00o.R7N8DF4OVS();
        this.lottieDrawable = wja3o2vx62;
        C3217BsUTWEAMAI eyd3OXAZgV = oooO00o.DxDJysLV5r().eyd3OXAZgV();
        this.positionAnimation = eyd3OXAZgV;
        C3217BsUTWEAMAI eyd3OXAZgV2 = oooO00o.BsUTWEAMAI().eyd3OXAZgV();
        this.sizeAnimation = eyd3OXAZgV2;
        C3234OyIbF7L6XB OooOOoo = oooO00o.Wja3o2vx62().eyd3OXAZgV();
        this.cornerRadiusAnimation = OooOOoo;
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV2);
        eyd3oxazgv.SJowARcXwM(OooOOoo);
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3OXAZgV2.HISPj7KHQ7(this);
        OooOOoo.HISPj7KHQ7(this);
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
                        i++;
                    }
                }
                if (dxDJysLV5r instanceof OooOO0O) {
                    this.roundedCornersAnimation = ((OooOO0O) dxDJysLV5r).R7N8DF4OVS();
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        if (obj == C3191OooOOOo.cWbN6pumKk) {
            this.sizeAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OyIbF7L6XB) {
            this.positionAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.SJowARcXwM) {
            this.cornerRadiusAnimation.OooO0OO(eyd3oxazgv);
        }
    }

    public final String getName() {
        return this.name;
    }

    public final Path getPath() {
        C3217BsUTWEAMAI bsUTWEAMAI;
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        if (this.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        PointF pointF = (PointF) this.sizeAnimation.R7N8DF4OVS();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        C3217BsUTWEAMAI bsUTWEAMAI2 = this.cornerRadiusAnimation;
        float OooO0o0 = bsUTWEAMAI2 == null ? 0.0f : ((C3234OyIbF7L6XB) bsUTWEAMAI2).OooO0o0();
        if (OooO0o0 == 0.0f && (bsUTWEAMAI = this.roundedCornersAnimation) != null) {
            OooO0o0 = Math.min(((Float) bsUTWEAMAI.R7N8DF4OVS()).floatValue(), Math.min(f, f2));
        }
        float min = Math.min(f, f2);
        if (OooO0o0 > min) {
            OooO0o0 = min;
        }
        PointF pointF2 = (PointF) this.positionAnimation.R7N8DF4OVS();
        this.path.moveTo(pointF2.x + f, (pointF2.y - f2) + OooO0o0);
        this.path.lineTo(pointF2.x + f, (pointF2.y + f2) - OooO0o0);
        int i = (OooO0o0 > 0.0f ? 1 : (OooO0o0 == 0.0f ? 0 : -1));
        if (i > 0) {
            RectF rectF = this.rect;
            float f3 = pointF2.x;
            float f4 = OooO0o0 * 2.0f;
            float f5 = pointF2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.path.arcTo(this.rect, 0.0f, 90.0f, false);
        }
        this.path.lineTo((pointF2.x - f) + OooO0o0, pointF2.y + f2);
        if (i > 0) {
            RectF rectF2 = this.rect;
            float f6 = pointF2.x;
            float f7 = pointF2.y;
            float f8 = OooO0o0 * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.path.arcTo(this.rect, 90.0f, 90.0f, false);
        }
        this.path.lineTo(pointF2.x - f, (pointF2.y - f2) + OooO0o0);
        if (i > 0) {
            RectF rectF3 = this.rect;
            float f9 = pointF2.x;
            float f10 = pointF2.y;
            float f11 = OooO0o0 * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.path.arcTo(this.rect, 180.0f, 90.0f, false);
        }
        this.path.lineTo((pointF2.x + f) - OooO0o0, pointF2.y - f2);
        if (i > 0) {
            RectF rectF4 = this.rect;
            float f12 = pointF2.x;
            float f13 = OooO0o0 * 2.0f;
            float f14 = pointF2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.path.arcTo(this.rect, 270.0f, 90.0f, false);
        }
        this.path.close();
        this.trimPaths.Wja3o2vx62(this.path);
        this.isPathValid = true;
        return this.path;
    }
}
