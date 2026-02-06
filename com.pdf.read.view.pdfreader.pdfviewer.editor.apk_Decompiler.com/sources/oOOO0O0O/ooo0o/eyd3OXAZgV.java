package oOOO0O0O.ooo0o;

import io.ktor.utils.io.ClosedWriteChannelException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class eyd3OXAZgV {
    /* access modifiers changed from: private */
    @NotNull
    public static final eyd3OXAZgV EmptyCause = new eyd3OXAZgV((Throwable) null);
    @Nullable
    private final Throwable cause;

    public eyd3OXAZgV(Throwable th) {
        this.cause = th;
    }

    public final Throwable Wja3o2vx62() {
        return this.cause;
    }

    public final Throwable eyd3OXAZgV() {
        Throwable th = this.cause;
        return th == null ? new ClosedWriteChannelException("The channel was closed") : th;
    }

    public final String toString() {
        return "Closed[" + eyd3OXAZgV() + ']';
    }
}
