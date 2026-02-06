package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import oOOO0O0O.oO0oOoO0.C8359OooOOOO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TimeoutCancellationException extends CancellationException implements C8359OooOOOO {
    @Nullable
    public final transient C8395OoooOoO coroutine;

    public TimeoutCancellationException(@NotNull String str, @Nullable C8395OoooOoO ooooOoO) {
        super(str);
        this.coroutine = ooooOoO;
    }

    @NotNull
    public TimeoutCancellationException createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        TimeoutCancellationException timeoutCancellationException = new TimeoutCancellationException(message, this.coroutine);
        timeoutCancellationException.initCause(this);
        return timeoutCancellationException;
    }

    public TimeoutCancellationException(@NotNull String str) {
        this(str, (C8395OoooOoO) null);
    }
}
