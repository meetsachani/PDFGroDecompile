package com.ironsource;

import android.os.Handler;
import com.ironsource.te;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ue {

    public static final class a implements te.a {
        final /* synthetic */ Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        public void a(@NotNull Runnable runnable, long j) {
            C8255OooO0o0.OooOOO0(runnable, "runnable");
            this.a.postDelayed(runnable, j);
        }
    }

    @NotNull
    public static final te.a a(@NotNull Handler handler) {
        C8255OooO0o0.OooOOO0(handler, "<this>");
        return new a(handler);
    }
}
