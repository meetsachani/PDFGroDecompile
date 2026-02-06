package oOOO0O0O.oO0oo00O;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oOOO0O0O.oO0oOoO0.C8415o00ooo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.oO0oo00O.OooOOO  reason: case insensitive filesystem */
public abstract class C8566OooOOO extends C8551BsUTWEAMAI implements C8415o00ooo {
    private static final /* synthetic */ AtomicIntegerFieldUpdater cleanedAndPointers$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8566OooOOO.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long o0000OO0;

    public C8566OooOOO(long j, C8566OooOOO oooOOO, int i) {
        super(oooOOO);
        this.o0000OO0 = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    public final boolean BsUTWEAMAI() {
        return cleanedAndPointers$volatile$FU.get(this) == OooO00o() && eyd3OXAZgV() != null;
    }

    public abstract int OooO00o();

    public abstract void OooO0O0(int i, C9869SJowARcXwM sJowARcXwM);

    public final void OooO0OO() {
        if (cleanedAndPointers$volatile$FU.incrementAndGet(this) == OooO00o()) {
            cWbN6pumKk();
        }
    }

    public final boolean OooO0Oo() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = cleanedAndPointers$volatile$FU;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i == OooO00o() && eyd3OXAZgV() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }

    public final boolean OyIbF7L6XB() {
        return cleanedAndPointers$volatile$FU.addAndGet(this, -65536) == OooO00o() && eyd3OXAZgV() != null;
    }
}
