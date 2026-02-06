package androidx.compose.foundation.lazy;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.SJowARcXwM;
import java.util.List;
import java.util.Map;
import oOOO0O0O.Oooooo0.C1016BsUTWEAMAI;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

public final class DxDJysLV5r implements C1023OooO0Oo {
    private final C1016BsUTWEAMAI itemScope = new C1016BsUTWEAMAI();
    private final o00000O itemsSnapshot;

    public DxDJysLV5r(SJowARcXwM sJowARcXwM) {
        this.itemsSnapshot = sJowARcXwM;
    }

    public final void BsUTWEAMAI(int i, C3061cWbN6pumKk cwbn6pumkk, int i2) {
        int i3;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1704733014);
        if ((i2 & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0o0(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(this) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            ((BsUTWEAMAI) this.itemsSnapshot.getValue()).HISPj7KHQ7(this.itemScope, i, dxDJysLV5r);
            throw null;
        }
        dxDJysLV5r.o0OoOo0();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LazyListItemProviderImpl$Item$1(this, i, i2));
        }
    }

    public final Object DxDJysLV5r(int i) {
        ((BsUTWEAMAI) this.itemsSnapshot.getValue()).BsUTWEAMAI(i);
        throw null;
    }

    public final Object HISPj7KHQ7(int i) {
        ((BsUTWEAMAI) this.itemsSnapshot.getValue()).Wja3o2vx62(i);
        throw null;
    }

    public final List R7N8DF4OVS() {
        return ((BsUTWEAMAI) this.itemsSnapshot.getValue()).eyd3OXAZgV();
    }

    public final Map Wja3o2vx62() {
        return ((BsUTWEAMAI) this.itemsSnapshot.getValue()).R7N8DF4OVS();
    }

    public final C1016BsUTWEAMAI cWbN6pumKk() {
        return this.itemScope;
    }

    public final int eyd3OXAZgV() {
        return ((BsUTWEAMAI) this.itemsSnapshot.getValue()).DxDJysLV5r();
    }
}
