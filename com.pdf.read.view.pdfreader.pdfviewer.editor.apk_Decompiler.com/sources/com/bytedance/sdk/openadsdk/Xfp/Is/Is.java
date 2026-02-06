package com.bytedance.sdk.openadsdk.Xfp.Is;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.Da;

public class Is {
    private static Handler Is;
    private static HandlerThread vDE;

    public static Handler Is() {
        try {
            HandlerThread handlerThread = vDE;
            if (handlerThread != null) {
                if (handlerThread.isAlive()) {
                    if (Is == null) {
                        synchronized (Is.class) {
                            if (Is == null) {
                                Is = new Handler(vDE.getLooper());
                            }
                        }
                    }
                    return Is;
                }
            }
            synchronized (Is.class) {
                HandlerThread handlerThread2 = vDE;
                if (handlerThread2 != null) {
                    if (!handlerThread2.isAlive()) {
                    }
                }
                vDE = Da.Is("csj_ev");
                Is = new Handler(vDE.getLooper());
            }
        } catch (Throwable unused) {
        }
        return Is;
    }
}
