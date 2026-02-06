package oOOO0O0O.o0OOo0O;

import android.util.Pair;
import java.io.IOException;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4279OooO0oO;
import oOOO0O0O.o0Oo0.C4518OooOoO;
import oOOO0O0O.o0Oo0.C4519OooOoO0;
import oOOO0O0O.o0Oo0.OooOO0;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.Oooooo  reason: case insensitive filesystem */
public final class C4191Oooooo implements C4518OooOoO, C4279OooO0oO {
    private C4277OooO0o drmEventDispatcher;
    private final C4194Ooooooo id;
    private C4519OooOoO0 mediaSourceEventDispatcher;
    public final /* synthetic */ C4211ooOO o0000OO0;

    public C4191Oooooo(C4211ooOO oooo, C4194Ooooooo ooooooo) {
        this.o0000OO0 = oooo;
        this.mediaSourceEventDispatcher = oooo.mediaSourceEventDispatcher;
        this.drmEventDispatcher = oooo.drmEventDispatcher;
        this.id = ooooooo;
    }

    public final boolean HISPj7KHQ7(int i, OooOo00 oooOo00) {
        OooOo00 oooOo002 = null;
        if (oooOo00 != null) {
            C4194Ooooooo ooooooo = this.id;
            int i2 = 0;
            while (true) {
                if (i2 >= ooooooo.eyd3OXAZgV.size()) {
                    break;
                } else if (((OooOo00) ooooooo.eyd3OXAZgV.get(i2)).DxDJysLV5r == oooOo00.DxDJysLV5r) {
                    oooOo002 = oooOo00.Wja3o2vx62(Pair.create(ooooooo.Wja3o2vx62, oooOo00.HISPj7KHQ7));
                    break;
                } else {
                    i2++;
                }
            }
            if (oooOo002 == null) {
                return false;
            }
        }
        int i3 = i + this.id.DxDJysLV5r;
        C4519OooOoO0 oooOoO0 = this.mediaSourceEventDispatcher;
        int i4 = oooOoO0.HISPj7KHQ7;
        C4211ooOO oooo = this.o0000OO0;
        if (i4 != i3 || !C4650Oooo0o0.HISPj7KHQ7(oooOoO0.Wja3o2vx62, oooOo002)) {
            this.mediaSourceEventDispatcher = oooo.mediaSourceEventDispatcher.OyIbF7L6XB(i3, oooOo002);
        }
        C4277OooO0o oooO0o = this.drmEventDispatcher;
        if (oooO0o.HISPj7KHQ7 == i3 && C4650Oooo0o0.HISPj7KHQ7(oooO0o.Wja3o2vx62, oooOo002)) {
            return true;
        }
        this.drmEventDispatcher = oooo.drmEventDispatcher.OyIbF7L6XB(i3, oooOo002);
        return true;
    }

    public final void OooO0O0(int i, OooOo00 oooOo00, Exception exc) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.drmEventDispatcher.R7N8DF4OVS(exc);
        }
    }

    public final void OooO0OO(int i, OooOo00 oooOo00, int i2) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.drmEventDispatcher.BsUTWEAMAI(i2);
        }
    }

    public final void OooOO0O(int i, OooOo00 oooOo00) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.drmEventDispatcher.eyd3OXAZgV();
        }
    }

    public final void OooOO0o(int i, OooOo00 oooOo00, OooOO0 oooOO0, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.mediaSourceEventDispatcher.R7N8DF4OVS(oooOO0, oooOo0, iOException, z);
        }
    }

    public final void OooOOO0(int i, OooOo00 oooOo00, C2087OooOo0 oooOo0) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.mediaSourceEventDispatcher.eyd3OXAZgV(oooOo0);
        }
    }

    public final void OooOOOO(int i, OooOo00 oooOo00) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.drmEventDispatcher.Wja3o2vx62();
        }
    }

    public final void OooOOo(int i, OooOo00 oooOo00, OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.mediaSourceEventDispatcher.BsUTWEAMAI(oooOO0, oooOo0);
        }
    }

    public final void OooOo(int i, OooOo00 oooOo00, OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.mediaSourceEventDispatcher.cWbN6pumKk(oooOO0, oooOo0);
        }
    }

    public final void OooOo0O(int i, OooOo00 oooOo00, OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.mediaSourceEventDispatcher.DxDJysLV5r(oooOO0, oooOo0);
        }
    }

    public final void OooOo0o(int i, OooOo00 oooOo00) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.drmEventDispatcher.DxDJysLV5r();
        }
    }

    public final void OooOoO0(int i, OooOo00 oooOo00) {
        if (HISPj7KHQ7(i, oooOo00)) {
            this.drmEventDispatcher.cWbN6pumKk();
        }
    }
}
