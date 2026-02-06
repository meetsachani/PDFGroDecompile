package androidx.test.core.internal.os;

import android.os.Handler;
import com.ironsource.sdk.controller.f;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HandlerExecutor implements Executor {
    private final Handler handler;

    public HandlerExecutor(Handler handler2) {
        this.handler = handler2;
    }

    public final void execute(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, f.b.g);
        if (Thread.currentThread().equals(this.handler.getLooper().getThread())) {
            runnable.run();
        } else {
            this.handler.post(runnable);
        }
    }
}
