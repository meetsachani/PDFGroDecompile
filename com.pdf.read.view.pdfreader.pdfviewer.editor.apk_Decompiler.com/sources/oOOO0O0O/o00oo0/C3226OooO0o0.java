package oOOO0O0O.o00oo0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

/* renamed from: oOOO0O0O.o00oo0.OooO0o0  reason: case insensitive filesystem */
public final class C3226OooO0o0 extends C3312HISPj7KHQ7 {
    private Path path;
    private final C3312HISPj7KHQ7 pointKeyFrame;

    public C3226OooO0o0(C3203cWbN6pumKk cwbn6pumkk, C3312HISPj7KHQ7 hISPj7KHQ7) {
        super(cwbn6pumkk, (PointF) hISPj7KHQ7.HISPj7KHQ7, (PointF) hISPj7KHQ7.Wja3o2vx62, hISPj7KHQ7.eyd3OXAZgV, hISPj7KHQ7.DxDJysLV5r, hISPj7KHQ7.BsUTWEAMAI, hISPj7KHQ7.R7N8DF4OVS, hISPj7KHQ7.cWbN6pumKk);
        this.pointKeyFrame = hISPj7KHQ7;
        SJowARcXwM();
    }

    public final Path OyIbF7L6XB() {
        return this.path;
    }

    public final void SJowARcXwM() {
        Object obj;
        Object obj2 = this.Wja3o2vx62;
        Object obj3 = this.HISPj7KHQ7;
        boolean z = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 != null && (obj = this.Wja3o2vx62) != null && !z) {
            PointF pointF = (PointF) obj3;
            PointF pointF2 = (PointF) obj;
            C3312HISPj7KHQ7 hISPj7KHQ7 = this.pointKeyFrame;
            PointF pointF3 = hISPj7KHQ7.SJowARcXwM;
            PointF pointF4 = hISPj7KHQ7.OyIbF7L6XB;
            Matrix matrix = C3320OooO0OO.HISPj7KHQ7;
            Path path2 = new Path();
            path2.moveTo(pointF.x, pointF.y);
            if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
                path2.lineTo(pointF2.x, pointF2.y);
            } else {
                float f = pointF.x;
                float f2 = pointF2.x;
                float f3 = pointF2.y;
                path2.cubicTo(pointF3.x + f, pointF.y + pointF3.y, f2 + pointF4.x, f3 + pointF4.y, f2, f3);
            }
            this.path = path2;
        }
    }
}
