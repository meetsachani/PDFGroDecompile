package oOOO0O0O.o00o0oo0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00OoO.C2441SJowARcXwM;
import oOOO0O0O.o00o0oOO.C2925OooO0oO;

/* renamed from: oOOO0O0O.o00o0oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2951Wja3o2vx62 implements C2950HISPj7KHQ7 {
    public final Handler HISPj7KHQ7 = new Handler(Looper.getMainLooper());
    private final C2925OooO0oO mBackgroundExecutor;
    private final Executor mMainThreadExecutor = new C2441SJowARcXwM(this);

    public C2951Wja3o2vx62(ExecutorService executorService) {
        this.mBackgroundExecutor = new C2925OooO0oO(executorService);
    }

    public final Executor Wja3o2vx62() {
        return this.mMainThreadExecutor;
    }

    public final C2925OooO0oO eyd3OXAZgV() {
        return this.mBackgroundExecutor;
    }
}
