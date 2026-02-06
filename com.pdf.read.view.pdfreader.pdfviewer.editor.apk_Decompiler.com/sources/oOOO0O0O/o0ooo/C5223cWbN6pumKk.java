package oOOO0O0O.o0Ooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C5223cWbN6pumKk implements o000OO0O {
    private transient Map<Object, Collection<Object>> asMap;
    private transient Collection<Map.Entry<Object, Object>> entries;
    private transient Set<Object> keySet;
    private transient o000OOO keys;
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

    public abstract Collection createEntries();

    public abstract Set createKeySet();

    public abstract o000OOO createKeys();

    public abstract Collection createValues();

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
        if (obj instanceof o000OO0O) {
            return asMap().equals(((o000OO0O) obj).asMap());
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

    public o000OOO keys() {
        o000OOO o000ooo = this.keys;
        if (o000ooo != null) {
            return o000ooo;
        }
        o000OOO createKeys = createKeys();
        this.keys = createKeys;
        return createKeys;
    }

    public boolean putAll(o000OO0O o000oo0o) {
        boolean z = false;
        for (Map.Entry entry : o000oo0o.entries()) {
            z |= put(entry.getKey(), entry.getValue());
        }
        return z;
    }

    public boolean remove(Object obj, Object obj2) {
        Collection collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<Object> valueIterator() {
        return new C5174OooO0oO(entries().iterator(), 1);
    }

    public Collection<Object> values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> createValues = createValues();
        this.values = createValues;
        return createValues;
    }

    public boolean putAll(Object obj, Iterable<Object> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.isEmpty() || !get(obj).addAll(collection)) {
                return false;
            }
            return true;
        }
        Iterator<Object> it2 = iterable.iterator();
        if (!it2.hasNext() || !C6887OooO0oo.OooO00o(get(obj), it2)) {
            return false;
        }
        return true;
    }
}
