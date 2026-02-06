package oOOO0O0O.o00ooO00;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo00O.OooO0OO;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0O.C3256HISPj7KHQ7;
import oOOO0O0O.o00oo0o0.C3296OooO0Oo;

/* renamed from: oOOO0O0O.o00ooO00.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C3321OyIbF7L6XB {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final PointF pathFromDataCurrentPoint = new PointF();

    public static void BsUTWEAMAI(C3296OooO0Oo oooO0Oo, Path path) {
        path.reset();
        PointF Wja3o2vx62 = oooO0Oo.Wja3o2vx62();
        path.moveTo(Wja3o2vx62.x, Wja3o2vx62.y);
        pathFromDataCurrentPoint.set(Wja3o2vx62.x, Wja3o2vx62.y);
        for (int i = 0; i < oooO0Oo.HISPj7KHQ7().size(); i++) {
            C3256HISPj7KHQ7 hISPj7KHQ7 = (C3256HISPj7KHQ7) oooO0Oo.HISPj7KHQ7().get(i);
            PointF HISPj7KHQ72 = hISPj7KHQ7.HISPj7KHQ7();
            PointF Wja3o2vx622 = hISPj7KHQ7.Wja3o2vx62();
            PointF eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
            PointF pointF = pathFromDataCurrentPoint;
            if (!HISPj7KHQ72.equals(pointF) || !Wja3o2vx622.equals(eyd3OXAZgV)) {
                path.cubicTo(HISPj7KHQ72.x, HISPj7KHQ72.y, Wja3o2vx622.x, Wja3o2vx622.y, eyd3OXAZgV.x, eyd3OXAZgV.y);
            } else {
                path.lineTo(eyd3OXAZgV.x, eyd3OXAZgV.y);
            }
            pointF.set(eyd3OXAZgV.x, eyd3OXAZgV.y);
        }
        if (oooO0Oo.DxDJysLV5r()) {
            path.close();
        }
    }

    public static int DxDJysLV5r(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!((i ^ i2) >= 0) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static PointF HISPj7KHQ7(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float R7N8DF4OVS(float f, float f2, float f3) {
        return C2371HISPj7KHQ7.Wja3o2vx62(f2, f, f3, f);
    }

    public static float Wja3o2vx62(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void cWbN6pumKk(C3254BsUTWEAMAI bsUTWEAMAI, int i, ArrayList arrayList, C3254BsUTWEAMAI bsUTWEAMAI2, OooO0OO oooO0OO) {
        if (bsUTWEAMAI.Wja3o2vx62(i, oooO0OO.getName())) {
            arrayList.add(bsUTWEAMAI2.HISPj7KHQ7(oooO0OO.getName()).cWbN6pumKk(oooO0OO));
        }
    }

    public static int eyd3OXAZgV(int i) {
        return Math.max(0, Math.min(255, i));
    }
}
