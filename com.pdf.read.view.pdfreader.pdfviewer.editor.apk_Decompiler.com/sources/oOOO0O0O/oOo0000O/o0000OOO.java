package oOOO0O0O.oOo0000O;

import java.util.concurrent.Executor;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public final class o0000OOO implements Executor {
    private Executor executor;
    private final o000O pool;

    public o0000OOO(o000O o000o) {
        C5505OooOOO0.OoooO0O(o000o, "executorPool");
        this.pool = o000o;
    }

    public final synchronized void HISPj7KHQ7() {
        Executor executor2 = this.executor;
        if (executor2 != null) {
            ((oo0o0O0) this.pool).Wja3o2vx62(executor2);
            this.executor = null;
        }
    }

    public final void execute(Runnable runnable) {
        Executor executor2;
        synchronized (this) {
            try {
                if (this.executor == null) {
                    Executor executor3 = (Executor) ((oo0o0O0) this.pool).HISPj7KHQ7();
                    Executor executor4 = this.executor;
                    if (executor3 != null) {
                        this.executor = executor3;
                    } else {
                        throw new NullPointerException(C6676OooO0o.o0Oo0oo("%s.getObject()", executor4));
                    }
                }
                executor2 = this.executor;
            } catch (Throwable th) {
                throw th;
            }
        }
        executor2.execute(runnable);
    }
}
