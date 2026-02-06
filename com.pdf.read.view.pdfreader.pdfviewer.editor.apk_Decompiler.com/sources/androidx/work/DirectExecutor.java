package androidx.work;

import com.ironsource.sdk.controller.f;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public enum DirectExecutor implements Executor {
    INSTANCE;

    public void execute(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, f.b.g);
        runnable.run();
    }

    public String toString() {
        return "DirectExecutor";
    }
}
