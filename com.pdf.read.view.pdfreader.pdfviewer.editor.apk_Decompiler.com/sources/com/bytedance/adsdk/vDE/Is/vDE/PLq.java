package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class PLq extends bTR<PointF> {
    private final PointF EM = new PointF();

    public PLq(List<Is<PointF>> list) {
        super(list);
    }

    /* renamed from: vDE */
    public PointF Is(Is<PointF> is, float f) {
        return Is(is, f, f, f);
    }

    /* renamed from: vDE */
    public PointF Is(Is<PointF> is, float f, float f2, float f3) {
        T t;
        T t2 = is.Is;
        if (t2 == null || (t = is.vDE) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t2;
        PointF pointF2 = (PointF) t;
        if (this.Eq == null) {
            PointF pointF3 = this.EM;
            float f4 = pointF.x;
            float Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(pointF2.x, f4, f2, f4);
            float f5 = pointF.y;
            pointF3.set(Wja3o2vx62, C2371HISPj7KHQ7.Wja3o2vx62(pointF2.y, f5, f3, f5));
            return this.EM;
        }
        is.bTR.getClass();
        EM();
        Da();
        throw null;
    }
}
