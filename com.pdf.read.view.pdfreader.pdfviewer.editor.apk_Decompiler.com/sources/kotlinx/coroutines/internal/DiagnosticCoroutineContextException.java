package kotlinx.coroutines.internal;

import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class DiagnosticCoroutineContextException extends RuntimeException {
    @NotNull
    private final transient C9869SJowARcXwM context;

    public DiagnosticCoroutineContextException(@NotNull C9869SJowARcXwM sJowARcXwM) {
        this.context = sJowARcXwM;
    }

    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @NotNull
    public String getLocalizedMessage() {
        return this.context.toString();
    }
}
