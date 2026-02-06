package oOOO0O0O.o00oOo0O;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00oOo0O.OooO0o0  reason: case insensitive filesystem */
public final class C3136OooO0o0 implements Iterable, C8271HISPj7KHQ7 {
    public static final C3136OooO0o0 o0000OO0 = new C3136OooO0o0(HISPj7KHQ7.BsUTWEAMAI());
    /* access modifiers changed from: private */
    public final Map<String, Object> entries;

    public C3136OooO0o0(Map map) {
        this.entries = map;
    }

    public final Map DxDJysLV5r() {
        if (this.entries.isEmpty()) {
            return HISPj7KHQ7.BsUTWEAMAI();
        }
        Map<String, Object> map = this.entries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, Object>> it2 = map.entrySet().iterator();
        if (!it2.hasNext()) {
            return linkedHashMap;
        }
        C2371HISPj7KHQ7.OooOo00(it2.next().getValue());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3136OooO0o0) && C8255OooO0o0.OooO0o(this.entries, ((C3136OooO0o0) obj).entries);
    }

    public final int hashCode() {
        return this.entries.hashCode();
    }

    public final Iterator iterator() {
        Map<String, Object> map = this.entries;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry next : map.entrySet()) {
            C2371HISPj7KHQ7.OooOo00(next.getValue());
            arrayList.add(new Pair((String) next.getKey(), null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return C3038OoooO.OooO0oO(new StringBuilder("Parameters(entries="), this.entries, ')');
    }
}
