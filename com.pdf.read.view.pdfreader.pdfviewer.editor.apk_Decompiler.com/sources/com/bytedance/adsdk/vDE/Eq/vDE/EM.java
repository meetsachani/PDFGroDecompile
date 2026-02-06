package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.rJU.eV;
import com.bytedance.adsdk.vDE.rJU.vDE;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class EM {
    private final float[] Is;
    private final int[] vDE;

    public EM(float[] fArr, int[] iArr) {
        this.Is = fArr;
        this.vDE = iArr;
    }

    public int Eq() {
        return this.vDE.length;
    }

    public float[] Is() {
        return this.Is;
    }

    public int[] vDE() {
        return this.vDE;
    }

    public void Is(EM em, EM em2, float f) {
        if (em.vDE.length == em2.vDE.length) {
            for (int i = 0; i < em.vDE.length; i++) {
                this.Is[i] = eV.Is(em.Is[i], em2.Is[i], f);
                this.vDE[i] = vDE.Is(f, em.vDE[i], em2.vDE[i]);
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
        sb.append(em.vDE.length);
        sb.append(" vs ");
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(sb, em2.vDE.length, ")"));
    }

    public EM Is(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = Is(fArr[i]);
        }
        return new EM(fArr, iArr);
    }

    private int Is(float f) {
        int binarySearch = Arrays.binarySearch(this.Is, f);
        if (binarySearch >= 0) {
            return this.vDE[binarySearch];
        }
        int i = -(binarySearch + 1);
        if (i == 0) {
            return this.vDE[0];
        }
        int[] iArr = this.vDE;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.Is;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return vDE.Is((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
