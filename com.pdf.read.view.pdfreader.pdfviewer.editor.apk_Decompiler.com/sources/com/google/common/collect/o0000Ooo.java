package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0O0o0.Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5256o000OoO;

public class o0000Ooo extends C5256o000OoO {
    public Map o0000OO;
    public final Object o0000OO0;
    public final /* synthetic */ StandardTable o0000OOO;

    public o0000Ooo(StandardTable standardTable, Object obj) {
        this.o0000OOO = standardTable;
        obj.getClass();
        this.o0000OO0 = obj;
    }

    public void BsUTWEAMAI() {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        if (map != null && map.isEmpty()) {
            this.o0000OOO.backingMap.remove(this.o0000OO0);
            this.o0000OO = null;
        }
    }

    public Map DxDJysLV5r() {
        return this.o0000OOO.backingMap.get(this.o0000OO0);
    }

    public final Iterator HISPj7KHQ7() {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        return map == null ? Iterators$EmptyModifiableIterator.INSTANCE : new Wja3o2vx62(this, map.entrySet().iterator(), 1);
    }

    public final void R7N8DF4OVS() {
        Map map = this.o0000OO;
        if (map == null || (map.isEmpty() && this.o0000OOO.backingMap.containsKey(this.o0000OO0))) {
            this.o0000OO = DxDJysLV5r();
        }
    }

    public final void clear() {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        if (map != null) {
            map.clear();
        }
        BsUTWEAMAI();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r1.o0000OO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean containsKey(java.lang.Object r2) {
        /*
            r1 = this;
            r1.R7N8DF4OVS()
            if (r2 == 0) goto L_0x0011
            java.util.Map r0 = r1.o0000OO
            if (r0 == 0) goto L_0x0011
            boolean r2 = com.google.common.collect.C4924OoooOoO.OooOOo0(r2, r0)
            if (r2 == 0) goto L_0x0011
            r2 = 1
            goto L_0x0012
        L_0x0011:
            r2 = 0
        L_0x0012:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.o0000Ooo.containsKey(java.lang.Object):boolean");
    }

    public final Object get(Object obj) {
        Map map;
        R7N8DF4OVS();
        if (obj == null || (map = this.o0000OO) == null) {
            return null;
        }
        return C4924OoooOoO.OooOOo(obj, map);
    }

    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        Map map = this.o0000OO;
        return (map == null || map.isEmpty()) ? this.o0000OOO.put(this.o0000OO0, obj, obj2) : this.o0000OO.put(obj, obj2);
    }

    public final Object remove(Object obj) {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        Object obj2 = null;
        if (map == null) {
            return null;
        }
        try {
            obj2 = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
        }
        BsUTWEAMAI();
        return obj2;
    }

    public final int size() {
        R7N8DF4OVS();
        Map map = this.o0000OO;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
