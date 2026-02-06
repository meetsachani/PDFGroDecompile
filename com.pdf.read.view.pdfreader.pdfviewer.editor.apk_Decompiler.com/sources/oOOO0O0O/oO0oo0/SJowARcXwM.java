package oOOO0O0O.oO0oO0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0OOO0o.C3456OooO0o0;
import oOOO0O0O.o0OOO0o.OooO0OO;
import oOOO0O0O.o0OOO0o.OooO0o;
import oOOO0O0O.o0OOO0o.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

public abstract class SJowARcXwM implements Map, C8271HISPj7KHQ7 {
    @Nullable
    private volatile Set<Object> _keys;
    @Nullable
    private volatile Collection<Object> _values;

    public abstract int HISPj7KHQ7();

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean containsValue(Object obj) {
        Set<Map.Entry> entrySet = entrySet();
        if (entrySet.isEmpty()) {
            return false;
        }
        for (Map.Entry value : entrySet) {
            if (C8255OooO0o0.OooO0o(value.getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    public final Set entrySet() {
        return new OooO0OO((eyd3OXAZgV) this);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (HISPj7KHQ7() != map.size()) {
            return false;
        }
        Iterable<Map.Entry> entrySet = map.entrySet();
        if ((entrySet instanceof Collection) && ((Collection) entrySet).isEmpty()) {
            return true;
        }
        for (Map.Entry entry : entrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (C8255OooO0o0.OooO0o(value, obj2) && (obj2 != null || containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return entrySet().hashCode();
    }

    public final boolean isEmpty() {
        return HISPj7KHQ7() == 0;
    }

    public final Set keySet() {
        return new C3456OooO0o0((eyd3OXAZgV) this);
    }

    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ int size() {
        return HISPj7KHQ7();
    }

    public final String toString() {
        return OooOO0.o0000O0O(entrySet(), ", ", "{", "}", new com.moloco.sdk.acm.db.eyd3OXAZgV(this, 29), 24);
    }

    public final Collection values() {
        return new OooO0o((eyd3OXAZgV) this);
    }
}
