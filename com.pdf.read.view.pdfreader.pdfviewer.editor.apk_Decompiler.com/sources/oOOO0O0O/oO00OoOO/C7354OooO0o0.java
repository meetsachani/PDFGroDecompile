package oOOO0O0O.oO00OoOO;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;

/* renamed from: oOOO0O0O.oO00OoOO.OooO0o0  reason: case insensitive filesystem */
public final class C7354OooO0o0 {
    public static final C7354OooO0o0 HISPj7KHQ7 = new C7354OooO0o0();
    private final Map<C9559OooO00o, C7352OooO0Oo> filters;

    public C7354OooO0o0() {
        HashMap hashMap = new HashMap();
        this.filters = hashMap;
        C7348HISPj7KHQ7 hISPj7KHQ7 = new C7348HISPj7KHQ7(3);
        Object obj = new Object();
        C7348HISPj7KHQ7 hISPj7KHQ72 = new C7348HISPj7KHQ7(1);
        C7348HISPj7KHQ7 hISPj7KHQ73 = new C7348HISPj7KHQ7(4);
        Object obj2 = new Object();
        C7348HISPj7KHQ7 hISPj7KHQ74 = new C7348HISPj7KHQ7(0);
        Object obj3 = new Object();
        C7348HISPj7KHQ7 hISPj7KHQ75 = new C7348HISPj7KHQ7(2);
        Object obj4 = new Object();
        hashMap.put(C9559OooO00o.o000o00o, hISPj7KHQ7);
        hashMap.put(C9559OooO00o.oooo00o, hISPj7KHQ7);
        hashMap.put(C9559OooO00o.o000O, obj);
        hashMap.put(C9559OooO00o.o000OO00, obj);
        hashMap.put(C9559OooO00o.o000O0o, hISPj7KHQ72);
        hashMap.put(C9559OooO00o.o000Ooo, hISPj7KHQ72);
        hashMap.put(C9559OooO00o.o000ooo, hISPj7KHQ73);
        hashMap.put(C9559OooO00o.o000oooO, hISPj7KHQ73);
        hashMap.put(C9559OooO00o.o0000o0, obj2);
        hashMap.put(C9559OooO00o.o0000o0O, obj2);
        hashMap.put(C9559OooO00o.o0000o0o, hISPj7KHQ74);
        hashMap.put(C9559OooO00o.o0000o, hISPj7KHQ74);
        hashMap.put(C9559OooO00o.o00O0o0, obj3);
        hashMap.put(C9559OooO00o.o00O0o0O, obj3);
        hashMap.put(C9559OooO00o.o000O0oO, hISPj7KHQ75);
        hashMap.put(C9559OooO00o.o000oo0o, obj4);
    }

    public final C7352OooO0Oo HISPj7KHQ7(C9559OooO00o oooO00o) {
        C7352OooO0Oo oooO0Oo = this.filters.get(oooO00o);
        if (oooO0Oo != null) {
            return oooO0Oo;
        }
        throw new IOException("Invalid filter: " + oooO00o);
    }
}
