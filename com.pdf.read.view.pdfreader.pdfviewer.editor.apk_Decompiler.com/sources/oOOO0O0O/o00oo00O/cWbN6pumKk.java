package oOOO0O0O.o00oo00O;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.Wja3o2vx62;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3302Wja3o2vx62;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

public final class cWbN6pumKk implements OooO0o, C3219HISPj7KHQ7, OooO0OO {
    private static final float ELLIPSE_CONTROL_POINT_PERCENTAGE = 0.55228f;
    private final C3302Wja3o2vx62 circleShape;
    private boolean isPathValid;
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final Path path = new Path();
    private final C3217BsUTWEAMAI positionAnimation;
    private final C3217BsUTWEAMAI sizeAnimation;
    private final C3253eyd3OXAZgV trimPaths = new C3253eyd3OXAZgV();

    public cWbN6pumKk(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, C3302Wja3o2vx62 wja3o2vx622) {
        this.name = wja3o2vx622.Wja3o2vx62();
        this.lottieDrawable = wja3o2vx62;
        C3217BsUTWEAMAI eyd3OXAZgV = wja3o2vx622.DxDJysLV5r().eyd3OXAZgV();
        this.sizeAnimation = eyd3OXAZgV;
        C3217BsUTWEAMAI eyd3OXAZgV2 = wja3o2vx622.eyd3OXAZgV().eyd3OXAZgV();
        this.positionAnimation = eyd3OXAZgV2;
        this.circleShape = wja3o2vx622;
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV2);
        eyd3OXAZgV.HISPj7KHQ7(this);
        eyd3OXAZgV2.HISPj7KHQ7(this);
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
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void eyd3OXAZgV(Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        if (obj == C3191OooOOOo.R7N8DF4OVS) {
            this.sizeAnimation.OooO0OO(eyd3oxazgv);
        } else if (obj == C3191OooOOOo.OyIbF7L6XB) {
            this.positionAnimation.OooO0OO(eyd3oxazgv);
        }
    }

    public final String getName() {
        return this.name;
    }

    public final Path getPath() {
        if (this.isPathValid) {
            return this.path;
        }
        this.path.reset();
        if (this.circleShape.BsUTWEAMAI()) {
            this.isPathValid = true;
            return this.path;
        }
        PointF pointF = (PointF) this.sizeAnimation.R7N8DF4OVS();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * ELLIPSE_CONTROL_POINT_PERCENTAGE;
        float f4 = ELLIPSE_CONTROL_POINT_PERCENTAGE * f2;
        this.path.reset();
        if (this.circleShape.R7N8DF4OVS()) {
            float f5 = -f2;
            this.path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            float f10 = f5;
            this.path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f11 = f3 + 0.0f;
            this.path.cubicTo(f11, f2, f, f9, f, 0.0f);
            this.path.cubicTo(f, f8, f11, f10, 0.0f, f10);
        } else {
            float f12 = -f2;
            this.path.moveTo(0.0f, f12);
            float f13 = f3 + 0.0f;
            float f14 = 0.0f - f4;
            this.path.cubicTo(f13, f12, f, f14, f, 0.0f);
            float f15 = f4 + 0.0f;
            this.path.cubicTo(f, f15, f13, f2, 0.0f, f2);
            float f16 = 0.0f - f3;
            float f17 = -f;
            this.path.cubicTo(f16, f2, f17, f15, f17, 0.0f);
            float f18 = f12;
            this.path.cubicTo(f17, f14, f16, f18, 0.0f, f18);
        }
        PointF pointF2 = (PointF) this.positionAnimation.R7N8DF4OVS();
        this.path.offset(pointF2.x, pointF2.y);
        this.path.close();
        this.trimPaths.Wja3o2vx62(this.path);
        this.isPathValid = true;
        return this.path;
    }
}
