package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.o000O0Oo;

/* renamed from: com.google.common.collect.OooO0Oo  reason: case insensitive filesystem */
public final class C4888OooO0Oo extends OooO0o implements NavigableMap {
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4888OooO0Oo(AbstractMapBasedMultimap abstractMapBasedMultimap, NavigableMap navigableMap) {
        super(abstractMapBasedMultimap, navigableMap);
        this.o0000Oo0 = abstractMapBasedMultimap;
    }

    public final Set DxDJysLV5r() {
        return new C4889OooO0o0(this.o0000Oo0, OyIbF7L6XB());
    }

    public final Map.Entry OooO00o(Iterator it2) {
        if (!it2.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it2.next();
        AbstractMapBasedMultimap abstractMapBasedMultimap = this.o0000Oo0;
        Collection createCollection = abstractMapBasedMultimap.createCollection();
        createCollection.addAll((Collection) entry.getValue());
        it2.remove();
        return new ImmutableEntry(entry.getKey(), abstractMapBasedMultimap.unmodifiableCollectionSubclass(createCollection));
    }

    /* renamed from: OooO0O0 */
    public final NavigableMap OyIbF7L6XB() {
        return (NavigableMap) ((SortedMap) this.o0000OO0);
    }

    public final SortedSet SJowARcXwM() {
        return (NavigableSet) super.keySet();
    }

    public final SortedSet cWbN6pumKk() {
        return new C4889OooO0o0(this.o0000Oo0, OyIbF7L6XB());
    }

    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry ceilingEntry = OyIbF7L6XB().ceilingEntry(obj);
        if (ceilingEntry == null) {
            return null;
        }
        return R7N8DF4OVS(ceilingEntry);
    }

    public final Object ceilingKey(Object obj) {
        return OyIbF7L6XB().ceilingKey(obj);
    }

    public final NavigableSet descendingKeySet() {
        return ((C4888OooO0Oo) descendingMap()).navigableKeySet();
    }

    public final NavigableMap descendingMap() {
        return new C4888OooO0Oo(this.o0000Oo0, OyIbF7L6XB().descendingMap());
    }

    public final Map.Entry firstEntry() {
        Map.Entry firstEntry = OyIbF7L6XB().firstEntry();
        if (firstEntry == null) {
            return null;
        }
        return R7N8DF4OVS(firstEntry);
    }

    public final Map.Entry floorEntry(Object obj) {
        Map.Entry floorEntry = OyIbF7L6XB().floorEntry(obj);
        if (floorEntry == null) {
            return null;
        }
        return R7N8DF4OVS(floorEntry);
    }

    public final Object floorKey(Object obj) {
        return OyIbF7L6XB().floorKey(obj);
    }

    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    public final Map.Entry higherEntry(Object obj) {
        Map.Entry higherEntry = OyIbF7L6XB().higherEntry(obj);
        if (higherEntry == null) {
            return null;
        }
        return R7N8DF4OVS(higherEntry);
    }

    public final Object higherKey(Object obj) {
        return OyIbF7L6XB().higherKey(obj);
    }

    public final Set keySet() {
        return (NavigableSet) super.keySet();
    }

    public final Map.Entry lastEntry() {
        Map.Entry lastEntry = OyIbF7L6XB().lastEntry();
        if (lastEntry == null) {
            return null;
        }
        return R7N8DF4OVS(lastEntry);
    }

    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry lowerEntry = OyIbF7L6XB().lowerEntry(obj);
        if (lowerEntry == null) {
            return null;
        }
        return R7N8DF4OVS(lowerEntry);
    }

    public final Object lowerKey(Object obj) {
        return OyIbF7L6XB().lowerKey(obj);
    }

    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    public final Map.Entry pollFirstEntry() {
        return OooO00o(entrySet().iterator());
    }

    public final Map.Entry pollLastEntry() {
        return OooO00o(((o000O0Oo) descendingMap()).entrySet().iterator());
    }

    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    public final NavigableMap headMap(Object obj, boolean z) {
        return new C4888OooO0Oo(this.o0000Oo0, OyIbF7L6XB().headMap(obj, z));
    }

    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new C4888OooO0Oo(this.o0000Oo0, OyIbF7L6XB().subMap(obj, z, obj2, z2));
    }

    public final NavigableMap tailMap(Object obj, boolean z) {
        return new C4888OooO0Oo(this.o0000Oo0, OyIbF7L6XB().tailMap(obj, z));
    }
}
