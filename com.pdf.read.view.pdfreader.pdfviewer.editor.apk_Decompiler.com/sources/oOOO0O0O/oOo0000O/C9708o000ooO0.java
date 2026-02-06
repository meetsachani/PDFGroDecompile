package oOOO0O0O.oOo0000O;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* renamed from: oOOO0O0O.oOo0000O.o000ooO0  reason: case insensitive filesystem */
public final class C9708o000ooO0 {
    public final Object HISPj7KHQ7;
    public Future Wja3o2vx62;
    public boolean eyd3OXAZgV;

    public C9708o000ooO0(Object obj) {
        this.HISPj7KHQ7 = obj;
    }

    public final void HISPj7KHQ7(ScheduledFuture scheduledFuture) {
        synchronized (this.HISPj7KHQ7) {
            try {
                if (!this.eyd3OXAZgV) {
                    this.Wja3o2vx62 = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
