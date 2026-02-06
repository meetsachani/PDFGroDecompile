package oOOO0O0O.o0O00OOO;

import android.graphics.Bitmap;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O00OOO.OooO0oo  reason: case insensitive filesystem */
public final class C3635OooO0oo implements OooO0o {
    public int HISPj7KHQ7;
    private Bitmap.Config config;
    private final OooO pool;

    public C3635OooO0oo(OooO oooO) {
        this.pool = oooO;
    }

    public final void HISPj7KHQ7() {
        this.pool.eyd3OXAZgV(this);
    }

    public final void Wja3o2vx62(int i, Bitmap.Config config2) {
        this.HISPj7KHQ7 = i;
        this.config = config2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3635OooO0oo)) {
            return false;
        }
        C3635OooO0oo oooO0oo = (C3635OooO0oo) obj;
        return this.HISPj7KHQ7 == oooO0oo.HISPj7KHQ7 && OooO0o.Wja3o2vx62(this.config, oooO0oo.config);
    }

    public final int hashCode() {
        int i = this.HISPj7KHQ7 * 31;
        Bitmap.Config config2 = this.config;
        return i + (config2 != null ? config2.hashCode() : 0);
    }

    public final String toString() {
        return OooOO0.cWbN6pumKk(this.HISPj7KHQ7, this.config);
    }
}
