package oOOO0O0O.o00o00Oo;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

/* renamed from: oOOO0O0O.o00o00Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2720Wja3o2vx62 extends C2710OooO0O0 {
    private final List<C2710OooO0O0> mCallbacks = new ArrayList(3);

    public final void BsUTWEAMAI(C2710OooO0O0 oooO0O0) {
        this.mCallbacks.remove(oooO0O0);
    }

    public final void DxDJysLV5r(C2710OooO0O0 oooO0O0) {
        this.mCallbacks.add(oooO0O0);
    }

    public final void HISPj7KHQ7(int i) {
        try {
            for (C2710OooO0O0 HISPj7KHQ7 : this.mCallbacks) {
                HISPj7KHQ7.HISPj7KHQ7(i);
            }
        } catch (ConcurrentModificationException e) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
        }
    }

    public final void Wja3o2vx62(int i, float f, int i2) {
        try {
            for (C2710OooO0O0 Wja3o2vx62 : this.mCallbacks) {
                Wja3o2vx62.Wja3o2vx62(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
        }
    }

    public final void eyd3OXAZgV(int i) {
        try {
            for (C2710OooO0O0 eyd3OXAZgV : this.mCallbacks) {
                eyd3OXAZgV.eyd3OXAZgV(i);
            }
        } catch (ConcurrentModificationException e) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
        }
    }
}
