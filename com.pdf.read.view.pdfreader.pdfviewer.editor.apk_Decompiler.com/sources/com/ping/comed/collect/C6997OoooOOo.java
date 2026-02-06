package com.ping.comed.collect;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOoo.C7321DxDJysLV5r;
import oOOO0O0O.oOo00Oo0.C9772OooOOOo;
import oOOO0O0O.oOo00Oo0.C9821o0000OOo;
import oOOO0O0O.oOo00Oo0.C9828o0000o0O;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

/* renamed from: com.ping.comed.collect.OoooOOo  reason: case insensitive filesystem */
public abstract class C6997OoooOOo {
    public static final OooO0o HISPj7KHQ7;

    static {
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        oooO0o0.getClass();
        HISPj7KHQ7 = new OooO0o(oooO0o0);
    }

    public static HashMap BsUTWEAMAI(int i) {
        return new HashMap(HISPj7KHQ7(i));
    }

    public static HashMap DxDJysLV5r() {
        return new HashMap();
    }

    public static int HISPj7KHQ7(int i) {
        if (i < 3) {
            C9850o000Ooo.OyIbF7L6XB(i, "expectedSize");
            return i + 1;
        } else if (i < 1073741824) {
            return (i / 3) + i;
        } else {
            return Integer.MAX_VALUE;
        }
    }

    public static C9828o0000o0O OooO00o(Map map, OooO0OO oooO0OO) {
        oooO0OO.getClass();
        C7321DxDJysLV5r dxDJysLV5r = new C7321DxDJysLV5r(oooO0OO);
        return map instanceof SortedMap ? new C9828o0000o0O((SortedMap) map, dxDJysLV5r) : new C9828o0000o0O(map, dxDJysLV5r);
    }

    public static String OyIbF7L6XB(Map map) {
        int size = map.size();
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        C9850o000Ooo.OyIbF7L6XB(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824));
        sb.append('{');
        OooO0o oooO0o = HISPj7KHQ7;
        oooO0o.getClass();
        try {
            oooO0o.HISPj7KHQ7(sb, map.entrySet().iterator());
            sb.append('}');
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public static LinkedHashMap R7N8DF4OVS() {
        return new LinkedHashMap();
    }

    public static Object SJowARcXwM(Object obj, Map map) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static boolean Wja3o2vx62(Object obj, Collection collection) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        return collection.contains(new C9821o0000OOo(entry));
    }

    public static boolean cWbN6pumKk(Object obj, Map map) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static Map.Entry eyd3OXAZgV(Object obj, Object obj2) {
        return new ImmutableEntry(obj, obj2);
    }
}
