package com.bytedance.sdk.openadsdk.sWS.Eq;

import com.bytedance.sdk.openadsdk.sWS.vDE;

class EM implements vDE {
    private static volatile EM Is;

    private EM() {
    }

    public void Is(vDE vde) {
    }

    public void Is(vDE vde, boolean z) {
    }

    public static EM Is() {
        if (Is == null) {
            synchronized (EM.class) {
                try {
                    if (Is == null) {
                        Is = new EM();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }
}
