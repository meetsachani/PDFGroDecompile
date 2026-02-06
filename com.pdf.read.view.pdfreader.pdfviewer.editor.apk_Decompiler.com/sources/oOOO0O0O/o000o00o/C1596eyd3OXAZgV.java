package oOOO0O0O.o000o00o;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import oOOO0O0O.o0000Oo0.C1266Ooooooo;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000o00o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1596eyd3OXAZgV {
    private final ArrayList<C1595Wja3o2vx62> listeners = new ArrayList<>();

    public final void HISPj7KHQ7(C1266Ooooooo ooooooo) {
        this.listeners.add(ooooooo);
    }

    public final void Wja3o2vx62() {
        for (int o00Oo0 = OooOO0O.o00Oo0(this.listeners); -1 < o00Oo0; o00Oo0--) {
            ((C1266Ooooooo) this.listeners.get(o00Oo0)).HISPj7KHQ7.DxDJysLV5r();
        }
    }

    public final void eyd3OXAZgV(C1595Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listeners.remove(wja3o2vx62);
    }
}
