package oOOO0O0O.oOo0000O;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.OooO0o0  reason: case insensitive filesystem */
public final class C9603OooO0o0 {
    /* access modifiers changed from: private */
    public static final Logger log = Logger.getLogger(C9603OooO0o0.class.getName());
    /* access modifiers changed from: private */
    public final String name;
    /* access modifiers changed from: private */
    public final AtomicLong value;

    public C9603OooO0o0(long j) {
        AtomicLong atomicLong = new AtomicLong();
        this.value = atomicLong;
        C5505OooOOO0.Oooo0oO(j > 0, "value must be positive");
        this.name = "keepalive time nanos";
        atomicLong.set(j);
    }

    public final C9602OooO0Oo DxDJysLV5r() {
        return new C9602OooO0Oo(this, this.value.get());
    }
}
