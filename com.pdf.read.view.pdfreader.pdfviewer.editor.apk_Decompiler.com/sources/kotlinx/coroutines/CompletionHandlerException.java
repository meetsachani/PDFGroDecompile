package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

public final class CompletionHandlerException extends RuntimeException {
    public CompletionHandlerException(@NotNull String str, @NotNull Throwable th) {
        super(str, th);
    }
}
