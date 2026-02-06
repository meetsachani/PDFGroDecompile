package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class ContinuationRunnable extends AtomicBoolean implements Runnable {
    private final C9872eyd3OXAZgV<Unit> continuation;

    public ContinuationRunnable(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        super(false);
        this.continuation = eyd3oxazgv;
    }

    public void run() {
        if (compareAndSet(false, true)) {
            this.continuation.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }

    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
