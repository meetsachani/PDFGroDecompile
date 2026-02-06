package oOOO0O0O.o000OoOo;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: oOOO0O0O.o000OoOo.OooO0o  reason: case insensitive filesystem */
public final class C1472OooO0o implements Executor {
    private final Handler mHandler;

    public C1472OooO0o(Handler handler) {
        this.mHandler = handler;
    }

    public final void execute(Runnable runnable) {
        Handler handler = this.mHandler;
        runnable.getClass();
        if (!handler.post(runnable)) {
            throw new RejectedExecutionException(this.mHandler + " is shutting down");
        }
    }
}
