package com.bytedance.adsdk.vDE.rJU;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class vDE {
    private static float Is(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow((double) f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float vDE(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((double) ((f + 0.055f) / 1.055f), 2.4000000953674316d);
    }

    public static int Is(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((float) ((i >> 24) & 255)) / 255.0f;
        float vDE = vDE(((float) ((i >> 16) & 255)) / 255.0f);
        float vDE2 = vDE(((float) ((i >> 8) & 255)) / 255.0f);
        float vDE3 = vDE(((float) (i & 255)) / 255.0f);
        float vDE4 = vDE(((float) ((i2 >> 16) & 255)) / 255.0f);
        float vDE5 = vDE(((float) ((i2 >> 8) & 255)) / 255.0f);
        float vDE6 = vDE(((float) (i2 & 255)) / 255.0f);
        float Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(((float) ((i2 >> 24) & 255)) / 255.0f, f2, f, f2);
        float Wja3o2vx622 = C2371HISPj7KHQ7.Wja3o2vx62(vDE4, vDE, f, vDE);
        float Wja3o2vx623 = C2371HISPj7KHQ7.Wja3o2vx62(vDE5, vDE2, f, vDE2);
        float Wja3o2vx624 = C2371HISPj7KHQ7.Wja3o2vx62(vDE6, vDE3, f, vDE3);
        int round = Math.round(Is(Wja3o2vx622) * 255.0f) << 16;
        return Math.round(Is(Wja3o2vx624) * 255.0f) | round | (Math.round(Wja3o2vx62 * 255.0f) << 24) | (Math.round(Is(Wja3o2vx623) * 255.0f) << 8);
    }
}
