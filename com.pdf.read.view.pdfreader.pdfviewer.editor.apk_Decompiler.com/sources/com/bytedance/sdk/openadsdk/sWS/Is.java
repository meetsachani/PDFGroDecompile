package com.bytedance.sdk.openadsdk.sWS;

import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.openadsdk.EM.Is.rJU;
import com.bytedance.sdk.openadsdk.core.iEF;
import com.bytedance.sdk.openadsdk.utils.jT;

public class Is {
    /* access modifiers changed from: private */
    public static void Eq() {
        com.bytedance.sdk.openadsdk.EM.Is.Is.vDE();
        rJU.Is();
        iEF.Is();
    }

    public static void Is() {
        if (jT.rJU()) {
            jT.Is((Da) new Da("DailyTaskHelper") {
                public void run() {
                    Is.Eq();
                }
            });
        } else {
            Eq();
        }
    }
}
