package oOOO0O0O.o0O00OO;

import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O00Oo.C3638HISPj7KHQ7;
import oOOO0O0O.o0O00Oo.C3651Wja3o2vx62;
import oOOO0O0O.o0O00Oo.C3652cWbN6pumKk;

/* renamed from: oOOO0O0O.o0O00OO.OooOO0o  reason: case insensitive filesystem */
public final class C3616OooOO0o implements C3613OooO0o0 {
    private volatile C3651Wja3o2vx62 diskCache;
    private final C3638HISPj7KHQ7 factory;

    public C3616OooOO0o(C3638HISPj7KHQ7 hISPj7KHQ7) {
        this.factory = hISPj7KHQ7;
    }

    public final C3651Wja3o2vx62 HISPj7KHQ7() {
        if (this.diskCache == null) {
            synchronized (this) {
                try {
                    if (this.diskCache == null) {
                        this.diskCache = ((C3652cWbN6pumKk) this.factory).HISPj7KHQ7();
                    }
                    if (this.diskCache == null) {
                        this.diskCache = new C2264OooO0o0(26);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.diskCache;
    }
}
