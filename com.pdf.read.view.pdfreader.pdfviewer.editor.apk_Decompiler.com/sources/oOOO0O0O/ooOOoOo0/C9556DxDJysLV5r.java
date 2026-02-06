package oOOO0O0O.oOOoOOO0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oO00o0Oo.C7422R7N8DF4OVS;
import oOOO0O0O.oO0oOOOo.C8287eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOoOOO0.DxDJysLV5r  reason: case insensitive filesystem */
public class C9556DxDJysLV5r extends C9574Wja3o2vx62 implements C9567OooOO0 {
    private static final int MAP_THRESHOLD = 1000;
    private static final String PATH_SEPARATOR = "/";
    private boolean needToBeUpdated;
    public Map o0000OO0 = new Object();

    public static String o00ooo(C9574Wja3o2vx62 wja3o2vx62, ArrayList arrayList) {
        if (wja3o2vx62 == null) {
            return "null";
        }
        if (arrayList.contains(wja3o2vx62)) {
            return String.valueOf(wja3o2vx62.hashCode());
        }
        arrayList.add(wja3o2vx62);
        if (wja3o2vx62 instanceof C9556DxDJysLV5r) {
            StringBuilder sb = new StringBuilder("COSDictionary{");
            for (Map.Entry entry : ((C9556DxDJysLV5r) wja3o2vx62).o0000OO0.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":");
                sb.append(o00ooo((C9574Wja3o2vx62) entry.getValue(), arrayList));
                sb.append(";");
            }
            sb.append("}");
            if (wja3o2vx62 instanceof C9566OooO0oo) {
                C8287eyd3OXAZgV o0000o0 = ((C9566OooO0oo) wja3o2vx62).o0000o0();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C4651Wja3o2vx62.OooOOOO(o0000o0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                sb.append("COSStream{");
                sb.append(Arrays.hashCode(byteArray));
                sb.append("}");
                o0000o0.close();
            }
            return sb.toString();
        } else if (wja3o2vx62 instanceof C9557HISPj7KHQ7) {
            StringBuilder sb2 = new StringBuilder("COSArray{");
            Iterator it2 = ((C9557HISPj7KHQ7) wja3o2vx62).iterator();
            while (it2.hasNext()) {
                sb2.append(o00ooo((C9574Wja3o2vx62) it2.next(), arrayList));
                sb2.append(";");
            }
            sb2.append("}");
            return sb2.toString();
        } else if (!(wja3o2vx62 instanceof C9562OooO0Oo)) {
            return wja3o2vx62.toString();
        } else {
            return "COSObject{" + o00ooo(((C9562OooO0Oo) wja3o2vx62).Oooo00O(), arrayList) + "}";
        }
    }

    public Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).OooOOOo(this);
        return null;
    }

    public final void OooOOOo(C9556DxDJysLV5r dxDJysLV5r) {
        Map map = this.o0000OO0;
        if (map instanceof C7422R7N8DF4OVS) {
            if (dxDJysLV5r.o0000OO0.size() + map.size() >= 1000) {
                this.o0000OO0 = new LinkedHashMap(this.o0000OO0);
            }
        }
        this.o0000OO0.putAll(dxDJysLV5r.o0000OO0);
    }

    public final boolean OooOo0o(C9559OooO00o oooO00o) {
        return this.o0000OO0.containsKey(oooO00o);
    }

    public final boolean OooOoOO(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 OoooOoO = OoooOoO(oooO00o, (C9559OooO00o) null);
        return (OoooOoO instanceof C9576eyd3OXAZgV) && OoooOoO == C9576eyd3OXAZgV.o0000OOO;
    }

    public final C9557HISPj7KHQ7 Oooo000(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        if (o000oOoO instanceof C9557HISPj7KHQ7) {
            return (C9557HISPj7KHQ7) o000oOoO;
        }
        return null;
    }

    public final C9556DxDJysLV5r Oooo00O(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        if (o000oOoO instanceof C9556DxDJysLV5r) {
            return (C9556DxDJysLV5r) o000oOoO;
        }
        return null;
    }

    public final C9559OooO00o Oooo0o0(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        if (o000oOoO instanceof C9559OooO00o) {
            return (C9559OooO00o) o000oOoO;
        }
        return null;
    }

    public final C9574Wja3o2vx62 OoooO00(String str) {
        return o000oOoO(C9559OooO00o.OooOo0o(str));
    }

    public final C9574Wja3o2vx62 OoooOoO(C9559OooO00o oooO00o, C9559OooO00o oooO00o2) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        return (o000oOoO != null || oooO00o2 == null) ? o000oOoO : o000oOoO(oooO00o2);
    }

    public final boolean Wja3o2vx62() {
        return this.needToBeUpdated;
    }

    public final String o000000(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        if (o000oOoO instanceof C9559OooO00o) {
            return ((C9559OooO00o) o000oOoO).OooOOOo();
        }
        if (o000oOoO instanceof C9558OooO) {
            return ((C9558OooO) o000oOoO).OooOoOO();
        }
        return null;
    }

    public final String o00000o0(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        if (o000oOoO instanceof C9558OooO) {
            return ((C9558OooO) o000oOoO).OooOoOO();
        }
        return null;
    }

    public final void o0000O(C9559OooO00o oooO00o, long j) {
        o000OO(oooO00o, C9571OyIbF7L6XB.Oooo00O(j));
    }

    public final void o0000O0(C9559OooO00o oooO00o, int i) {
        o000OO(oooO00o, C9571OyIbF7L6XB.Oooo00O((long) i));
    }

    public final void o0000O0O(C9559OooO00o oooO00o, C7398eyd3OXAZgV eyd3oxazgv) {
        o000OO(oooO00o, eyd3oxazgv != null ? eyd3oxazgv.DxDJysLV5r() : null);
    }

    public final void o0000OO(C9559OooO00o oooO00o, String str) {
        o000OO(oooO00o, str != null ? new C9558OooO(str) : null);
    }

    public final void o0000OO0(C9559OooO00o oooO00o, String str) {
        o000OO(oooO00o, str != null ? C9559OooO00o.OooOo0o(str) : null);
    }

    public final void o0000oO(C9559OooO00o oooO00o) {
        this.o0000OO0.remove(oooO00o);
    }

    public final void o000OO(C9559OooO00o oooO00o, C9574Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 == null) {
            o0000oO(oooO00o);
            return;
        }
        Map map = this.o0000OO0;
        if ((map instanceof C7422R7N8DF4OVS) && map.size() >= 1000) {
            this.o0000OO0 = new LinkedHashMap(this.o0000OO0);
        }
        this.o0000OO0.put(oooO00o, wja3o2vx62);
    }

    public final C9574Wja3o2vx62 o000oOoO(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 wja3o2vx62 = (C9574Wja3o2vx62) this.o0000OO0.get(oooO00o);
        if (wja3o2vx62 instanceof C9562OooO0Oo) {
            wja3o2vx62 = ((C9562OooO0Oo) wja3o2vx62).Oooo00O();
        }
        if (wja3o2vx62 instanceof C9560OooO0O0) {
            return null;
        }
        return wja3o2vx62;
    }

    public final long o0O0O00(C9559OooO00o oooO00o) {
        C9574Wja3o2vx62 o000oOoO = o000oOoO(oooO00o);
        if (o000oOoO instanceof C9561OooO0OO) {
            return ((C9561OooO0OO) o000oOoO).Oooo000();
        }
        return -1;
    }

    public final int o0OOO0o(C9559OooO00o oooO00o, C9559OooO00o oooO00o2, int i) {
        C9574Wja3o2vx62 OoooOoO = OoooOoO(oooO00o, oooO00o2);
        return OoooOoO instanceof C9561OooO0OO ? ((C9561OooO0OO) OoooOoO).OooOoOO() : i;
    }

    public final C9574Wja3o2vx62 o0Oo0oo(C9559OooO00o oooO00o) {
        return (C9574Wja3o2vx62) this.o0000OO0.get(oooO00o);
    }

    public final String toString() {
        try {
            return o00ooo(this, new ArrayList());
        } catch (IOException e) {
            return "COSDictionary{" + e.getMessage() + "}";
        }
    }
}
