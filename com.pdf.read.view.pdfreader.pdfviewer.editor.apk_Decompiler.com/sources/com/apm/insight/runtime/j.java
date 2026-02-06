package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;
import com.apm.insight.e;

public final class j {
    private static MonitorCrash a = null;

    /* renamed from: b  reason: collision with root package name */
    private static int f3241b = -1;
    private static int c;

    public static MonitorCrash a() {
        if (a == null) {
            MonitorCrash initSDK = MonitorCrash.initSDK(e.g(), "239017", 20089, "2008-20250701130429", "com.apm.insight");
            a = initSDK;
            initSDK.config().setChannel("release");
        }
        return a;
    }

    public static void a(Throwable th, String str) {
        if (e.g() != null) {
            if (f3241b == -1) {
                f3241b = 5;
            }
            int i = c;
            if (i < f3241b) {
                c = i + 1;
                a().reportCustomErr(str, "INNER", th);
            }
        }
    }
}
