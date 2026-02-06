package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class P6 implements Executor {
    public final Handler a = new Handler(Looper.getMainLooper());

    public final void execute(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        this.a.post(runnable);
    }
}
