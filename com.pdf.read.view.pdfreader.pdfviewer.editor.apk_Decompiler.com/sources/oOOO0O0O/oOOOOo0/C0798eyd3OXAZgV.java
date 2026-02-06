package oOOO0O0O.OoooOo0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OooOo0.C0439OooO00o;
import oOOO0O0O.OooOo0.C0441OooO0OO;

/* renamed from: oOOO0O0O.OoooOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public class C0798eyd3OXAZgV extends C0787OooOOo implements Map {
    public C0439OooO00o o0000OO;
    public C0770HISPj7KHQ7 o0000OO0;
    public C0441OooO0OO o0000OOO;

    public final boolean OooO0Oo(Collection collection) {
        for (Object containsKey : collection) {
            if (!super.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    public final boolean OooO0o(Collection collection) {
        int size = size();
        for (int size2 = size() - 1; size2 >= 0; size2--) {
            if (!collection.contains(SJowARcXwM(size2))) {
                OooO00o(size2);
            }
        }
        return size != size();
    }

    public final boolean OooO0o0(Collection collection) {
        int size = size();
        for (Object remove : collection) {
            super.remove(remove);
        }
        return size != size();
    }

    public final Set entrySet() {
        C0770HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        C0770HISPj7KHQ7 hISPj7KHQ72 = new C0770HISPj7KHQ7(this, 0);
        this.o0000OO0 = hISPj7KHQ72;
        return hISPj7KHQ72;
    }

    public final Set keySet() {
        C0439OooO00o oooO00o = this.o0000OO;
        if (oooO00o != null) {
            return oooO00o;
        }
        C0439OooO00o oooO00o2 = new C0439OooO00o(this, 2);
        this.o0000OO = oooO00o2;
        return oooO00o2;
    }

    public final void putAll(Map map) {
        DxDJysLV5r(map.size() + size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Collection values() {
        C0441OooO0OO oooO0OO = this.o0000OOO;
        if (oooO0OO != null) {
            return oooO0OO;
        }
        C0441OooO0OO oooO0OO2 = new C0441OooO0OO(this, 1);
        this.o0000OOO = oooO0OO2;
        return oooO0OO2;
    }
}
