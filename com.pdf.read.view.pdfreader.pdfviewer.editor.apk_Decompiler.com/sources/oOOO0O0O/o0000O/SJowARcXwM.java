package oOOO0O0O.o0000O;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class SJowARcXwM {
    private static final int AssumePointerMoveStoppedMilliseconds = 40;
    private static final float DefaultWeight = 1.0f;
    private static final int HistorySize = 20;
    private static final int HorizonMilliseconds = 100;
    private static final int MinSampleSize = 3;

    public static final void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "<this>");
        C8255OooO0o0.OooOOO0(oooO0oO, NotificationCompat.CATEGORY_EVENT);
        List eyd3OXAZgV = oooO0oO.eyd3OXAZgV();
        int size = eyd3OXAZgV.size();
        for (int i = 0; i < size; i++) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) eyd3OXAZgV.get(i);
            cwbn6pumkk.HISPj7KHQ7(dxDJysLV5r.Wja3o2vx62(), dxDJysLV5r.HISPj7KHQ7());
        }
        cwbn6pumkk.HISPj7KHQ7(oooO0oO.OooO0O0(), oooO0oO.BsUTWEAMAI());
    }

    public static final DxDJysLV5r Wja3o2vx62(ArrayList arrayList, ArrayList arrayList2) {
        float f;
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalArgumentException("x and y must be the same length");
        } else if (!arrayList.isEmpty()) {
            int i = 2;
            if (2 >= arrayList.size()) {
                i = arrayList.size() - 1;
            }
            ArrayList arrayList5 = new ArrayList(3);
            for (int i2 = 0; i2 < 3; i2++) {
                arrayList5.add(Float.valueOf(0.0f));
            }
            int size = arrayList.size();
            int i3 = i + 1;
            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(i3, size);
            int i4 = 0;
            while (true) {
                f = 1.0f;
                if (i4 >= size) {
                    break;
                }
                wja3o2vx62.eyd3OXAZgV(1.0f, 0, i4);
                for (int i5 = 1; i5 < i3; i5++) {
                    wja3o2vx62.eyd3OXAZgV(((Number) arrayList3.get(i4)).floatValue() * wja3o2vx62.HISPj7KHQ7(i5 - 1, i4), i5, i4);
                }
                i4++;
            }
            Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(i3, size);
            Wja3o2vx62 wja3o2vx623 = new Wja3o2vx62(i3, i3);
            int i6 = 0;
            while (i6 < i3) {
                for (int i7 = 0; i7 < size; i7++) {
                    wja3o2vx622.eyd3OXAZgV(wja3o2vx62.HISPj7KHQ7(i6, i7), i6, i7);
                }
                for (int i8 = 0; i8 < i6; i8++) {
                    float eyd3OXAZgV = wja3o2vx622.Wja3o2vx62(i6).eyd3OXAZgV(wja3o2vx622.Wja3o2vx62(i8));
                    for (int i9 = 0; i9 < size; i9++) {
                        wja3o2vx622.eyd3OXAZgV(wja3o2vx622.HISPj7KHQ7(i6, i9) - (wja3o2vx622.HISPj7KHQ7(i8, i9) * eyd3OXAZgV), i6, i9);
                    }
                }
                BsUTWEAMAI Wja3o2vx62 = wja3o2vx622.Wja3o2vx62(i6);
                float sqrt = (float) Math.sqrt((double) Wja3o2vx62.eyd3OXAZgV(Wja3o2vx62));
                if (((double) sqrt) >= 1.0E-6d) {
                    float f2 = 1.0f / sqrt;
                    for (int i10 = 0; i10 < size; i10++) {
                        wja3o2vx622.eyd3OXAZgV(wja3o2vx622.HISPj7KHQ7(i6, i10) * f2, i6, i10);
                    }
                    int i11 = 0;
                    while (i11 < i3) {
                        wja3o2vx623.eyd3OXAZgV(i11 < i6 ? 0.0f : wja3o2vx622.Wja3o2vx62(i6).eyd3OXAZgV(wja3o2vx62.Wja3o2vx62(i11)), i6, i11);
                        i11++;
                    }
                    i6++;
                } else {
                    throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
                }
            }
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(size);
            for (int i12 = 0; i12 < size; i12++) {
                bsUTWEAMAI.Wja3o2vx62(((Number) arrayList4.get(i12)).floatValue() * 1.0f, i12);
            }
            for (int i13 = i; -1 < i13; i13--) {
                arrayList5.set(i13, Float.valueOf(wja3o2vx622.Wja3o2vx62(i13).eyd3OXAZgV(bsUTWEAMAI)));
                int i14 = i13 + 1;
                if (i14 <= i) {
                    int i15 = i;
                    while (true) {
                        arrayList5.set(i13, Float.valueOf(((Number) arrayList5.get(i13)).floatValue() - (((Number) arrayList5.get(i15)).floatValue() * wja3o2vx623.HISPj7KHQ7(i13, i15))));
                        if (i15 == i14) {
                            break;
                        }
                        i15--;
                    }
                }
                arrayList5.set(i13, Float.valueOf(((Number) arrayList5.get(i13)).floatValue() / wja3o2vx623.HISPj7KHQ7(i13, i13)));
            }
            float f3 = 0.0f;
            for (int i16 = 0; i16 < size; i16++) {
                f3 += ((Number) arrayList4.get(i16)).floatValue();
            }
            float f4 = f3 / ((float) size);
            float f5 = 0.0f;
            float f6 = 0.0f;
            for (int i17 = 0; i17 < size; i17++) {
                float floatValue = ((Number) arrayList4.get(i17)).floatValue() - ((Number) arrayList5.get(0)).floatValue();
                float f7 = 1.0f;
                for (int i18 = 1; i18 < i3; i18++) {
                    f7 *= ((Number) arrayList3.get(i17)).floatValue();
                    floatValue -= ((Number) arrayList5.get(i18)).floatValue() * f7;
                }
                f6 = (floatValue * 1.0f * floatValue) + f6;
                float floatValue2 = ((Number) arrayList4.get(i17)).floatValue() - f4;
                f5 += floatValue2 * 1.0f * floatValue2;
            }
            if (f5 > 1.0E-6f) {
                f = 1.0f - (f6 / f5);
            }
            return new DxDJysLV5r(arrayList5, f);
        } else {
            throw new IllegalArgumentException("At least one point must be provided");
        }
    }
}
