package com.bytedance.sdk.openadsdk.Xfp.vDE;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class eV {
    private static final Map<Integer, vDE> Is = new ConcurrentHashMap();

    public static class Is {
        public int Is;
        public int vDE = -1;

        public Is(int i) {
            this.Is = i;
        }
    }

    private static boolean Eq(feP fep) {
        if (fep == null) {
            return false;
        }
        String Is2 = sp.Is(fep);
        return ("open_ad".equals(Is2) || "fullscreen_interstitial_ad".equals(Is2) || "rewarded_video".equals(Is2)) && !SSI.vDE(fep) && fep.SFV() != 5 && fep.SFV() != 33 && feP.eV(fep) && fep.Zs() != null;
    }

    public static void Is(View view, feP fep, Is is) {
        if (view != null && fep != null && !fep.oz()) {
            boolean Eq = Eq(fep);
            if (SSI.vDE(fep) && is != null) {
                is.Is = -1;
            }
            Is(Is(view, fep, Eq, is));
        }
    }

    public static void vDE(Integer num) {
        Is.remove(num);
    }

    public static Integer vDE(feP fep) {
        return Integer.valueOf((fep.EX() + fep.GVh()).hashCode());
    }

    private static vDE Is(View view, feP fep, boolean z, Is is) {
        if (view == null || fep == null || fep.GVh() == null) {
            return null;
        }
        Integer vDE = vDE(fep);
        Map<Integer, vDE> map = Is;
        if (map.containsKey(vDE)) {
            vDE vde = map.get(vDE);
            if (vde != null) {
                vde.Is(view);
            }
            return vde;
        }
        vDE Is2 = vDE.Is(z, vDE, view, fep, is);
        map.put(vDE, Is2);
        return Is2;
    }

    private static void Is(vDE vde) {
        if (vde != null) {
            vde.Is();
        }
    }

    public static void Is(feP fep, int i) {
        if (fep != null && fep.GVh() != null) {
            Is(Is.get(vDE(fep)), i);
        }
    }

    public static void Is(vDE vde, int i) {
        if (vde != null) {
            vde.Is(i);
        }
    }

    public static void Is(feP fep) {
        if (fep != null && fep.GVh() != null) {
            Integer vDE = vDE(fep);
            Map<Integer, vDE> map = Is;
            vDE vde = map.get(vDE);
            if (vde != null) {
                vde.nO();
            }
            vDE(vDE);
            if (map.size() <= 0) {
                bTR.Is();
            }
        }
    }

    public static vDE Is(Integer num) {
        return Is.get(num);
    }
}
