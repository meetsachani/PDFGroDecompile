package oOOO0O0O.o0OOOooo;

import android.util.Log;

/* renamed from: oOOO0O0O.o0OOOooo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4126HISPj7KHQ7 {
    private static final String LOG_PREFIX = "TRuntime.";
    private static final int MAX_LOG_TAG_SIZE_IN_SDK_N = 23;

    public static void HISPj7KHQ7(String str, String str2, Object obj) {
        String concat = LOG_PREFIX.concat(str);
        if (Log.isLoggable(concat, 3)) {
            Log.d(concat, String.format(str2, new Object[]{obj}));
        }
    }

    public static void Wja3o2vx62(String str, String str2, Object... objArr) {
        String concat = LOG_PREFIX.concat(str);
        if (Log.isLoggable(concat, 3)) {
            Log.d(concat, String.format(str2, objArr));
        }
    }

    public static void eyd3OXAZgV(String str, String str2, Exception exc) {
        String concat = LOG_PREFIX.concat(str);
        if (Log.isLoggable(concat, 6)) {
            Log.e(concat, str2, exc);
        }
    }
}
