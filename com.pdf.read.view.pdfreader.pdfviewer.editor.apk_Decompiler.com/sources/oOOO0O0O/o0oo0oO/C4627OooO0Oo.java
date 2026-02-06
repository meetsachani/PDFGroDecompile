package oOOO0O0O.o0Oo0Oo;

import android.util.SparseBooleanArray;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooO0Oo  reason: case insensitive filesystem */
public final class C4627OooO0Oo {
    private boolean buildCalled;
    private final SparseBooleanArray flags = new SparseBooleanArray();

    public final void HISPj7KHQ7(int i) {
        C3607eyd3OXAZgV.OooO0Oo(!this.buildCalled);
        this.flags.append(i, true);
    }

    public final C4628OooO0o0 Wja3o2vx62() {
        C3607eyd3OXAZgV.OooO0Oo(!this.buildCalled);
        this.buildCalled = true;
        return new C4628OooO0o0(this.flags);
    }
}
