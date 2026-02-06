package oOOO0O0O.oOo00oO0;

import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00oO0.OooO0oO  reason: case insensitive filesystem */
public final class C9899OooO0oO implements Runnable {
    @NotNull
    private WeakReference<C9900OooO0oo> runner;

    public C9899OooO0oO(@NotNull WeakReference<C9900OooO0oo> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "runner");
        this.runner = weakReference;
    }

    @NotNull
    public final WeakReference<C9900OooO0oo> getRunner() {
        return this.runner;
    }

    public void run() {
        C9900OooO0oo oooO0oo = this.runner.get();
        if (oooO0oo != null) {
            oooO0oo.executePendingJobs();
        }
    }

    public final void setRunner(@NotNull WeakReference<C9900OooO0oo> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
        this.runner = weakReference;
    }
}
