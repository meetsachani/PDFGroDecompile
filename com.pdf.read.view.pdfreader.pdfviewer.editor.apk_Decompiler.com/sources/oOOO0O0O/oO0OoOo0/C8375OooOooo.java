package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOooo  reason: case insensitive filesystem */
public final class C8375OooOooo implements C8378Oooo000 {
    @NotNull
    private final Future<?> future;

    public C8375OooOooo(ScheduledFuture scheduledFuture) {
        this.future = scheduledFuture;
    }

    public final void dispose() {
        this.future.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.future + ']';
    }
}
