package com.bytedance.sdk.openadsdk.Xfp.Is;

import com.bytedance.sdk.openadsdk.core.model.feP;

public class Eq {
    public static String Eq = "engaged_view";
    public static boolean Is = false;
    public static int vDE = 6;

    private static vDE Eq(feP fep) {
        if (fep == null || !fep.iHH()) {
            return null;
        }
        return fep.PVs();
    }

    public static void Is(feP fep) {
        vDE Eq2 = Eq(fep);
        if (Eq2 != null) {
            Eq2.Is();
        }
    }

    public static void vDE(feP fep) {
        vDE Eq2 = Eq(fep);
        if (Eq2 != null) {
            Eq2.vDE();
        }
    }

    public static void Is(feP fep, int i) {
        vDE Eq2 = Eq(fep);
        if (Eq2 != null && !Eq2.Eq()) {
            Eq2.Is(i);
        }
    }

    public static void Is(feP fep, boolean z) {
        vDE Eq2 = Eq(fep);
        if (Eq2 != null && !Eq2.Eq()) {
            Eq2.Is(z);
            Eq2.Is(z ? 4 : 8);
        }
    }
}
