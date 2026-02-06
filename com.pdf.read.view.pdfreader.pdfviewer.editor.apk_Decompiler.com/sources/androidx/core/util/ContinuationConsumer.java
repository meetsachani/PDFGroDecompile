package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.Result;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class ContinuationConsumer<T> extends AtomicBoolean implements Consumer<T> {
    private final C9872eyd3OXAZgV<T> continuation;

    public ContinuationConsumer(C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        super(false);
        this.continuation = eyd3oxazgv;
    }

    public void accept(T t) {
        if (compareAndSet(false, true)) {
            this.continuation.resumeWith(Result.m4391constructorimpl(t));
        }
    }

    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
