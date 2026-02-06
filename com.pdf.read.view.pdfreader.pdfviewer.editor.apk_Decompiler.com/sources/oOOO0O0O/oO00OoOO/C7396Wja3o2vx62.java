package oOOO0O0O.oO00OooO;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9558OooO;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import oOOO0O0O.oOOoOOO0.C9576eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO00OooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7396Wja3o2vx62 implements Map {
    private final Map<Object, Object> actuals;
    private final C9556DxDJysLV5r map;

    public C7396Wja3o2vx62(HashMap hashMap, C9556DxDJysLV5r dxDJysLV5r) {
        this.actuals = hashMap;
        this.map = dxDJysLV5r;
    }

    public static C7396Wja3o2vx62 HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r) {
        Object obj;
        if (dxDJysLV5r == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (C9559OooO00o oooO00o : dxDJysLV5r.o0000OO0.keySet()) {
            C9574Wja3o2vx62 o000oOoO = dxDJysLV5r.o000oOoO(oooO00o);
            if (o000oOoO instanceof C9558OooO) {
                obj = ((C9558OooO) o000oOoO).OooOoOO();
            } else if (o000oOoO instanceof C9571OyIbF7L6XB) {
                obj = Integer.valueOf(((C9571OyIbF7L6XB) o000oOoO).OooOoOO());
            } else if (o000oOoO instanceof C9559OooO00o) {
                obj = ((C9559OooO00o) o000oOoO).OooOOOo();
            } else if (o000oOoO instanceof C9572R7N8DF4OVS) {
                obj = Float.valueOf(((C9572R7N8DF4OVS) o000oOoO).OooOOOo());
            } else if (o000oOoO instanceof C9576eyd3OXAZgV) {
                obj = ((C9576eyd3OXAZgV) o000oOoO).OooOOOo() ? Boolean.TRUE : Boolean.FALSE;
            } else {
                throw new IOException("Error:unknown type of object to convert:" + o000oOoO);
            }
            hashMap.put(oooO00o.OooOOOo(), obj);
        }
        return new C7396Wja3o2vx62(hashMap, dxDJysLV5r);
    }

    public final void clear() {
        this.map.o0000OO0.clear();
        this.actuals.clear();
    }

    public final boolean containsKey(Object obj) {
        return this.actuals.containsKey(obj);
    }

    public final boolean containsValue(Object obj) {
        return this.actuals.containsValue(obj);
    }

    public final Set entrySet() {
        return Collections.unmodifiableSet(this.actuals.entrySet());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7396Wja3o2vx62) {
            return ((C7396Wja3o2vx62) obj).map.equals(this.map);
        }
        return false;
    }

    public final Object get(Object obj) {
        return this.actuals.get(obj);
    }

    public final int hashCode() {
        return this.map.hashCode();
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Set keySet() {
        return this.actuals.keySet();
    }

    public final Object put(Object obj, Object obj2) {
        this.map.o000OO(C9559OooO00o.OooOo0o((String) obj), ((C7398eyd3OXAZgV) obj2).DxDJysLV5r());
        return this.actuals.put(obj, obj2);
    }

    public final void putAll(Map map2) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    public final Object remove(Object obj) {
        this.map.o0000oO(C9559OooO00o.OooOo0o((String) obj));
        return this.actuals.remove(obj);
    }

    public final int size() {
        return this.map.o0000OO0.size();
    }

    public final String toString() {
        return this.actuals.toString();
    }

    public final Collection values() {
        return this.actuals.values();
    }
}
