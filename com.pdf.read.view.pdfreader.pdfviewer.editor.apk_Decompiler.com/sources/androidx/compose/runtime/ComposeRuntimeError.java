package androidx.compose.runtime;

public final class ComposeRuntimeError extends IllegalStateException {
    public static final int $stable = 0;
    private final String message;

    public ComposeRuntimeError(String str) {
        this.message = str;
    }

    public String getMessage() {
        return this.message;
    }
}
