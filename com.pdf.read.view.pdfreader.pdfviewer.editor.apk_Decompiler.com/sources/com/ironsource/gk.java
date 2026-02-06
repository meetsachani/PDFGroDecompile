package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class gk extends HandlerThread {
    @Nullable
    private Handler a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public gk(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "name");
    }

    public final void a() {
        this.a = new Handler(getLooper());
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public static /* synthetic */ void a(gk gkVar, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        gkVar.a(runnable, j);
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        a(this, runnable, 0, 2, (Object) null);
    }

    public final void a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "task");
        Handler handler = this.a;
        if (handler != null) {
            handler.postDelayed(runnable, j);
        }
    }
}
