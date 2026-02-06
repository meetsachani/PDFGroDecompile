package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO00o.C8213OooOOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SynchronizedLazyImpl<T> implements C8218SJowARcXwM, Serializable {
    @Nullable
    private volatile Object _value;
    @Nullable
    private Function0<? extends T> initializer;
    @NotNull
    private final Object lock;

    public SynchronizedLazyImpl(@NotNull Function0<? extends T> function0, @Nullable Object obj) {
        C8255OooO0o0.OooOOO0(function0, "initializer");
        this.initializer = function0;
        this._value = C8213OooOOO0.HISPj7KHQ7;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    public T getValue() {
        T t;
        T t2 = this._value;
        T t3 = C8213OooOOO0.HISPj7KHQ7;
        if (t2 != t3) {
            return t2;
        }
        synchronized (this.lock) {
            t = this._value;
            if (t == t3) {
                Function0 function0 = this.initializer;
                C8255OooO0o0.OooOO0(function0);
                t = function0.invoke();
                this._value = t;
                this.initializer = null;
            }
        }
        return t;
    }

    public boolean isInitialized() {
        return this._value != C8213OooOOO0.HISPj7KHQ7;
    }

    @NotNull
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SynchronizedLazyImpl(Function0 function0, Object obj, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(function0, (i & 2) != 0 ? null : obj);
    }
}
