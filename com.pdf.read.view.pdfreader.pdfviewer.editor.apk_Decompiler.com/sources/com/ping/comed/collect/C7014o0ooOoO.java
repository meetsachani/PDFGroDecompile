package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: com.ping.comed.collect.o0ooOoO  reason: case insensitive filesystem */
public final class C7014o0ooOoO extends C7011o00oO0o implements SortedMap {
    public final Object o0000OOo;
    public final Object o0000Oo;
    public final /* synthetic */ TreeBasedTable o0000Oo0;
    public transient SortedMap o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7014o0ooOoO(TreeBasedTable treeBasedTable, Object obj, Object obj2, Object obj3) {
        super(treeBasedTable, obj);
        this.o0000Oo0 = treeBasedTable;
        this.o0000OOo = obj2;
        this.o0000Oo = obj3;
        C6887OooO0oo.OooO(obj2 == null || obj3 == null || treeBasedTable.columnComparator().compare(obj2, obj3) <= 0);
    }

    public final SortedMap OooO00o() {
        SortedMap sortedMap = this.o0000OoO;
        Object obj = this.o0000OO;
        TreeBasedTable treeBasedTable = this.o0000Oo0;
        if (sortedMap == null || (sortedMap.isEmpty() && treeBasedTable.backingMap.containsKey(obj))) {
            this.o0000OoO = (SortedMap) treeBasedTable.backingMap.get(obj);
        }
        return this.o0000OoO;
    }

    public final boolean OyIbF7L6XB(Object obj) {
        Object obj2;
        if (obj != null) {
            TreeBasedTable treeBasedTable = this.o0000Oo0;
            Object obj3 = this.o0000OOo;
            if ((obj3 == null || treeBasedTable.columnComparator().compare(obj3, obj) <= 0) && ((obj2 = this.o0000Oo) == null || treeBasedTable.columnComparator().compare(obj2, obj) > 0)) {
                return true;
            }
        }
        return false;
    }

    public final Map R7N8DF4OVS() {
        return (SortedMap) super.R7N8DF4OVS();
    }

    public final void SJowARcXwM() {
        if (OooO00o() != null && this.o0000OoO.isEmpty()) {
            this.o0000Oo0.backingMap.remove(this.o0000OO);
            this.o0000OoO = null;
            this.o0000OO0 = null;
        }
    }

    public final Map cWbN6pumKk() {
        SortedMap OooO00o = OooO00o();
        if (OooO00o == null) {
            return null;
        }
        Object obj = this.o0000OOo;
        if (obj != null) {
            OooO00o = OooO00o.tailMap(obj);
        }
        Object obj2 = this.o0000Oo;
        return obj2 != null ? OooO00o.headMap(obj2) : OooO00o;
    }

    public final Comparator comparator() {
        return this.o0000Oo0.columnComparator();
    }

    public final boolean containsKey(Object obj) {
        return OyIbF7L6XB(obj) && super.containsKey(obj);
    }

    public final Object firstKey() {
        if (((SortedMap) super.R7N8DF4OVS()) != null) {
            return ((SortedMap) super.R7N8DF4OVS()).firstKey();
        }
        throw new NoSuchElementException();
    }

    public final SortedMap headMap(Object obj) {
        obj.getClass();
        C6887OooO0oo.OooO(OyIbF7L6XB(obj));
        return new C7014o0ooOoO(this.o0000Oo0, this.o0000OO, this.o0000OOo, obj);
    }

    public final Set keySet() {
        return new C6996OoooOOO((Map) this);
    }

    public final Object lastKey() {
        if (((SortedMap) super.R7N8DF4OVS()) != null) {
            return ((SortedMap) super.R7N8DF4OVS()).lastKey();
        }
        throw new NoSuchElementException();
    }

    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        C6887OooO0oo.OooO(OyIbF7L6XB(obj));
        return super.put(obj, obj2);
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        boolean z;
        obj.getClass();
        if (OyIbF7L6XB(obj)) {
            obj2.getClass();
            if (OyIbF7L6XB(obj2)) {
                z = true;
                C6887OooO0oo.OooO(z);
                return new C7014o0ooOoO(this.o0000Oo0, this.o0000OO, obj, obj2);
            }
        }
        z = false;
        C6887OooO0oo.OooO(z);
        return new C7014o0ooOoO(this.o0000Oo0, this.o0000OO, obj, obj2);
    }

    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        C6887OooO0oo.OooO(OyIbF7L6XB(obj));
        return new C7014o0ooOoO(this.o0000Oo0, this.o0000OO, obj, this.o0000Oo);
    }
}
