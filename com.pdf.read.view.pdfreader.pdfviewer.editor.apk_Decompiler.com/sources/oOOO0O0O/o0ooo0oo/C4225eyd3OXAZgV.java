package oOOO0O0O.o0OOo0OO;

import android.util.SparseArray;
import oOOO0O0O.o0Oo0Oo.C4628OooO0o0;

/* renamed from: oOOO0O0O.o0OOo0OO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4225eyd3OXAZgV {
    private final SparseArray<C4224Wja3o2vx62> eventTimes;
    private final C4628OooO0o0 flags;

    public C4225eyd3OXAZgV(C4628OooO0o0 oooO0o0, SparseArray sparseArray) {
        this.flags = oooO0o0;
        SparseArray<C4224Wja3o2vx62> sparseArray2 = new SparseArray<>(oooO0o0.DxDJysLV5r());
        for (int i = 0; i < oooO0o0.DxDJysLV5r(); i++) {
            int eyd3OXAZgV = oooO0o0.eyd3OXAZgV(i);
            C4224Wja3o2vx62 wja3o2vx62 = (C4224Wja3o2vx62) sparseArray.get(eyd3OXAZgV);
            wja3o2vx62.getClass();
            sparseArray2.append(eyd3OXAZgV, wja3o2vx62);
        }
        this.eventTimes = sparseArray2;
    }

    public final int DxDJysLV5r() {
        return this.flags.DxDJysLV5r();
    }

    public final boolean HISPj7KHQ7(int i) {
        return this.flags.HISPj7KHQ7(i);
    }

    public final int Wja3o2vx62(int i) {
        return this.flags.eyd3OXAZgV(i);
    }

    public final C4224Wja3o2vx62 eyd3OXAZgV(int i) {
        C4224Wja3o2vx62 wja3o2vx62 = this.eventTimes.get(i);
        wja3o2vx62.getClass();
        return wja3o2vx62;
    }
}
