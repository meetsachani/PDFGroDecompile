package oOOO0O0O.OoooOoO;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0801eyd3OXAZgV {
    private final LinkedHashMap<Object, Object> map = new LinkedHashMap<>(0, 0.75f, true);

    public final Object BsUTWEAMAI(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "key");
        return this.map.remove(obj);
    }

    public final Object DxDJysLV5r(Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(obj, "key");
        C8255OooO0o0.OooOOO0(obj2, "value");
        return this.map.put(obj, obj2);
    }

    public final Object HISPj7KHQ7(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "key");
        return this.map.get(obj);
    }

    public final Set Wja3o2vx62() {
        Set<Map.Entry<Object, Object>> entrySet = this.map.entrySet();
        C8255OooO0o0.OooOO0o(entrySet, "map.entries");
        return entrySet;
    }

    public final boolean eyd3OXAZgV() {
        return this.map.isEmpty();
    }
}
