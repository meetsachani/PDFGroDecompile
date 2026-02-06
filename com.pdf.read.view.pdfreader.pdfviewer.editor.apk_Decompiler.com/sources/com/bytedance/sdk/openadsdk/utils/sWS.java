package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.DaZ;
import com.bytedance.sdk.openadsdk.core.model.EM;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.oem.Is;
import java.util.HashMap;
import java.util.Map;

public class sWS implements Is {
    /* access modifiers changed from: private */
    public static boolean Eq;
    private static final sWS Is = new sWS();
    /* access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.component.reward.Is.Is vDE;

    public static void Is(com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        DaZ nuj = is.vDE.nuj();
        if (nuj != null && nuj.bTR()) {
            vDE = is;
            IPMiBroadcastReceiver Is2 = IPMiBroadcastReceiver.Is(is.oGK);
            if (Is2 != null) {
                Is2.Is((Is) Is);
            }
        }
    }

    public static void vDE() {
        Eq = true;
    }

    public static void Is() {
        if (vDE != null) {
            vDE = null;
            IPMiBroadcastReceiver Is2 = IPMiBroadcastReceiver.Is(uQ.Is());
            if (Is2 != null) {
                Is2.Is();
            }
            Eq = false;
        }
    }

    public void Is(String str, final int i) {
        EM Ucx;
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = vDE;
        if (is != null && (Ucx = is.vDE.Ucx()) != null) {
            String Eq2 = Ucx.Eq();
            if (!TextUtils.isEmpty(Eq2) && Eq2.equals(str)) {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        int i;
                        if (sWS.vDE != null && (i = i) > 0 && i <= 5) {
                            boolean z = true;
                            boolean z2 = i == 1;
                            if (sWS.Eq) {
                                sWS.vDE.Ki.rJU();
                                HashMap hashMap = new HashMap();
                                hashMap.put("click_scence", 4);
                                Eq.Is("click", sWS.vDE.vDE, new nO.Is().Is(), sWS.vDE.eV, true, (Map<String, Object>) hashMap, 1);
                            } else {
                                z = z2;
                            }
                            if (z) {
                                sWS.Is();
                            }
                        }
                    }
                });
            }
        }
    }
}
