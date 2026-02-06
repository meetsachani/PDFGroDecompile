package com.bytedance.sdk.component.rJU.Is.bTR;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.eV;
import com.ironsource.mediationsdk.logger.IronSourceError;

public class Is {
    private static int Eq = 3000;
    private static volatile HandlerThread Is;
    private static volatile Handler vDE;

    static {
        Eq();
    }

    private static void Eq() {
        HandlerThread Is2;
        eV YWK = Da.bTR().YWK();
        if (YWK == null || (Is2 = YWK.Is("csj_ad_log", 10)) == null) {
            HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
            Is = handlerThread;
            handlerThread.start();
            return;
        }
        Is = Is2;
    }

    public static Handler Is() {
        if (Is == null || !Is.isAlive()) {
            synchronized (Is.class) {
                try {
                    if (Is != null) {
                        if (!Is.isAlive()) {
                        }
                    }
                    Eq();
                    vDE = new Handler(Is.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (vDE == null) {
            synchronized (Is.class) {
                try {
                    if (vDE == null) {
                        vDE = new Handler(Is.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return vDE;
    }

    public static int vDE() {
        if (Eq <= 0) {
            Eq = IronSourceError.ERROR_CAPPING_VALIDATION_FAILED;
        }
        return Eq;
    }
}
