package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.SJowARcXwM  reason: case insensitive filesystem */
public final class C8408SJowARcXwM extends C8406OyIbF7L6XB {
    @NotNull
    private final Future<?> future;

    public C8408SJowARcXwM(ScheduledFuture scheduledFuture) {
        this.future = scheduledFuture;
    }

    public final void BsUTWEAMAI(Throwable th) {
        if (th != null) {
            this.future.cancel(false);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BsUTWEAMAI((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.future + ']';
    }
}
