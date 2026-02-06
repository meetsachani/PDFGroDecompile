package oOOO0O0O.oOo0000O;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class o00O00o0 extends C9714o00O00Oo {
    private final AtomicIntegerFieldUpdater<C9716o00O00oO> runStateUpdater;

    public o00O00o0(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.runStateUpdater = atomicIntegerFieldUpdater;
    }

    public final boolean HISPj7KHQ7(C9716o00O00oO o00o00oo) {
        return this.runStateUpdater.compareAndSet(o00o00oo, 0, -1);
    }

    public final void Wja3o2vx62(C9716o00O00oO o00o00oo) {
        this.runStateUpdater.set(o00o00oo, 0);
    }
}
