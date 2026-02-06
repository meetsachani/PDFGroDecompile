package oOOO0O0O.oO0oo00O;

import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.OooO00o  reason: case insensitive filesystem */
public final class C8555OooO00o implements Runnable {
    @NotNull
    private Runnable currentTask;
    public final /* synthetic */ C8556OooO0O0 o0000OO0;

    public C8555OooO00o(C8556OooO0O0 oooO0O0, Runnable runnable) {
        this.o0000OO0 = oooO0O0;
        this.currentTask = runnable;
    }

    public final void run() {
        int i = 0;
        while (true) {
            try {
                this.currentTask.run();
            } catch (Throwable th) {
                C9591OooOO0o.OooOo0o(EmptyCoroutineContext.INSTANCE, th);
            }
            C8556OooO0O0 oooO0O0 = this.o0000OO0;
            Runnable OooOoOO = oooO0O0.OooOoOO();
            if (OooOoOO != null) {
                this.currentTask = OooOoOO;
                i++;
                if (i >= 16 && oooO0O0.dispatcher.isDispatchNeeded(oooO0O0)) {
                    oooO0O0.dispatcher.dispatch(oooO0O0, this);
                    return;
                }
            } else {
                return;
            }
        }
    }
}
