package oOOO0O0O.o0000oO;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOO.BsUTWEAMAI;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1319Wja3o2vx62 implements Wja3o2vx62, eyd3OXAZgV {
    private C1319Wja3o2vx62 focusAwareEventParent;
    private final BsUTWEAMAI key;
    private final Function1<C1318HISPj7KHQ7, Boolean> onEvent;
    private final Function1<C1318HISPj7KHQ7, Boolean> onPreEvent = null;

    public C1319Wja3o2vx62(Function1 function1, BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "key");
        this.onEvent = function1;
        this.key = bsUTWEAMAI;
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        this.focusAwareEventParent = (C1319Wja3o2vx62) dxDJysLV5r.R7N8DF4OVS(this.key);
    }

    public final boolean R7N8DF4OVS(C1318HISPj7KHQ7 hISPj7KHQ7) {
        Function1<C1318HISPj7KHQ7, Boolean> function1 = this.onEvent;
        if (function1 != null && function1.invoke(hISPj7KHQ7).booleanValue()) {
            return true;
        }
        C1319Wja3o2vx62 wja3o2vx62 = this.focusAwareEventParent;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.R7N8DF4OVS(hISPj7KHQ7);
        }
        return false;
    }

    public final boolean SJowARcXwM(C1318HISPj7KHQ7 hISPj7KHQ7) {
        C1319Wja3o2vx62 wja3o2vx62 = this.focusAwareEventParent;
        if (wja3o2vx62 != null && wja3o2vx62.SJowARcXwM(hISPj7KHQ7)) {
            return true;
        }
        Function1<C1318HISPj7KHQ7, Boolean> function1 = this.onPreEvent;
        if (function1 != null) {
            return function1.invoke(hISPj7KHQ7).booleanValue();
        }
        return false;
    }

    public final BsUTWEAMAI getKey() {
        return this.key;
    }

    public final Object getValue() {
        return this;
    }
}
