package oOOO0O0O.o00oOoo0;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: oOOO0O0O.o00oOoo0.OooOOo  reason: case insensitive filesystem */
public final class C3192OooOOo extends FutureTask {
    private C3194OooOOoo lottieTask;

    public C3192OooOOo(C3194OooOOoo oooOOoo, Callable callable) {
        super(callable);
        this.lottieTask = oooOOoo;
    }

    public final void done() {
        try {
            if (isCancelled()) {
                this.lottieTask = null;
                return;
            }
            this.lottieTask.cWbN6pumKk((C3193OooOOo0) get());
            this.lottieTask = null;
        } catch (InterruptedException | ExecutionException e) {
            this.lottieTask.cWbN6pumKk(new C3193OooOOo0(e));
        } catch (Throwable th) {
            this.lottieTask = null;
            throw th;
        }
    }
}
