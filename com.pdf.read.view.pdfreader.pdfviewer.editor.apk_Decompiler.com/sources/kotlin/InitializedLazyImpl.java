package kotlin;

import java.io.Serializable;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class InitializedLazyImpl<T> implements C8218SJowARcXwM, Serializable {
    private final T value;

    public InitializedLazyImpl(T t) {
        this.value = t;
    }

    public T getValue() {
        return this.value;
    }

    public boolean isInitialized() {
        return true;
    }

    @NotNull
    public String toString() {
        return String.valueOf(getValue());
    }
}
