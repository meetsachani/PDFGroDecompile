package androidx.compose.runtime;

import android.os.Looper;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public abstract class HISPj7KHQ7 {
    private static final C8218SJowARcXwM DefaultMonotonicFrameClock$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(ActualAndroid_androidKt$DefaultMonotonicFrameClock$2.INSTANCE);
    private static final boolean DisallowDefaultMonotonicFrameClock = false;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String LogTag = "ComposeInternal";
    private static final long MainThreadId;

    static {
        long j;
        try {
            j = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            j = -1;
        }
        MainThreadId = j;
    }

    public static final long HISPj7KHQ7() {
        return MainThreadId;
    }
}
