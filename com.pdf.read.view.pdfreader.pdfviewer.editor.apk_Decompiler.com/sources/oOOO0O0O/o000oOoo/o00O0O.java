package oOOO0O0O.o000Oooo;

import android.os.Build;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

public final class o00O0O {
    private final oo000o mImpl;

    public o00O0O() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.mImpl = new C1571o00ooo();
        } else if (i >= 29) {
            this.mImpl = new C1569o00o0O();
        } else {
            this.mImpl = new o00Oo0();
        }
    }

    public final void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        this.mImpl.cWbN6pumKk(eyd3oxazgv);
    }

    public final oo0o0Oo HISPj7KHQ7() {
        return this.mImpl.Wja3o2vx62();
    }

    public final void Wja3o2vx62(int i, eyd3OXAZgV eyd3oxazgv) {
        this.mImpl.eyd3OXAZgV(i, eyd3oxazgv);
    }

    public final void eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv) {
        this.mImpl.BsUTWEAMAI(eyd3oxazgv);
    }

    public o00O0O(oo0o0Oo oo0o0oo) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.mImpl = new C1571o00ooo(oo0o0oo);
        } else if (i >= 29) {
            this.mImpl = new C1569o00o0O(oo0o0oo);
        } else {
            this.mImpl = new o00Oo0(oo0o0oo);
        }
    }
}
