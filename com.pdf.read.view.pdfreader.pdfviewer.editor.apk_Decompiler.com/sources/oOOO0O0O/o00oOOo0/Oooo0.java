package oOOO0O0O.o00OoOO0;

import com.facebook.HISPj7KHQ7;
import com.ironsource.sdk.controller.f;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Oooo0 implements Executor {
    private Runnable active;
    private final Executor executor;
    private final Object syncLock = new Object();
    private final ArrayDeque<Runnable> tasks = new ArrayDeque<>();

    public Oooo0(Executor executor2) {
        C8255OooO0o0.OooOOO0(executor2, "executor");
        this.executor = executor2;
    }

    public final void HISPj7KHQ7() {
        synchronized (this.syncLock) {
            try {
                Runnable poll = this.tasks.poll();
                Runnable runnable = poll;
                this.active = runnable;
                if (poll != null) {
                    this.executor.execute(runnable);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void execute(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, f.b.g);
        synchronized (this.syncLock) {
            try {
                this.tasks.offer(new HISPj7KHQ7(23, runnable, this));
                if (this.active == null) {
                    HISPj7KHQ7();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
