package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0ooOOo.eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8177OooO0Oo;

public final class OooO0OO extends C8177OooO0Oo implements eyd3OXAZgV {
    private final eyd3OXAZgV map;

    public OooO0OO(eyd3OXAZgV eyd3oxazgv) {
        this.map = eyd3oxazgv;
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (!(entry instanceof Map.Entry)) {
            return false;
        }
        Object obj2 = this.map.get(entry.getKey());
        return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && this.map.containsKey(entry.getKey());
    }

    public final int getSize() {
        return this.map.HISPj7KHQ7();
    }

    public final Iterator iterator() {
        C3458OooO0oo R7N8DF4OVS = this.map.R7N8DF4OVS();
        OooO[] oooOArr = new OooO[8];
        for (int i = 0; i < 8; i++) {
            oooOArr[i] = new OooOO0(0);
        }
        return new DxDJysLV5r(R7N8DF4OVS, oooOArr);
    }
}
