package com.ironsource;

import android.os.Handler;
import com.ironsource.environment.thread.IronSourceThreadManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class fj {
    @NotNull
    private final Handler a;

    public static final class a extends ks {
        final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public void a() {
            this.a.run();
        }
    }

    public fj() {
        this((Handler) null, 1, (C8263OyIbF7L6XB) null);
    }

    private final void c(Runnable runnable) {
        a aVar = runnable instanceof ks ? (ks) runnable : new a(runnable);
        if (Thread.currentThread().getId() == this.a.getLooper().getThread().getId()) {
            aVar.run();
        } else {
            a(this, aVar, 0, 2, (Object) null);
        }
    }

    @NotNull
    public final Handler a() {
        return this.a;
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        c(runnable);
    }

    public fj(@NotNull Handler handler) {
        C8255OooO0o0.OooOOO0(handler, "handler");
        this.a = handler;
    }

    public static /* synthetic */ void a(fj fjVar, ks ksVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        fjVar.a(ksVar, j);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(Handler handler, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new Handler(IronSourceThreadManager.INSTANCE.getSharedManagersThread().getLooper()) : handler);
    }

    public final void a(@NotNull ks ksVar) {
        C8255OooO0o0.OooOOO0(ksVar, "task");
        this.a.removeCallbacks(ksVar);
    }

    public final void a(@NotNull ks ksVar, long j) {
        C8255OooO0o0.OooOOO0(ksVar, "task");
        this.a.postDelayed(ksVar, j);
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        c(runnable);
    }
}
