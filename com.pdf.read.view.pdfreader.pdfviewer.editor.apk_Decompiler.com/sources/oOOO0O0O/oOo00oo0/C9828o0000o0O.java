package oOOO0O0O.oOo00Oo0;

import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOoo.C7321DxDJysLV5r;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000o0O  reason: case insensitive filesystem */
public class C9828o0000o0O extends C9824o0000OoO {
    public final C7321DxDJysLV5r o0000OO;
    public final Map o0000OO0;

    public C9828o0000o0O(Map map, C7321DxDJysLV5r dxDJysLV5r) {
        map.getClass();
        this.o0000OO0 = map;
        dxDJysLV5r.getClass();
        this.o0000OO = dxDJysLV5r;
    }

    public final Set HISPj7KHQ7() {
        return new OooO(this, 2);
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final boolean containsKey(Object obj) {
        return this.o0000OO0.containsKey(obj);
    }

    public final Object get(Object obj) {
        Map map = this.o0000OO0;
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return this.o0000OO.o0000OO0.apply(obj2);
        }
        return null;
    }

    public final Set keySet() {
        return this.o0000OO0.keySet();
    }

    public final Object remove(Object obj) {
        Map map = this.o0000OO0;
        if (!map.containsKey(obj)) {
            return null;
        }
        return this.o0000OO.o0000OO0.apply(map.remove(obj));
    }

    public final int size() {
        return this.o0000OO0.size();
    }
}
