package androidx.core.os;

import android.os.OutcomeReceiver;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class ContinuationOutcomeReceiver<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver {
    private final C9872eyd3OXAZgV<R> continuation;

    public ContinuationOutcomeReceiver(C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        super(false);
        this.continuation = eyd3oxazgv;
    }

    public void onError(E e) {
        if (compareAndSet(false, true)) {
            this.continuation.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(e)));
        }
    }

    public void onResult(R r) {
        if (compareAndSet(false, true)) {
            this.continuation.resumeWith(Result.m4391constructorimpl(r));
        }
    }

    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
