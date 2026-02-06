package oOOO0O0O.o00O00oO;

import android.os.SystemClock;

/* renamed from: oOOO0O0O.o00O00oO.Oooo0O0  reason: case insensitive filesystem */
public final class C2044Oooo0O0 {
    private Exception pendingException;
    private long throwDeadlineMs;
    private final long throwDelayMs = 100;

    public final void HISPj7KHQ7() {
        this.pendingException = null;
    }

    public final void Wja3o2vx62(Exception exc) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.pendingException == null) {
            this.pendingException = exc;
            this.throwDeadlineMs = this.throwDelayMs + elapsedRealtime;
        }
        if (elapsedRealtime >= this.throwDeadlineMs) {
            Exception exc2 = this.pendingException;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = this.pendingException;
            this.pendingException = null;
            throw exc3;
        }
    }
}
