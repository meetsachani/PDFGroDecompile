package oOOO0O0O.OoooO;

import java.util.Iterator;

/* renamed from: oOOO0O0O.OoooO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0655DxDJysLV5r extends C0654BsUTWEAMAI implements Iterator {
    private boolean mBeforeStart = true;
    private C0659eyd3OXAZgV mCurrent;
    public final /* synthetic */ C0657R7N8DF4OVS o0000OO0;

    public C0655DxDJysLV5r(C0657R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = r7n8df4ovs;
    }

    public final void HISPj7KHQ7(C0659eyd3OXAZgV eyd3oxazgv) {
        C0659eyd3OXAZgV eyd3oxazgv2 = this.mCurrent;
        if (eyd3oxazgv == eyd3oxazgv2) {
            C0659eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv2.o0000OOo;
            this.mCurrent = eyd3oxazgv3;
            this.mBeforeStart = eyd3oxazgv3 == null;
        }
    }

    public final boolean hasNext() {
        if (this.mBeforeStart) {
            return this.o0000OO0.o0000OO0 != null;
        }
        C0659eyd3OXAZgV eyd3oxazgv = this.mCurrent;
        return (eyd3oxazgv == null || eyd3oxazgv.o0000OOO == null) ? false : true;
    }

    public final Object next() {
        if (this.mBeforeStart) {
            this.mBeforeStart = false;
            this.mCurrent = this.o0000OO0.o0000OO0;
        } else {
            C0659eyd3OXAZgV eyd3oxazgv = this.mCurrent;
            this.mCurrent = eyd3oxazgv != null ? eyd3oxazgv.o0000OOO : null;
        }
        return this.mCurrent;
    }
}
