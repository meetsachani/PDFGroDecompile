package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class cc extends HandlerThread {
    @Nullable
    private Handler a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cc(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "name");
    }

    public final void a() {
        this.a = new Handler(getLooper());
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        Handler handler = this.a;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
