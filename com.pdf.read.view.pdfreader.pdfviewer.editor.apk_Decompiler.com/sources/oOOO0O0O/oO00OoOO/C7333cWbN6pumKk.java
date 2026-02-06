package oOOO0O0O.oO00OOoo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: oOOO0O0O.oO00OOoo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C7333cWbN6pumKk implements C7323OooO00o {
    private static final Logger log = Logger.getLogger(C7333cWbN6pumKk.class.getName());

    public final void HISPj7KHQ7(Runnable runnable, C7325OooO0OO oooO0OO) {
        C6887OooO0oo.OooOOO(oooO0OO, "Executor was null.");
        try {
            oooO0OO.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = log;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + oooO0OO, e);
        }
    }

    public final boolean cancel(boolean z) {
        return false;
    }

    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }

    public final boolean isCancelled() {
        return false;
    }

    public final boolean isDone() {
        return true;
    }
}
