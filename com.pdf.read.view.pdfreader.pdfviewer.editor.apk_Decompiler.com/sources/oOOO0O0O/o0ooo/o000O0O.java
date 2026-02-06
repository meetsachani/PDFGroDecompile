package oOOO0O0O.o0Ooo;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

public class o000O0O extends C5256o000OoO {
    public final SJowARcXwM o0000OO;
    public final Map o0000OO0;

    public o000O0O(Map map, SJowARcXwM sJowARcXwM) {
        map.getClass();
        this.o0000OO0 = map;
        sJowARcXwM.getClass();
        this.o0000OO = sJowARcXwM;
    }

    public final Iterator HISPj7KHQ7() {
        Iterator it2 = this.o0000OO0.entrySet().iterator();
        SJowARcXwM sJowARcXwM = this.o0000OO;
        sJowARcXwM.getClass();
        return new o000000O(it2, new C5241o0000oOO(sJowARcXwM));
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
            return ((C5368OooO0o) this.o0000OO.o0000OO).apply(obj2);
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
        return ((C5368OooO0o) this.o0000OO.o0000OO).apply(map.remove(obj));
    }

    public final int size() {
        return this.o0000OO0.size();
    }

    public final Collection values() {
        return new o000O0((Map) this);
    }
}
