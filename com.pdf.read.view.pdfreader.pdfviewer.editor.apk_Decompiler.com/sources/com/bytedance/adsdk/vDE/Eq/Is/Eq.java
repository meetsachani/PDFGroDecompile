package com.bytedance.adsdk.vDE.Eq.Is;

import com.bytedance.adsdk.vDE.Eq.vDE.EM;
import com.bytedance.adsdk.vDE.Is.vDE.eV;
import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.Arrays;
import java.util.List;

public class Eq extends Bm<EM, EM> {
    public Eq(List<Is<EM>> list) {
        super(Is(list));
    }

    private static List<Is<EM>> Is(List<Is<EM>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, Is(list.get(i)));
        }
        return list;
    }

    public /* bridge */ /* synthetic */ List Eq() {
        return super.Eq();
    }

    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public /* bridge */ /* synthetic */ boolean vDE() {
        return super.vDE();
    }

    private static Is<EM> Is(Is<EM> is) {
        EM em = (EM) is.Is;
        EM em2 = (EM) is.vDE;
        if (em == null || em2 == null || em.Is().length == em2.Is().length) {
            return is;
        }
        float[] Is = Is(em.Is(), em2.Is());
        return is.Is(em.Is(Is), em2.Is(Is));
    }

    public static float[] Is(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    public com.bytedance.adsdk.vDE.Is.vDE.Is<EM, EM> Is() {
        return new eV(this.Is);
    }
}
