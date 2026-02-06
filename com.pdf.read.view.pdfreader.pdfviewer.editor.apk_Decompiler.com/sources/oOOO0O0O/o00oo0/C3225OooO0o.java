package oOOO0O0O.o00oo0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0.OooO0o  reason: case insensitive filesystem */
public final class C3225OooO0o extends C3223OooO0OO {
    private final PathMeasure pathMeasure = new PathMeasure();
    private C3226OooO0o0 pathMeasureKeyframe;
    private final PointF point = new PointF();
    private final float[] pos = new float[2];
    private final float[] tangent = new float[2];

    public C3225OooO0o(List list) {
        super(list);
    }

    public final Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        C3226OooO0o0 oooO0o0 = (C3226OooO0o0) hISPj7KHQ7;
        Path OyIbF7L6XB = oooO0o0.OyIbF7L6XB();
        C3314eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        if (!(eyd3oxazgv == null || hISPj7KHQ7.cWbN6pumKk == null)) {
            float BsUTWEAMAI = BsUTWEAMAI();
            float f2 = this.Wja3o2vx62;
            PointF pointF = (PointF) eyd3oxazgv.Wja3o2vx62(oooO0o0.R7N8DF4OVS, oooO0o0.cWbN6pumKk.floatValue(), (PointF) oooO0o0.HISPj7KHQ7, (PointF) oooO0o0.Wja3o2vx62, BsUTWEAMAI, f, f2);
            if (pointF != null) {
                return pointF;
            }
        }
        if (OyIbF7L6XB == null) {
            return (PointF) hISPj7KHQ7.HISPj7KHQ7;
        }
        if (this.pathMeasureKeyframe != oooO0o0) {
            this.pathMeasure.setPath(OyIbF7L6XB, false);
            this.pathMeasureKeyframe = oooO0o0;
        }
        float length = this.pathMeasure.getLength();
        float f3 = f * length;
        this.pathMeasure.getPosTan(f3, this.pos, this.tangent);
        PointF pointF2 = this.point;
        float[] fArr = this.pos;
        pointF2.set(fArr[0], fArr[1]);
        if (f3 < 0.0f) {
            PointF pointF3 = this.point;
            float[] fArr2 = this.tangent;
            pointF3.offset(fArr2[0] * f3, fArr2[1] * f3);
        } else if (f3 > length) {
            PointF pointF4 = this.point;
            float[] fArr3 = this.tangent;
            float f4 = f3 - length;
            pointF4.offset(fArr3[0] * f4, fArr3[1] * f4);
        }
        return this.point;
    }
}
