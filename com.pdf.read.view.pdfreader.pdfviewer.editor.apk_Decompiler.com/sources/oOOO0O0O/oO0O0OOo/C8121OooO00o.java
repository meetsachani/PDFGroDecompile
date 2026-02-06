package oOOO0O0O.oO0o0OOo;

import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO00o;
import oOOO0O0O.oO0o0oO.cWbN6pumKk;

/* renamed from: oOOO0O0O.oO0o0OOo.OooO00o  reason: case insensitive filesystem */
public final class C8121OooO00o extends OooO00o {
    public final AtomicBoolean o0000OO = new AtomicBoolean();
    public final cWbN6pumKk o0000OO0;

    public C8121OooO00o(HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = hISPj7KHQ7;
    }

    public final void HISPj7KHQ7(C8081OooO0Oo oooO0Oo) {
        this.o0000OO0.subscribe(oooO0Oo);
        this.o0000OO.set(true);
    }

    public final boolean Wja3o2vx62() {
        AtomicBoolean atomicBoolean = this.o0000OO;
        return !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
    }
}
