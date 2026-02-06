package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO00o.C8213OooOOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UnsafeLazyImpl<T> implements C8218SJowARcXwM, Serializable {
    @Nullable
    private Object _value = C8213OooOOO0.HISPj7KHQ7;
    @Nullable
    private Function0<? extends T> initializer;

    public UnsafeLazyImpl(@NotNull Function0<? extends T> function0) {
        C8255OooO0o0.OooOOO0(function0, "initializer");
        this.initializer = function0;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    public T getValue() {
        if (this._value == C8213OooOOO0.HISPj7KHQ7) {
            Function0<? extends T> function0 = this.initializer;
            C8255OooO0o0.OooOO0(function0);
            this._value = function0.invoke();
            this.initializer = null;
        }
        return this._value;
    }

    public boolean isInitialized() {
        return this._value != C8213OooOOO0.HISPj7KHQ7;
    }

    @NotNull
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
