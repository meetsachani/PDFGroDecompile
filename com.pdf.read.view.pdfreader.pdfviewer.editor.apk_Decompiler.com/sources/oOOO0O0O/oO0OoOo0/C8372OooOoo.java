package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOoo  reason: case insensitive filesystem */
public final class C8372OooOoo implements Executor {
    public final eyd3OXAZgV o0000OO0;

    public C8372OooOoo(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = eyd3oxazgv;
    }

    public final void execute(Runnable runnable) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        if (eyd3oxazgv.isDispatchNeeded(emptyCoroutineContext)) {
            eyd3oxazgv.dispatch(emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.o0000OO0.toString();
    }
}
