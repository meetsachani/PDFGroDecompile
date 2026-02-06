package com.bytedance.sdk.openadsdk.sWS.vDE;

import com.bytedance.sdk.component.Da.Eq;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.sWS.vDE;

public class Is implements Eq {
    public void Is(final com.bytedance.sdk.component.Da.vDE.Is is) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is();
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("stats_sdk_thread_num", false, (vDE) new vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                com.bytedance.sdk.component.Da.vDE.Is is;
                if (!uQ.EM().vNj() || (is = is) == null || is.Is() == null) {
                    return null;
                }
                return EM.vDE().Is("stats_sdk_thread_num").vDE(is.Is().toString());
            }
        });
    }
}
