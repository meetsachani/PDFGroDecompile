package oOOO0O0O.o00O000;

import android.util.SparseBooleanArray;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO {
    private boolean buildCalled;
    private final SparseBooleanArray flags = new SparseBooleanArray();

    public final void HISPj7KHQ7(int i) {
        C8253OooO0Oo.OooOOO0(!this.buildCalled);
        this.flags.append(i, true);
    }

    public final OooOO0 Wja3o2vx62() {
        C8253OooO0Oo.OooOOO0(!this.buildCalled);
        this.buildCalled = true;
        return new OooOO0(this.flags);
    }
}
