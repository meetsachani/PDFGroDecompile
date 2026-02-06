package oOOO0O0O.oOOOOo0o;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo00O  reason: case insensitive filesystem */
public final class C9284Oooo00O implements Executor {
    private final Handler handler = new Handler(Looper.getMainLooper());

    public final void execute(Runnable runnable) {
        this.handler.post(runnable);
    }
}
