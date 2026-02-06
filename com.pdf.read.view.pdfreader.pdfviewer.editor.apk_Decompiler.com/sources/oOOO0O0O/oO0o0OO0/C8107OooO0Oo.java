package oOOO0O0O.oO0o0OO0;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.DxDJysLV5r;
import oOOO0O0O.oO0o0o0o.C8149eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0o0OO0.OooO0Oo  reason: case insensitive filesystem */
public final class C8107OooO0Oo extends DxDJysLV5r {
    public final C8149eyd3OXAZgV o0000OO;
    public final AtomicBoolean o0000OOO = new AtomicBoolean();

    public C8107OooO0Oo(C8149eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO = eyd3oxazgv;
    }

    public final void Wja3o2vx62(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO.subscribe(eyd3oxazgv);
        this.o0000OOO.set(true);
    }

    public final boolean eyd3OXAZgV() {
        AtomicBoolean atomicBoolean = this.o0000OOO;
        return !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
    }
}
