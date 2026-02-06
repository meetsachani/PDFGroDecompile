package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import oOOO0O0O.oO0oO0.C8176HISPj7KHQ7;

public final class OooO0o extends C8176HISPj7KHQ7 {
    private final eyd3OXAZgV map;

    public OooO0o(eyd3OXAZgV eyd3oxazgv) {
        this.map = eyd3oxazgv;
    }

    public final boolean contains(Object obj) {
        return this.map.containsValue(obj);
    }

    public final int getSize() {
        return this.map.HISPj7KHQ7();
    }

    public final Iterator iterator() {
        C3458OooO0oo R7N8DF4OVS = this.map.R7N8DF4OVS();
        OooO[] oooOArr = new OooO[8];
        for (int i = 0; i < 8; i++) {
            oooOArr[i] = new OooOO0(2);
        }
        return new DxDJysLV5r(R7N8DF4OVS, oooOArr);
    }
}
