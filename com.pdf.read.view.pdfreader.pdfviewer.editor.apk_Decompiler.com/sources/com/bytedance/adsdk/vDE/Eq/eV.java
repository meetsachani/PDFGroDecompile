package com.bytedance.adsdk.vDE.Eq;

import com.bytedance.adsdk.vDE.Bm;
import com.bytedance.adsdk.vDE.bTR;

public class eV {
    private static final eV Is = new eV();
    private final Bm<String, bTR> vDE = new Bm<>(20);

    public static eV Is() {
        return Is;
    }

    public bTR Is(String str) {
        if (str == null) {
            return null;
        }
        return this.vDE.Is(str);
    }

    public void Is(String str, bTR btr) {
        if (str != null) {
            this.vDE.Is(str, btr);
        }
    }
}
