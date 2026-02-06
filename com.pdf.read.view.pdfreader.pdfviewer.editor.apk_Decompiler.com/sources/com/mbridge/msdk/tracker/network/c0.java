package com.mbridge.msdk.tracker.network;

import android.util.Log;
import com.ironsource.d9;
import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class c0 {
    public static String a = "TrackManager_Volley";

    /* renamed from: b  reason: collision with root package name */
    private static final String f6013b = "com.mbridge.msdk.tracker.network.c0";

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(a, a(str, objArr), th);
    }

    public static void b(String str, Object... objArr) {
        Log.d(a, a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(a, a(str, objArr));
    }

    public static void d(String str, Object... objArr) {
    }

    private static String a(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            } else if (!stackTrace[i].getClassName().equals(f6013b)) {
                String className = stackTrace[i].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(substring.substring(substring.lastIndexOf(36) + 1), ".");
                OooOO0o.append(stackTrace[i].getMethodName());
                str2 = OooOO0o.toString();
                break;
            } else {
                i++;
            }
        }
        Locale locale = Locale.US;
        long id = Thread.currentThread().getId();
        StringBuilder sb = new StringBuilder(d9.i.d);
        sb.append(id);
        sb.append("] ");
        sb.append(str2);
        return C2371HISPj7KHQ7.OooO0oO(sb, ": ", str);
    }
}
