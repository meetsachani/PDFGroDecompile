package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8359OooOOOO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JobCancellationException extends CancellationException implements C8359OooOOOO {
    @NotNull
    public final transient C8395OoooOoO job;

    public JobCancellationException(@NotNull String str, @Nullable Throwable th, @NotNull C8395OoooOoO ooooOoO) {
        super(str);
        this.job = ooooOoO;
        if (th != null) {
            initCause(th);
        }
    }

    @Nullable
    public JobCancellationException createCopy() {
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!C8255OooO0o0.OooO0o(jobCancellationException.getMessage(), getMessage()) || !C8255OooO0o0.OooO0o(jobCancellationException.job, this.job) || !C8255OooO0o0.OooO0o(jobCancellationException.getCause(), getCause())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        C8255OooO0o0.OooOO0(message);
        int hashCode = (this.job.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
}
