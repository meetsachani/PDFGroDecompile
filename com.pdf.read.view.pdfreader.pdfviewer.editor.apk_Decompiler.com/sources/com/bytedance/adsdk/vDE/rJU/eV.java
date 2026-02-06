package com.bytedance.adsdk.vDE.rJU;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.vDE.Bm;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class eV {
    private static final PointF Is = new PointF();

    public static boolean Eq(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static int Is(int i, int i2, float f) {
        return (int) ((f * ((float) (i2 - i))) + ((float) i));
    }

    private static int vDE(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static PointF Is(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void Is(Bm bm, Path path) {
        path.reset();
        PointF Is2 = bm.Is();
        path.moveTo(Is2.x, Is2.y);
        Is.set(Is2.x, Is2.y);
        for (int i = 0; i < bm.Eq().size(); i++) {
            Is is = bm.Eq().get(i);
            PointF Is3 = is.Is();
            PointF vDE = is.vDE();
            PointF Eq = is.Eq();
            PointF pointF = Is;
            if (!Is3.equals(pointF) || !vDE.equals(Eq)) {
                path.cubicTo(Is3.x, Is3.y, vDE.x, vDE.y, Eq.x, Eq.y);
            } else {
                path.lineTo(Eq.x, Eq.y);
            }
            pointF.set(Eq.x, Eq.y);
        }
        if (bm.vDE()) {
            path.close();
        }
    }

    public static float vDE(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static float Is(float f, float f2, float f3) {
        return C2371HISPj7KHQ7.Wja3o2vx62(f2, f, f3, f);
    }

    public static int Is(float f, float f2) {
        return Is((int) f, (int) f2);
    }

    private static int Is(int i, int i2) {
        return i - (i2 * vDE(i, i2));
    }

    public static int Is(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }
}
