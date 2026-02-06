package oOOO0O0O.Oooo0o0;

import com.facebook.bolts.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public final class OooO0o implements Executor {
    private final Object mLock = new Object();
    public final Executor o0000OO;
    public final ArrayDeque o0000OO0 = new ArrayDeque();
    public Runnable o0000OOO;

    public OooO0o(HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO = hISPj7KHQ7;
    }

    public final void HISPj7KHQ7() {
        synchronized (this.mLock) {
            try {
                Runnable runnable = (Runnable) this.o0000OO0.poll();
                this.o0000OOO = runnable;
                if (runnable != null) {
                    this.o0000OO.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void execute(Runnable runnable) {
        synchronized (this.mLock) {
            try {
                this.o0000OO0.add(new com.facebook.HISPj7KHQ7(12, this, runnable));
                if (this.o0000OOO == null) {
                    HISPj7KHQ7();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
