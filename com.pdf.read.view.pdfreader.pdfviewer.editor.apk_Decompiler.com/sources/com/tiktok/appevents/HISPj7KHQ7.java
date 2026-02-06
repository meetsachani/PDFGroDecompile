package com.tiktok.appevents;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00Oo0O.Wja3o2vx62;
import oOOO0O0O.oO00Oo0o.eyd3OXAZgV;

public abstract class HISPj7KHQ7 {
    private static final String CRASH_REPORT_FILE = "tt_crash_log";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int MONITOR_BATCH_MAX = 5;
    private static final int MONITOR_RETRY_LIMIT = 2;
    private static final String TAG = "com.tiktok.appevents.HISPj7KHQ7";
    private static final eyd3OXAZgV ttLogger = new eyd3OXAZgV(HISPj7KHQ7.class.getCanonicalName(), oOOO0O0O.oO00Oo0.eyd3OXAZgV.Wja3o2vx62());

    static {
        new TTCrashHandler$TTCrashReport();
    }

    public static void HISPj7KHQ7(String str, Throwable th) {
        eyd3OXAZgV eyd3oxazgv = ttLogger;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Error caused by sdk at ", str, "\n");
        OooOOO0.append(th.getMessage());
        OooOOO0.append("\n");
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement.toString());
            sb.append("\n");
        }
        OooOOO0.append(sb.toString());
        eyd3oxazgv.HISPj7KHQ7(th, OooOOO0.toString(), new Object[0]);
        try {
            Wja3o2vx62.HISPj7KHQ7();
            throw null;
        } catch (Exception unused) {
        }
    }
}
