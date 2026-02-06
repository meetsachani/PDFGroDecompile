package oOOO0O0O.Oooooo0;

import androidx.compose.foundation.lazy.R7N8DF4OVS;
import oOOO0O0O.OoooooO.C1054OooO0oo;
import oOOO0O0O.o0000OOO.BsUTWEAMAI;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooooo0.OooOO0  reason: case insensitive filesystem */
public final class C1028OooOO0 implements eyd3OXAZgV, Wja3o2vx62, C1054OooO0oo {
    private static final C1027OooO0oo EmptyPinnedItemsHandle = new Object();
    private final C1042cWbN6pumKk beyondBoundsInfo;
    private C1054OooO0oo pinnableGrandParent;
    /* access modifiers changed from: private */
    public final R7N8DF4OVS state;

    public C1028OooOO0(R7N8DF4OVS r7n8df4ovs, C1042cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "state");
        this.state = r7n8df4ovs;
        this.beyondBoundsInfo = cwbn6pumkk;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        r1 = ((oOOO0O0O.Oooooo0.C1028OooOO0) r0).OooO0O0();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.OoooooO.C1053OooO0oO OooO0O0() {
        /*
            r2 = this;
            oOOO0O0O.Oooooo0.cWbN6pumKk r0 = r2.beyondBoundsInfo
            boolean r1 = r0.DxDJysLV5r()
            if (r1 == 0) goto L_0x000e
            oOOO0O0O.Oooooo0.OooO r1 = new oOOO0O0O.Oooooo0.OooO
            r1.<init>(r2, r0)
            goto L_0x001c
        L_0x000e:
            oOOO0O0O.OoooooO.OooO0oo r0 = r2.pinnableGrandParent
            if (r0 == 0) goto L_0x001a
            oOOO0O0O.Oooooo0.OooOO0 r0 = (oOOO0O0O.Oooooo0.C1028OooOO0) r0
            oOOO0O0O.OoooooO.OooO0oO r1 = r0.OooO0O0()
            if (r1 != 0) goto L_0x001c
        L_0x001a:
            oOOO0O0O.Oooooo0.OooO0oo r1 = EmptyPinnedItemsHandle
        L_0x001c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooooo0.C1028OooOO0.OooO0O0():oOOO0O0O.OoooooO.OooO0oO");
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        this.pinnableGrandParent = (C1054OooO0oo) dxDJysLV5r.R7N8DF4OVS(androidx.compose.foundation.lazy.layout.DxDJysLV5r.HISPj7KHQ7());
    }

    public final C1054OooO0oo SJowARcXwM() {
        return this.pinnableGrandParent;
    }

    public final BsUTWEAMAI getKey() {
        return androidx.compose.foundation.lazy.layout.DxDJysLV5r.HISPj7KHQ7();
    }

    public final Object getValue() {
        return this;
    }
}
