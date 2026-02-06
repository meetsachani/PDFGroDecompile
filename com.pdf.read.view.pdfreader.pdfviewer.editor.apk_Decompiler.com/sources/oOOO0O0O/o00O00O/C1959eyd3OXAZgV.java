package oOOO0O0O.o00O00o;

import android.util.SparseArray;
import oOOO0O0O.o00O000.OooOO0;

/* renamed from: oOOO0O0O.o00O00o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1959eyd3OXAZgV {
    private final SparseArray<C1957Wja3o2vx62> eventTimes;
    private final OooOO0 flags;

    public C1959eyd3OXAZgV(OooOO0 oooOO0, SparseArray sparseArray) {
        this.flags = oooOO0;
        SparseArray<C1957Wja3o2vx62> sparseArray2 = new SparseArray<>(oooOO0.eyd3OXAZgV());
        for (int i = 0; i < oooOO0.eyd3OXAZgV(); i++) {
            int Wja3o2vx62 = oooOO0.Wja3o2vx62(i);
            C1957Wja3o2vx62 wja3o2vx62 = (C1957Wja3o2vx62) sparseArray.get(Wja3o2vx62);
            wja3o2vx62.getClass();
            sparseArray2.append(Wja3o2vx62, wja3o2vx62);
        }
        this.eventTimes = sparseArray2;
    }

    public final int DxDJysLV5r() {
        return this.flags.eyd3OXAZgV();
    }

    public final boolean HISPj7KHQ7(int i) {
        return this.flags.HISPj7KHQ7(i);
    }

    public final int Wja3o2vx62(int i) {
        return this.flags.Wja3o2vx62(i);
    }

    public final C1957Wja3o2vx62 eyd3OXAZgV(int i) {
        C1957Wja3o2vx62 wja3o2vx62 = this.eventTimes.get(i);
        wja3o2vx62.getClass();
        return wja3o2vx62;
    }
}
