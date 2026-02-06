package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOOO0  reason: case insensitive filesystem */
public class C8358OooOOO0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _handled$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8358OooOOO0.class, "_handled$volatile");
    public final Throwable HISPj7KHQ7;
    private volatile /* synthetic */ int _handled$volatile;

    public C8358OooOOO0(boolean z, Throwable th) {
        this.HISPj7KHQ7 = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final boolean HISPj7KHQ7() {
        return _handled$volatile$FU.get(this) != 0;
    }

    public final boolean Wja3o2vx62() {
        return _handled$volatile$FU.compareAndSet(this, 0, 1);
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.HISPj7KHQ7 + ']';
    }
}
