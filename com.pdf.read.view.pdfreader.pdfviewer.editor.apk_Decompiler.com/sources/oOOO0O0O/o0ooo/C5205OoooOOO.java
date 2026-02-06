package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooo.OoooOOO  reason: case insensitive filesystem */
public abstract class C5205OoooOOO extends C5209OoooOoo implements Map {
    public void clear() {
        delegate().clear();
    }

    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    public abstract Map delegate();

    public Set<Map.Entry<Object, Object>> entrySet() {
        return delegate().entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public Object get(Object obj) {
        return delegate().get(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<Object> keySet() {
        return delegate().keySet();
    }

    public Object put(Object obj, Object obj2) {
        return delegate().put(obj, obj2);
    }

    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    public Object remove(Object obj) {
        return delegate().remove(obj);
    }

    public int size() {
        return delegate().size();
    }

    public void standardClear() {
        C6887OooO0oo.OooOo00(entrySet().iterator());
    }

    public boolean standardContainsKey(Object obj) {
        return C6887OooO0oo.OooOo0(obj, new o00O0000(entrySet().iterator(), 0));
    }

    public boolean standardContainsValue(Object obj) {
        return C6887OooO0oo.OooOo0(obj, new C5174OooO0oO(entrySet().iterator(), 1));
    }

    public boolean standardEquals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public int standardHashCode() {
        return C4924OoooOoO.OooO0Oo(entrySet());
    }

    public boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    public void standardPutAll(Map<Object, Object> map) {
        for (Map.Entry next : map.entrySet()) {
            put(next.getKey(), next.getValue());
        }
    }

    public Object standardRemove(Object obj) {
        Iterator<Map.Entry<Object, Object>> it2 = entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            if (C4651Wja3o2vx62.OooOo00(next.getKey(), obj)) {
                Object value = next.getValue();
                it2.remove();
                return value;
            }
        }
        return null;
    }

    public String standardToString() {
        return C4924OoooOoO.OooOo00(this);
    }

    public Collection<Object> values() {
        return delegate().values();
    }
}
