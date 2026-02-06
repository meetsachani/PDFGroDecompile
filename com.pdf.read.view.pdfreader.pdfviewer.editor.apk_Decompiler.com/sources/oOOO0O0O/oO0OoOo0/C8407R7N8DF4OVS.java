package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.locks.LockSupport;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8407R7N8DF4OVS extends C8344HISPj7KHQ7 {
    @NotNull
    private final Thread blockedThread;
    @Nullable
    private final C8381Oooo0O0 eventLoop;

    public C8407R7N8DF4OVS(C9869SJowARcXwM sJowARcXwM, Thread thread, C8381Oooo0O0 oooo0O0) {
        super(sJowARcXwM, true);
        this.blockedThread = thread;
        this.eventLoop = oooo0O0;
    }

    public final void OooOOO0(Object obj) {
        if (!C8255OooO0o0.OooO0o(Thread.currentThread(), this.blockedThread)) {
            LockSupport.unpark(this.blockedThread);
        }
    }

    public final Object ooOO() {
        C8381Oooo0O0 oooo0O0 = this.eventLoop;
        if (oooo0O0 != null) {
            int i = C8381Oooo0O0.o0000OO0;
            oooo0O0.OoooO00(false);
        }
        while (!Thread.interrupted()) {
            try {
                C8381Oooo0O0 oooo0O02 = this.eventLoop;
                long o0OOO0o = oooo0O02 != null ? oooo0O02.o0OOO0o() : Long.MAX_VALUE;
                if (!OoooO()) {
                    LockSupport.parkNanos(this, o0OOO0o);
                } else {
                    C8381Oooo0O0 oooo0O03 = this.eventLoop;
                    if (oooo0O03 != null) {
                        int i2 = C8381Oooo0O0.o0000OO0;
                        oooo0O03.OooO0O0(false);
                    }
                    Object cWbN6pumKk = C8405Ooooooo.cWbN6pumKk(Oooo0oo());
                    C8358OooOOO0 oooOOO0 = cWbN6pumKk instanceof C8358OooOOO0 ? (C8358OooOOO0) cWbN6pumKk : null;
                    if (oooOOO0 == null) {
                        return cWbN6pumKk;
                    }
                    throw oooOOO0.HISPj7KHQ7;
                }
            } catch (Throwable th) {
                C8381Oooo0O0 oooo0O04 = this.eventLoop;
                if (oooo0O04 != null) {
                    int i3 = C8381Oooo0O0.o0000OO0;
                    oooo0O04.OooO0O0(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        OooOOo(interruptedException);
        throw interruptedException;
    }
}
