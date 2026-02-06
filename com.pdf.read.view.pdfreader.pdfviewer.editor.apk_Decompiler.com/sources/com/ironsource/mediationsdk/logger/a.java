package com.ironsource.mediationsdk.logger;

import android.os.Looper;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class a extends IronSourceLogger {
    public static final String c = "console";
    public static final String d = "LevelPlaySDK: ";

    private a() {
        super("console");
    }

    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
        String OooO0O0 = C2371HISPj7KHQ7.OooO0O0(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, new StringBuilder("UIThread: "), Looper.getMainLooper() == Looper.myLooper());
        String OooOO0 = C0810OooO0o.OooOO0(new StringBuilder("Activity: "), ContextProvider.getInstance().getCurrentActiveActivity() != null ? Integer.valueOf(ContextProvider.getInstance().getCurrentActiveActivity().hashCode()) : Boolean.FALSE, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Log.w(d + ironSourceTag, str);
                    return;
                } else if (i == 3) {
                    Log.e(d + ironSourceTag, str);
                    return;
                } else if (i != 4) {
                    return;
                }
            }
            Log.i(d + ironSourceTag, str);
            return;
        }
        Log.v(d + ironSourceTag, OooO0O0 + OooOO0 + str);
    }

    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, ":stacktrace[");
        OooOO0o.append(Log.getStackTraceString(th));
        OooOO0o.append(d9.i.e);
        log(ironSourceTag, OooOO0o.toString(), 3);
    }

    public a(int i) {
        super("console", i);
    }
}
