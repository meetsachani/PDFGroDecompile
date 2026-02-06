package oOOO0O0O.oO00Ooo;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oO00o0.HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00Ooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7383OyIbF7L6XB implements C7398eyd3OXAZgV {
    private final C7382OooO0O0 cache;
    private final Map<C9559OooO00o, SoftReference<Object>> directFontCache;
    private final C9556DxDJysLV5r resources;

    public C7383OyIbF7L6XB() {
        this.directFontCache = new HashMap();
        this.resources = new C9556DxDJysLV5r();
        this.cache = null;
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        return this.resources;
    }

    public final C9559OooO00o HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        C9559OooO00o oooO00o;
        String cWbN6pumKk;
        C9559OooO00o oooO00o2 = C9559OooO00o.oo0O;
        C9556DxDJysLV5r Oooo00O = this.resources.Oooo00O(oooO00o2);
        if (Oooo00O != null) {
            C9574Wja3o2vx62 DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
            boolean containsValue = Oooo00O.o0000OO0.containsValue(DxDJysLV5r);
            if (!containsValue && (DxDJysLV5r instanceof C9562OooO0Oo)) {
                containsValue = Oooo00O.o0000OO0.containsValue(((C9562OooO0Oo) DxDJysLV5r).Oooo00O());
            }
            if (containsValue) {
                C9574Wja3o2vx62 DxDJysLV5r2 = hISPj7KHQ7.DxDJysLV5r();
                for (Map.Entry entry : Oooo00O.o0000OO0.entrySet()) {
                    Object value = entry.getValue();
                    if (value.equals(DxDJysLV5r2) || ((value instanceof C9562OooO0Oo) && ((C9562OooO0Oo) value).Oooo00O().equals(DxDJysLV5r2))) {
                        return (C9559OooO00o) entry.getKey();
                    }
                }
                return null;
            }
        }
        if (Oooo00O != null && C9559OooO00o.o000o0O0.equals(oooO00o2)) {
            for (Map.Entry entry2 : Oooo00O.o0000OO0.entrySet()) {
                if ((entry2.getValue() instanceof C9562OooO0Oo) && hISPj7KHQ7.DxDJysLV5r() == ((C9562OooO0Oo) entry2.getValue()).Oooo00O()) {
                    return (C9559OooO00o) entry2.getKey();
                }
            }
        }
        C9556DxDJysLV5r Oooo00O2 = this.resources.Oooo00O(oooO00o2);
        if (Oooo00O2 == null) {
            oooO00o = C9559OooO00o.OooOo0o("Im1");
        } else {
            int size = Oooo00O2.o0000OO0.keySet().size();
            do {
                size++;
                cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(size, "Im");
            } while (Oooo00O2.o0000OO0.containsKey(C9559OooO00o.OooOo0o(cWbN6pumKk)));
            oooO00o = C9559OooO00o.OooOo0o(cWbN6pumKk);
        }
        C9556DxDJysLV5r Oooo00O3 = this.resources.Oooo00O(oooO00o2);
        if (Oooo00O3 == null) {
            Oooo00O3 = new C9556DxDJysLV5r();
            this.resources.o000OO(oooO00o2, Oooo00O3);
        }
        Oooo00O3.o0000O0O(oooO00o, hISPj7KHQ7);
        return oooO00o;
    }

    public C7383OyIbF7L6XB(C9556DxDJysLV5r dxDJysLV5r, C7382OooO0O0 oooO0O0) {
        this.directFontCache = new HashMap();
        if (dxDJysLV5r != null) {
            this.resources = dxDJysLV5r;
            this.cache = oooO0O0;
            return;
        }
        throw new IllegalArgumentException("resourceDictionary is null");
    }
}
