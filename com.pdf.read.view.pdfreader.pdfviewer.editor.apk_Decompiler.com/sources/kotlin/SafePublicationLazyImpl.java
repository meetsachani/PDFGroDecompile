package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO00o.C8203OooO0OO;
import oOOO0O0O.oO0oO00o.C8213OooOOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SafePublicationLazyImpl<T> implements C8218SJowARcXwM, Serializable {
    @NotNull
    public static final C8203OooO0OO Companion = new Object();
    private static final AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    @Nullable
    private volatile Object _value;
    @NotNull

    /* renamed from: final  reason: not valid java name */
    private final Object f3147final;
    @Nullable
    private volatile Function0<? extends T> initializer;

    public SafePublicationLazyImpl(@NotNull Function0<? extends T> function0) {
        C8255OooO0o0.OooOOO0(function0, "initializer");
        this.initializer = function0;
        C8213OooOOO0 oooOOO0 = C8213OooOOO0.HISPj7KHQ7;
        this._value = oooOOO0;
        this.f3147final = oooOOO0;
    }

    private static /* synthetic */ void getFinal$annotations() {
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    public T getValue() {
        T t = this._value;
        T t2 = C8213OooOOO0.HISPj7KHQ7;
        if (t != t2) {
            return t;
        }
        Function0<? extends T> function0 = this.initializer;
        if (function0 != null) {
            T invoke = function0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = valueUpdater;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, t2, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != t2) {
                }
            }
            this.initializer = null;
            return invoke;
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
