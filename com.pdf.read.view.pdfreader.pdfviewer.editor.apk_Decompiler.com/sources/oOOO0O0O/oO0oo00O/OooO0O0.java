package oOOO0O0O.oO0OO00O;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO0O0 {
    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());

    private final long calculateTime(long j) {
        return SystemClock.uptimeMillis() + j;
    }

    public final void cancel(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "tag");
        this.handler.removeCallbacksAndMessages(str);
    }

    public final void cancelAll() {
        this.handler.removeCallbacksAndMessages((Object) null);
    }

    public final void schedule(@NotNull Runnable runnable, @NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        C8255OooO0o0.OooOOO0(str, "tag");
        this.handler.postAtTime(runnable, str, calculateTime(j));
    }

    public final void schedule(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        this.handler.postAtTime(runnable, calculateTime(j));
    }
}
