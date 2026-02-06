package oOOO0O0O.o0oOoOoo;

import android.util.SparseArray;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOoOoo.OooO0OO  reason: case insensitive filesystem */
public final class C5628OooO0OO {
    /* access modifiers changed from: private */
    public final int customEndIconDrawableId;
    private final SparseArray<C5631OooO0o0> delegates = new SparseArray<>();
    private final C5629OooO0Oo endLayout;
    private final int passwordIconDrawableId;

    public C5628OooO0OO(C5629OooO0Oo oooO0Oo, C0734o0000Ooo o0000ooo) {
        this.endLayout = oooO0Oo;
        this.customEndIconDrawableId = o0000ooo.OooO0o0(28, 0);
        this.passwordIconDrawableId = o0000ooo.OooO0o0(52, 0);
    }

    public final C5631OooO0o0 Wja3o2vx62(int i) {
        C5631OooO0o0 oooO0o0 = this.delegates.get(i);
        if (oooO0o0 == null) {
            if (i == -1) {
                oooO0o0 = new C5623DxDJysLV5r(this.endLayout, 0);
            } else if (i == 0) {
                oooO0o0 = new C5623DxDJysLV5r(this.endLayout, 1);
            } else if (i == 1) {
                oooO0o0 = new C5635OooOO0O(this.endLayout, this.passwordIconDrawableId);
            } else if (i == 2) {
                oooO0o0 = new C5647eyd3OXAZgV(this.endLayout);
            } else if (i == 3) {
                oooO0o0 = new C5642OyIbF7L6XB(this.endLayout);
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Invalid end icon mode: "));
            }
            this.delegates.append(i, oooO0o0);
        }
        return oooO0o0;
    }
}
