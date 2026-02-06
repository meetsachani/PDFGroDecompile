package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import oOOO0O0O.o0ooOOo.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8177OooO0Oo;

/* renamed from: oOOO0O0O.o0OOO0o.OooO0o0  reason: case insensitive filesystem */
public final class C3456OooO0o0 extends C8177OooO0Oo implements eyd3OXAZgV {
    private final eyd3OXAZgV map;

    public C3456OooO0o0(eyd3OXAZgV eyd3oxazgv) {
        this.map = eyd3oxazgv;
    }

    public final boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    public final int getSize() {
        return this.map.HISPj7KHQ7();
    }

    public final Iterator iterator() {
        C3458OooO0oo R7N8DF4OVS = this.map.R7N8DF4OVS();
        OooO[] oooOArr = new OooO[8];
        for (int i = 0; i < 8; i++) {
            oooOArr[i] = new OooOO0(1);
        }
        return new DxDJysLV5r(R7N8DF4OVS, oooOArr);
    }
}
