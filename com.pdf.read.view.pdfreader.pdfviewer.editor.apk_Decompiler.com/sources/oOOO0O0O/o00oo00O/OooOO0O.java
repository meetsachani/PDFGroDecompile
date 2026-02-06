package oOOO0O0O.o00oo00O;

import android.graphics.PointF;
import com.airbnb.lottie.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3217BsUTWEAMAI;
import oOOO0O0O.o00oo0.C3219HISPj7KHQ7;
import oOOO0O0O.o00oo0O.C3256HISPj7KHQ7;
import oOOO0O0O.o00oo0o.C3292eyd3OXAZgV;
import oOOO0O0O.o00oo0o0.C3296OooO0Oo;
import oOOO0O0O.o00oo0o0.OooO0OO;

public final class OooOO0O implements C3219HISPj7KHQ7, C3245DxDJysLV5r {
    private static final float ROUNDED_CORNER_MAGIC_NUMBER = 0.5519f;
    private final Wja3o2vx62 lottieDrawable;
    private final String name;
    private final C3217BsUTWEAMAI roundedCorners;
    private C3296OooO0Oo shapeData;

    public OooOO0O(Wja3o2vx62 wja3o2vx62, C3292eyd3OXAZgV eyd3oxazgv, OooO0OO oooO0OO) {
        this.lottieDrawable = wja3o2vx62;
        this.name = oooO0OO.eyd3OXAZgV();
        C3217BsUTWEAMAI eyd3OXAZgV = oooO0OO.Wja3o2vx62().eyd3OXAZgV();
        this.roundedCorners = eyd3OXAZgV;
        eyd3oxazgv.SJowARcXwM(eyd3OXAZgV);
        eyd3OXAZgV.HISPj7KHQ7(this);
    }

    public static int DxDJysLV5r(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    public final void HISPj7KHQ7() {
        this.lottieDrawable.invalidateSelf();
    }

    public final C3217BsUTWEAMAI R7N8DF4OVS() {
        return this.roundedCorners;
    }

    public final C3296OooO0Oo SJowARcXwM(C3296OooO0Oo oooO0Oo) {
        List list;
        List HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7();
        if (HISPj7KHQ7.size() <= 2) {
            return oooO0Oo;
        }
        float floatValue = ((Float) this.roundedCorners.R7N8DF4OVS()).floatValue();
        if (floatValue == 0.0f) {
            return oooO0Oo;
        }
        List HISPj7KHQ72 = oooO0Oo.HISPj7KHQ7();
        boolean DxDJysLV5r = oooO0Oo.DxDJysLV5r();
        boolean z = true;
        int size = HISPj7KHQ72.size() - 1;
        int i = 0;
        while (size >= 0) {
            C3256HISPj7KHQ7 hISPj7KHQ7 = (C3256HISPj7KHQ7) HISPj7KHQ72.get(size);
            C3256HISPj7KHQ7 hISPj7KHQ72 = (C3256HISPj7KHQ7) HISPj7KHQ72.get(DxDJysLV5r(size - 1, HISPj7KHQ72.size()));
            PointF eyd3OXAZgV = (size != 0 || DxDJysLV5r) ? hISPj7KHQ72.eyd3OXAZgV() : oooO0Oo.Wja3o2vx62();
            i = (!((size != 0 || DxDJysLV5r) ? hISPj7KHQ72.Wja3o2vx62() : eyd3OXAZgV).equals(eyd3OXAZgV) || !hISPj7KHQ7.HISPj7KHQ7().equals(eyd3OXAZgV) || (!oooO0Oo.DxDJysLV5r() && (size == 0 || size == HISPj7KHQ72.size() - 1))) ? i + 1 : i + 2;
            size--;
        }
        C3296OooO0Oo oooO0Oo2 = this.shapeData;
        if (oooO0Oo2 == null || oooO0Oo2.HISPj7KHQ7().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new C3256HISPj7KHQ7());
            }
            this.shapeData = new C3296OooO0Oo(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.shapeData.BsUTWEAMAI(DxDJysLV5r);
        C3296OooO0Oo oooO0Oo3 = this.shapeData;
        oooO0Oo3.R7N8DF4OVS(oooO0Oo.Wja3o2vx62().x, oooO0Oo.Wja3o2vx62().y);
        List HISPj7KHQ73 = oooO0Oo3.HISPj7KHQ7();
        boolean DxDJysLV5r2 = oooO0Oo.DxDJysLV5r();
        int i3 = 0;
        int i4 = 0;
        while (i3 < HISPj7KHQ7.size()) {
            C3256HISPj7KHQ7 hISPj7KHQ73 = (C3256HISPj7KHQ7) HISPj7KHQ7.get(i3);
            C3256HISPj7KHQ7 hISPj7KHQ74 = (C3256HISPj7KHQ7) HISPj7KHQ7.get(DxDJysLV5r(i3 - 1, HISPj7KHQ7.size()));
            C3256HISPj7KHQ7 hISPj7KHQ75 = (C3256HISPj7KHQ7) HISPj7KHQ7.get(DxDJysLV5r(i3 - 2, HISPj7KHQ7.size()));
            PointF eyd3OXAZgV2 = (i3 != 0 || DxDJysLV5r2) ? hISPj7KHQ74.eyd3OXAZgV() : oooO0Oo.Wja3o2vx62();
            PointF Wja3o2vx62 = (i3 != 0 || DxDJysLV5r2) ? hISPj7KHQ74.Wja3o2vx62() : eyd3OXAZgV2;
            PointF HISPj7KHQ74 = hISPj7KHQ73.HISPj7KHQ7();
            PointF eyd3OXAZgV3 = hISPj7KHQ75.eyd3OXAZgV();
            PointF eyd3OXAZgV4 = hISPj7KHQ73.eyd3OXAZgV();
            boolean z2 = (oooO0Oo.DxDJysLV5r() || !(i3 == 0 || i3 == HISPj7KHQ7.size() + -1)) ? false : z;
            if (!Wja3o2vx62.equals(eyd3OXAZgV2) || !HISPj7KHQ74.equals(eyd3OXAZgV2) || z2) {
                list = HISPj7KHQ7;
                C3256HISPj7KHQ7 hISPj7KHQ76 = (C3256HISPj7KHQ7) HISPj7KHQ73.get(DxDJysLV5r(i4 - 1, HISPj7KHQ73.size()));
                hISPj7KHQ76.BsUTWEAMAI(hISPj7KHQ74.Wja3o2vx62().x, hISPj7KHQ74.Wja3o2vx62().y);
                hISPj7KHQ76.R7N8DF4OVS(hISPj7KHQ74.eyd3OXAZgV().x, hISPj7KHQ74.eyd3OXAZgV().y);
                ((C3256HISPj7KHQ7) HISPj7KHQ73.get(i4)).DxDJysLV5r(hISPj7KHQ73.HISPj7KHQ7().x, hISPj7KHQ73.HISPj7KHQ7().y);
                i4++;
            } else {
                float f = eyd3OXAZgV2.x;
                float f2 = f - eyd3OXAZgV3.x;
                float f3 = eyd3OXAZgV2.y;
                float f4 = eyd3OXAZgV4.x - f;
                PointF pointF = eyd3OXAZgV4;
                float min = Math.min(floatValue / ((float) Math.hypot((double) f2, (double) (f3 - eyd3OXAZgV3.y))), 0.5f);
                float min2 = Math.min(floatValue / ((float) Math.hypot((double) f4, (double) (eyd3OXAZgV4.y - f3))), 0.5f);
                float f5 = eyd3OXAZgV2.x;
                float Wja3o2vx622 = C2371HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV3.x, f5, min, f5);
                float f6 = eyd3OXAZgV2.y;
                float Wja3o2vx623 = C2371HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV3.y, f6, min, f6);
                PointF pointF2 = pointF;
                float Wja3o2vx624 = C2371HISPj7KHQ7.Wja3o2vx62(pointF2.x, f5, min2, f5);
                float Wja3o2vx625 = C2371HISPj7KHQ7.Wja3o2vx62(pointF2.y, f6, min2, f6);
                float f7 = Wja3o2vx622 - ((Wja3o2vx622 - f5) * ROUNDED_CORNER_MAGIC_NUMBER);
                float f8 = Wja3o2vx623 - ((Wja3o2vx623 - f6) * ROUNDED_CORNER_MAGIC_NUMBER);
                float f9 = Wja3o2vx624 - ((Wja3o2vx624 - f5) * ROUNDED_CORNER_MAGIC_NUMBER);
                float f10 = Wja3o2vx625 - ((Wja3o2vx625 - f6) * ROUNDED_CORNER_MAGIC_NUMBER);
                list = HISPj7KHQ7;
                C3256HISPj7KHQ7 hISPj7KHQ77 = (C3256HISPj7KHQ7) HISPj7KHQ73.get(DxDJysLV5r(i4 - 1, HISPj7KHQ73.size()));
                C3256HISPj7KHQ7 hISPj7KHQ78 = (C3256HISPj7KHQ7) HISPj7KHQ73.get(i4);
                hISPj7KHQ77.BsUTWEAMAI(Wja3o2vx622, Wja3o2vx623);
                hISPj7KHQ77.R7N8DF4OVS(Wja3o2vx622, Wja3o2vx623);
                if (i3 == 0) {
                    oooO0Oo3.R7N8DF4OVS(Wja3o2vx622, Wja3o2vx623);
                }
                hISPj7KHQ78.DxDJysLV5r(f7, f8);
                hISPj7KHQ78.BsUTWEAMAI(f9, f10);
                hISPj7KHQ78.R7N8DF4OVS(Wja3o2vx624, Wja3o2vx625);
                ((C3256HISPj7KHQ7) HISPj7KHQ73.get(i4 + 1)).DxDJysLV5r(Wja3o2vx624, Wja3o2vx625);
                i4 += 2;
            }
            i3++;
            HISPj7KHQ7 = list;
            z = true;
        }
        return oooO0Oo3;
    }

    public final void Wja3o2vx62(List list, List list2) {
    }

    public final void eyd3OXAZgV(C3219HISPj7KHQ7 hISPj7KHQ7) {
        this.roundedCorners.HISPj7KHQ7(hISPj7KHQ7);
    }
}
