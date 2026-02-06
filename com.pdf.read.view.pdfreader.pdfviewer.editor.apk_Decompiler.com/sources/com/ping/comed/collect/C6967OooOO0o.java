package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.R7N8DF4OVS;
import oOOO0O0O.oOo00Oo0.o000;
import oOOO0O0O.oOo00Oo0.o000O0O0;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

/* renamed from: com.ping.comed.collect.OooOO0o  reason: case insensitive filesystem */
public abstract class C6967OooOO0o implements C9832o0000oOO {
    private transient Map<Object, Collection<Object>> asMap;
    private transient Collection<Map.Entry<Object, Object>> entries;
    private transient Set<Object> keySet;
    private transient o000 keys;
    private transient Collection<Object> values;

    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> createAsMap = createAsMap();
        this.asMap = createAsMap;
        return createAsMap;
    }

    public boolean containsEntry(Object obj, Object obj2) {
        Collection collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean containsValue(Object obj) {
        for (Collection<Object> contains : asMap().values()) {
            if (contains.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public Collection<Map.Entry<Object, Object>> createEntries() {
        return this instanceof o000O0O0 ? new R7N8DF4OVS(this, 0) : new R7N8DF4OVS(this, 0);
    }

    public Set<Object> createKeySet() {
        return new C6996OoooOOO((Map) asMap());
    }

    public o000 createKeys() {
        return new C6998OoooOo0(this);
    }

    public Collection<Object> createValues() {
        return new R7N8DF4OVS(this, 1);
    }

    public Collection entries() {
        Collection<Map.Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<Object, Object>> createEntries = createEntries();
        this.entries = createEntries;
        return createEntries;
    }

    public abstract Iterator entryIterator();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9832o0000oOO) {
            return asMap().equals(((C9832o0000oOO) obj).asMap());
        }
        return false;
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> createKeySet = createKeySet();
        this.keySet = createKeySet;
        return createKeySet;
    }

    public o000 keys() {
        o000 o000 = this.keys;
        if (o000 != null) {
            return o000;
        }
        o000 createKeys = createKeys();
        this.keys = createKeys;
        return createKeys;
    }

    public boolean putAll(Object obj, Iterable<Object> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it2 = iterable.iterator();
        return it2.hasNext() && o0OOO0o.HISPj7KHQ7(get(obj), it2);
    }

    public boolean remove(Object obj, Object obj2) {
        Collection collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<Object> valueIterator() {
        Iterator it2 = entries().iterator();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return o0OOO0o.R7N8DF4OVS(it2, Maps$EntryFunction.VALUE);
    }

    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> createValues = createValues();
        this.values = createValues;
        return createValues;
    }

    public boolean putAll(C9832o0000oOO o0000ooo) {
        boolean z = false;
        for (Map.Entry entry : o0000ooo.entries()) {
            z |= put(entry.getKey(), entry.getValue());
        }
        return z;
    }
}
