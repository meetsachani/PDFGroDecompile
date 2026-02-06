package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.SJowARcXwM;
import java.util.Map;
import oOOO0O0O.Oooooo.C1012SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

public final class Wja3o2vx62 implements C1012SJowARcXwM {
    private final o00000O itemsSnapshot;

    public Wja3o2vx62(SJowARcXwM sJowARcXwM) {
        this.itemsSnapshot = sJowARcXwM;
    }

    public final void BsUTWEAMAI(int i, C3061cWbN6pumKk cwbn6pumkk, int i2) {
        int i3;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1959480708);
        if ((i2 & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0o0(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(this) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            ((eyd3OXAZgV) this.itemsSnapshot.getValue()).HISPj7KHQ7(dxDJysLV5r, i);
            throw null;
        }
        dxDJysLV5r.o0OoOo0();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LazyGridItemProviderImpl$Item$1(this, i, i2));
        }
    }

    public final Object DxDJysLV5r(int i) {
        ((eyd3OXAZgV) this.itemsSnapshot.getValue()).BsUTWEAMAI(i);
        throw null;
    }

    public final Object HISPj7KHQ7(int i) {
        ((eyd3OXAZgV) this.itemsSnapshot.getValue()).Wja3o2vx62(i);
        throw null;
    }

    public final cWbN6pumKk R7N8DF4OVS() {
        return ((eyd3OXAZgV) this.itemsSnapshot.getValue()).SJowARcXwM();
    }

    public final Map Wja3o2vx62() {
        return ((eyd3OXAZgV) this.itemsSnapshot.getValue()).R7N8DF4OVS();
    }

    public final int eyd3OXAZgV() {
        return ((eyd3OXAZgV) this.itemsSnapshot.getValue()).DxDJysLV5r();
    }
}
