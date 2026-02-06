package com.bytedance.sdk.openadsdk.EM.Is;

import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.rJU.Is.EM.Is.Is;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Eq.vDE;
import com.bytedance.sdk.openadsdk.sWS.Is.Eq;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.jT;

class eAq implements vDE {
    public static final eAq Is = new eAq();

    private eAq() {
    }

    public void Is(com.bytedance.sdk.openadsdk.sWS.vDE vde) {
        Is(vde, false);
    }

    public void Is(final com.bytedance.sdk.openadsdk.sWS.vDE vde, final boolean z) {
        Is((Da) new Da("uploadLogEvent") {
            public void run() {
                try {
                    Eq logStats = vde.getLogStats();
                    if (logStats != null) {
                        Is is = new Is(Xfp.Is(), logStats.Is());
                        is.Eq((byte) 0);
                        is.vDE(z ? (byte) 2 : 3);
                        is.Is((byte) 1);
                        if (com.bytedance.sdk.component.rJU.Is.vDE.vDE()) {
                            EM.Is(uQ.Is(), com.bytedance.sdk.openadsdk.multipro.vDE.Eq());
                        }
                        com.bytedance.sdk.component.rJU.Is.vDE.Is((com.bytedance.sdk.component.rJU.Is.EM.Is) is);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void Is(Da da) {
        if (da != null) {
            if (!jT.bTR()) {
                jT.vDE(da, 5);
            } else {
                da.run();
            }
        }
    }
}
