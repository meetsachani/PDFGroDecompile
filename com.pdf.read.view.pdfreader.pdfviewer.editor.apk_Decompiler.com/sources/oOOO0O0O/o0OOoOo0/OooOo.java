package oOOO0O0O.o0Ooooo0;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class OooOo implements C5537OooOoOO {
    private static final C5535OooOoO log = new C5535OooOoO(OooOo.class);
    public static final OooOo o0000OO0 = new OooOo((Object) null);
    private final Object value;

    public OooOo(Object obj) {
        this.value = obj;
    }

    public final void addListener(Runnable runnable, Executor executor) {
        C5505OooOOO0.OoooO0O(runnable, "Runnable was null.");
        C5505OooOOO0.OoooO0O(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger HISPj7KHQ7 = log.HISPj7KHQ7();
            Level level = Level.SEVERE;
            HISPj7KHQ7.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e);
        }
    }

    public final boolean cancel(boolean z) {
        return false;
    }

    public final Object get() {
        return this.value;
    }

    public final boolean isCancelled() {
        return false;
    }

    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=SUCCESS, result=[");
        return C0810OooO0o.OooOO0(sb, this.value, "]]");
    }

    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.value;
    }
}
