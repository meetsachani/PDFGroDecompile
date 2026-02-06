package oOOO0O0O.o00OoOO;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: oOOO0O0O.o00OoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2463HISPj7KHQ7 {
    private final AtomicInteger blockers = new AtomicInteger(0);
    private final Function0<Unit> closeAction;
    private final AtomicBoolean closeInitiated = new AtomicBoolean(false);

    public C2463HISPj7KHQ7(Function0 function0) {
        this.closeAction = function0;
    }

    public final boolean HISPj7KHQ7() {
        synchronized (this) {
            if (this.closeInitiated.get()) {
                return false;
            }
            this.blockers.incrementAndGet();
            return true;
        }
    }

    public final void Wja3o2vx62() {
        synchronized (this) {
            this.blockers.decrementAndGet();
            if (this.blockers.get() >= 0) {
                Unit unit = Unit.INSTANCE;
            } else {
                throw new IllegalStateException("Unbalanced call to unblock() detected.".toString());
            }
        }
    }
}
