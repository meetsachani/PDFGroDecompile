package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class o0OO00O implements Function1 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _state$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(o0OO00O.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;
    @Nullable
    private C8378Oooo000 cancelHandle;
    @NotNull
    private final C8395OoooOoO job;
    private final Thread targetThread = Thread.currentThread();

    public o0OO00O(C8395OoooOoO ooooOoO) {
        this.job = ooooOoO;
    }

    public static void Wja3o2vx62(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    public final void HISPj7KHQ7() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _state$volatile$FU;
        while (true) {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 2) {
                    if (i == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        Wja3o2vx62(i);
                        throw null;
                    }
                }
            } else if (_state$volatile$FU.compareAndSet(this, i, 1)) {
                C8378Oooo000 oooo000 = this.cancelHandle;
                if (oooo000 != null) {
                    oooo000.dispose();
                    return;
                }
                return;
            }
        }
    }

    public final void eyd3OXAZgV() {
        int i;
        this.cancelHandle = this.job.OooOOOo(true, true, this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _state$volatile$FU;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i != 2 && i != 3) {
                    Wja3o2vx62(i);
                    throw null;
                }
                return;
            }
        } while (!_state$volatile$FU.compareAndSet(this, i, 0));
    }

    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _state$volatile$FU;
        while (true) {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i == 0) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = _state$volatile$FU;
                if (atomicIntegerFieldUpdater2.compareAndSet(this, i, 2)) {
                    this.targetThread.interrupt();
                    atomicIntegerFieldUpdater2.set(this, 3);
                    break;
                }
            } else if (i != 1 && i != 2 && i != 3) {
                Wja3o2vx62(i);
                throw null;
            }
        }
        return Unit.INSTANCE;
    }
}
