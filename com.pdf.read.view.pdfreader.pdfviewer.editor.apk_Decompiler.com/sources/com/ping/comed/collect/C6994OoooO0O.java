package com.ping.comed.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9768OooO0o0;
import oOOO0O0O.oOo00Oo0.C9819o00000oO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

/* renamed from: com.ping.comed.collect.OoooO0O  reason: case insensitive filesystem */
public class C6994OoooO0O extends AbstractCollection {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6994OoooO0O(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void clear() {
        switch (this.o0000OO0) {
            case 0:
                ((MapMakerInternalMap) this.o0000OO).clear();
                return;
            case 1:
                ((Map) this.o0000OO).clear();
                return;
            default:
                ((C9768OooO0o0) this.o0000OO).clear();
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((MapMakerInternalMap) this.o0000OO).containsValue(obj);
            case 1:
                return ((Map) this.o0000OO).containsValue(obj);
            default:
                return ((C9768OooO0o0) this.o0000OO).containsValue(obj);
        }
    }

    public boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                return ((MapMakerInternalMap) this.o0000OO).isEmpty();
            case 1:
                return ((Map) this.o0000OO).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    public final Iterator iterator() {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return new C9819o00000oO((MapMakerInternalMap) obj, 2);
            case 1:
                Iterator it2 = ((Map) obj).entrySet().iterator();
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                return o0OOO0o.R7N8DF4OVS(it2, Maps$EntryFunction.VALUE);
            default:
                return ((C9768OooO0o0) obj).valuesIterator();
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    Map map = (Map) this.o0000OO;
                    for (Map.Entry entry : map.entrySet()) {
                        if (C9591OooOO0o.OooO0oo(obj, entry.getValue())) {
                            map.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    public boolean removeAll(Collection collection) {
        switch (this.o0000OO0) {
            case 1:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = (Map) this.o0000OO;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    public boolean retainAll(Collection collection) {
        switch (this.o0000OO0) {
            case 1:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = (Map) this.o0000OO;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                return ((MapMakerInternalMap) this.o0000OO).size();
            case 1:
                return ((Map) this.o0000OO).size();
            default:
                return ((C9768OooO0o0) this.o0000OO).size();
        }
    }

    public C6994OoooO0O(Map map) {
        this.o0000OO0 = 1;
        map.getClass();
        this.o0000OO = map;
    }
}
