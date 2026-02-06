package oOOO0O0O.o00o0Oo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o {
    private final Object lock = new Object();
    private final Map<C2904OyIbF7L6XB, C2809OooO0o0> runs = new LinkedHashMap();

    public final C2809OooO0o0 DxDJysLV5r(C2904OyIbF7L6XB oyIbF7L6XB) {
        C2809OooO0o0 oooO0o0;
        synchronized (this.lock) {
            try {
                Map<C2904OyIbF7L6XB, C2809OooO0o0> map = this.runs;
                C2809OooO0o0 oooO0o02 = map.get(oyIbF7L6XB);
                if (oooO0o02 == null) {
                    oooO0o02 = new C2809OooO0o0(oyIbF7L6XB);
                    map.put(oyIbF7L6XB, oooO0o02);
                }
                oooO0o0 = oooO0o02;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0o0;
    }

    public final boolean HISPj7KHQ7(C2904OyIbF7L6XB oyIbF7L6XB) {
        boolean containsKey;
        synchronized (this.lock) {
            containsKey = this.runs.containsKey(oyIbF7L6XB);
        }
        return containsKey;
    }

    public final List Wja3o2vx62(String str) {
        List o0000oo0;
        C8255OooO0o0.OooOOO0(str, "workSpecId");
        synchronized (this.lock) {
            try {
                Map<C2904OyIbF7L6XB, C2809OooO0o0> map = this.runs;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry next : map.entrySet()) {
                    if (C8255OooO0o0.OooO0o(((C2904OyIbF7L6XB) next.getKey()).Wja3o2vx62(), str)) {
                        linkedHashMap.put(next.getKey(), next.getValue());
                    }
                }
                for (C2904OyIbF7L6XB remove : linkedHashMap.keySet()) {
                    this.runs.remove(remove);
                }
                o0000oo0 = OooOO0.o0000oo0(linkedHashMap.values());
            } finally {
            }
        }
        return o0000oo0;
    }

    public final C2809OooO0o0 eyd3OXAZgV(C2904OyIbF7L6XB oyIbF7L6XB) {
        C2809OooO0o0 remove;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "id");
        synchronized (this.lock) {
            remove = this.runs.remove(oyIbF7L6XB);
        }
        return remove;
    }
}
