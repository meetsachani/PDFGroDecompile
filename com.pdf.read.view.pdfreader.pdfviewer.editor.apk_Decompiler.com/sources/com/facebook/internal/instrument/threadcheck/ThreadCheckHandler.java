package com.facebook.internal.instrument.threadcheck;

import android.os.Looper;
import android.util.Log;
import com.facebook.internal.instrument.InstrumentData;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ThreadCheckHandler {
    @NotNull
    public static final ThreadCheckHandler INSTANCE = new Object();
    private static final String TAG = "com.facebook.internal.instrument.threadcheck.ThreadCheckHandler";
    private static boolean enabled;

    public static void HISPj7KHQ7(String str, Class cls, String str2, String str3) {
        if (enabled) {
            String format = String.format(Locale.US, "%s annotation violation detected in %s.%s%s. Current looper is %s and main looper is %s.", Arrays.copyOf(new Object[]{str, cls.getName(), str2, str3, Looper.myLooper(), Looper.getMainLooper()}, 6));
            Exception exc = new Exception();
            Log.e(TAG, format, exc);
            InstrumentData.Builder.build((Throwable) exc, InstrumentData.Type.ThreadCheck).save();
        }
    }

    public static final void enable() {
        enabled = true;
    }

    public static final void uiThreadViolationDetected(@NotNull Class<?> cls, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(cls, "clazz");
        C8255OooO0o0.OooOOO0(str, "methodName");
        C8255OooO0o0.OooOOO0(str2, "methodDesc");
        INSTANCE.getClass();
        HISPj7KHQ7("@UiThread", cls, str, str2);
    }

    public static final void workerThreadViolationDetected(@NotNull Class<?> cls, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(cls, "clazz");
        C8255OooO0o0.OooOOO0(str, "methodName");
        C8255OooO0o0.OooOOO0(str2, "methodDesc");
        INSTANCE.getClass();
        HISPj7KHQ7("@WorkerThread", cls, str, str2);
    }
}
