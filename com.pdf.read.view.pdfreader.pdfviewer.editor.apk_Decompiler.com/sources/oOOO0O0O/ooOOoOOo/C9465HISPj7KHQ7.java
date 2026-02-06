package oOOO0O0O.oOOOOooO;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9739R7N8DF4OVS;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9465HISPj7KHQ7 extends C9741cWbN6pumKk {
    private final Set<C9739R7N8DF4OVS> callbackSet = Collections.synchronizedSet(new HashSet());

    public final void DxDJysLV5r() {
        for (C9739R7N8DF4OVS eyd3OXAZgV : this.callbackSet) {
            eyd3OXAZgV.eyd3OXAZgV();
        }
        this.callbackSet.clear();
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        for (C9739R7N8DF4OVS HISPj7KHQ7 : this.callbackSet) {
            HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7);
        }
        this.callbackSet.clear();
    }

    public final void Wja3o2vx62(Object obj) {
        for (C9739R7N8DF4OVS Wja3o2vx62 : this.callbackSet) {
            Wja3o2vx62.Wja3o2vx62(obj);
        }
        this.callbackSet.clear();
    }

    public final boolean eyd3OXAZgV(C9741cWbN6pumKk cwbn6pumkk) {
        boolean isEmpty = this.callbackSet.isEmpty();
        this.callbackSet.add(new C9739R7N8DF4OVS(cwbn6pumkk));
        return isEmpty;
    }
}
