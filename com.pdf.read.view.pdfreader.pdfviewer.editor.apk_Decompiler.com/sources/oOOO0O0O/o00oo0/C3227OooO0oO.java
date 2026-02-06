package oOOO0O0O.o00oo0;

import android.graphics.PointF;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0.OooO0oO  reason: case insensitive filesystem */
public final class C3227OooO0oO extends C3223OooO0OO {
    private final PointF point = new PointF();

    public C3227OooO0oO(List list) {
        super(list);
    }

    /* renamed from: OooO0o0 */
    public final PointF SJowARcXwM(C3312HISPj7KHQ7 hISPj7KHQ7, float f, float f2, float f3) {
        Object obj;
        Object obj2 = hISPj7KHQ7.HISPj7KHQ7;
        if (obj2 == null || (obj = hISPj7KHQ7.Wja3o2vx62) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        C3314eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        if (eyd3oxazgv != null) {
            PointF pointF3 = (PointF) eyd3oxazgv.Wja3o2vx62(hISPj7KHQ7.R7N8DF4OVS, hISPj7KHQ7.cWbN6pumKk.floatValue(), pointF, pointF2, f, BsUTWEAMAI(), this.Wja3o2vx62);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.point;
        float f4 = pointF.x;
        float Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(pointF2.x, f4, f2, f4);
        float f5 = pointF.y;
        pointF4.set(Wja3o2vx62, C2371HISPj7KHQ7.Wja3o2vx62(pointF2.y, f5, f3, f5));
        return this.point;
    }

    public final Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        return SJowARcXwM(hISPj7KHQ7, f, f, f);
    }
}
