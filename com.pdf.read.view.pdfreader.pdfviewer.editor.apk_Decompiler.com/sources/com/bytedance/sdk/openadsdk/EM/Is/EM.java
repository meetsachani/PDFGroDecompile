package com.bytedance.sdk.openadsdk.EM.Is;

import android.content.Context;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.rJU.Is.Is;
import com.bytedance.sdk.component.rJU.Is.eV;
import com.bytedance.sdk.component.rJU.Is.vDE;
import com.bytedance.sdk.component.rJU.Is.vDE.Eq;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.uQ;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class EM {
    public static AtomicInteger Is = new AtomicInteger(0);
    public static final AtomicBoolean vDE = new AtomicBoolean(false);

    public static void Eq() {
        try {
            vDE.EM();
            vDE.eV();
        } catch (Throwable th) {
            ySz.Eq("AdLogSwitchUtils", th.getMessage());
        }
    }

    public static void Is(Context context, boolean z) {
        if (vDE.compareAndSet(false, true)) {
            vDE.Is(new Is.C0056Is().Is((Eq) new nO()).vDE(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is.Eq()).Eq(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is.eV()).Is(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is.EM()).Is(z).Is((eV) new PLq()).Is((com.bytedance.sdk.component.rJU.Is.Is.eV) Da.Is).vDE(uQ.EM().vZ()).Is(uQ.EM().Bm()).Is(uQ.EM().cW()).Is(), context);
            vDE();
        }
    }

    public static void vDE() {
        vDE.Eq();
    }

    public static void Is(com.bytedance.sdk.openadsdk.EM.Is is) {
        com.bytedance.sdk.component.rJU.Is.EM.Is.Is is2 = new com.bytedance.sdk.component.rJU.Is.EM.Is.Is(is.EM(), (com.bytedance.sdk.component.rJU.Is.EM.Is.vDE) is);
        is2.vDE(is.eV() ? (byte) 1 : 2);
        is2.Is((byte) 0);
        if (vDE.vDE()) {
            Is(uQ.Is(), com.bytedance.sdk.openadsdk.multipro.vDE.Eq());
        }
        vDE.Is((com.bytedance.sdk.component.rJU.Is.EM.Is) is2);
    }

    public static com.bytedance.sdk.openadsdk.sWS.Eq.vDE Is() {
        return eAq.Is;
    }

    public static void Is(final List<String> list, final int i, final String str) {
        if (list != null && !list.isEmpty()) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is((Da) new Da("track") {
                public void run() {
                    if (vDE.vDE()) {
                        EM.Is(uQ.Is(), com.bytedance.sdk.openadsdk.multipro.vDE.Eq());
                    }
                    vDE.Is(eAq.Is(uQ.Is()), list, true, i, str);
                }
            });
        }
    }

    public static void Is(String str) {
        Is(str, false);
    }

    public static void Is(String str, boolean z) {
        if (vDE.vDE()) {
            Is(uQ.Is(), com.bytedance.sdk.openadsdk.multipro.vDE.Eq());
        }
        vDE.Is(str, z);
    }
}
