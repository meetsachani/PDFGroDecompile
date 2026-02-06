package com.ping.comed.collect;

import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9824o0000OoO;
import oOOO0O0O.oOo00Oo0.OooO;

/* renamed from: com.ping.comed.collect.o00oO0o  reason: case insensitive filesystem */
public class C7011o00oO0o extends C9824o0000OoO {
    public final Object o0000OO;
    public Map o0000OO0;
    public final /* synthetic */ StandardTable o0000OOO;

    public C7011o00oO0o(StandardTable standardTable, Object obj) {
        this.o0000OOO = standardTable;
        obj.getClass();
        this.o0000OO = obj;
    }

    public final Set HISPj7KHQ7() {
        return new OooO(this, 4);
    }

    public Map R7N8DF4OVS() {
        Map map = this.o0000OO0;
        if (map != null && (!map.isEmpty() || !this.o0000OOO.backingMap.containsKey(this.o0000OO))) {
            return this.o0000OO0;
        }
        Map cWbN6pumKk = cWbN6pumKk();
        this.o0000OO0 = cWbN6pumKk;
        return cWbN6pumKk;
    }

    public void SJowARcXwM() {
        if (R7N8DF4OVS() != null && this.o0000OO0.isEmpty()) {
            this.o0000OOO.backingMap.remove(this.o0000OO);
            this.o0000OO0 = null;
        }
    }

    public Map cWbN6pumKk() {
        return this.o0000OOO.backingMap.get(this.o0000OO);
    }

    public final void clear() {
        Map R7N8DF4OVS = R7N8DF4OVS();
        if (R7N8DF4OVS != null) {
            R7N8DF4OVS.clear();
        }
        SJowARcXwM();
    }

    public boolean containsKey(Object obj) {
        Map R7N8DF4OVS = R7N8DF4OVS();
        return (obj == null || R7N8DF4OVS == null || !C6997OoooOOo.cWbN6pumKk(obj, R7N8DF4OVS)) ? false : true;
    }

    public final Object get(Object obj) {
        Map R7N8DF4OVS = R7N8DF4OVS();
        if (obj == null || R7N8DF4OVS == null) {
            return null;
        }
        return C6997OoooOOo.SJowARcXwM(obj, R7N8DF4OVS);
    }

    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        Map map = this.o0000OO0;
        return (map == null || map.isEmpty()) ? this.o0000OOO.put(this.o0000OO, obj, obj2) : this.o0000OO0.put(obj, obj2);
    }

    public final Object remove(Object obj) {
        Map R7N8DF4OVS = R7N8DF4OVS();
        Object obj2 = null;
        if (R7N8DF4OVS == null) {
            return null;
        }
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        try {
            obj2 = R7N8DF4OVS.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
        }
        SJowARcXwM();
        return obj2;
    }
}
