package oOOO0O0O.o00OoO;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import oOOO0O0O.o0oooo00.C7125R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00OoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2444eyd3OXAZgV {
    private static Executor sDiffExecutor;
    private static final Object sExecutorLock = new Object();
    private Executor mBackgroundThreadExecutor;
    private final C2394OooOOo mDiffCallback = C7125R7N8DF4OVS.HISPj7KHQ7;
    private Executor mMainThreadExecutor;

    public final C2376DxDJysLV5r HISPj7KHQ7() {
        if (this.mBackgroundThreadExecutor == null) {
            synchronized (sExecutorLock) {
                try {
                    if (sDiffExecutor == null) {
                        sDiffExecutor = Executors.newFixedThreadPool(2);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.mBackgroundThreadExecutor = sDiffExecutor;
        }
        return new C2376DxDJysLV5r(this.mMainThreadExecutor, this.mBackgroundThreadExecutor, this.mDiffCallback);
    }
}
