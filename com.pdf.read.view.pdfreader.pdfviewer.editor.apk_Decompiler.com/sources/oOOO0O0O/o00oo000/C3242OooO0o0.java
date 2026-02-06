package oOOO0O0O.o00oo000;

import java.io.InterruptedIOException;

/* renamed from: oOOO0O0O.o00oo000.OooO0o0  reason: case insensitive filesystem */
public class C3242OooO0o0 {
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    public void HISPj7KHQ7() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        } else if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
