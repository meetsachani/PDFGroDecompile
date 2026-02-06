package com.inmobi.media;

import android.os.Handler;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.fc  reason: case insensitive filesystem */
public abstract class C5817fc {
    public static final C8218SJowARcXwM a = HISPj7KHQ7.Wja3o2vx62(C5802ec.a);

    public static final void a(@NotNull Runnable runnable, long j) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        ((Handler) a.getValue()).postDelayed(runnable, j);
    }

    public static final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        ((Handler) a.getValue()).post(runnable);
    }
}
