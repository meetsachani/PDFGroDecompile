package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9796OoooO0;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

/* renamed from: com.ping.comed.collect.OooOOoo  reason: case insensitive filesystem */
public abstract class C6971OooOOoo extends C9796OoooO0 implements Map {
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
        o0OOO0o.Wja3o2vx62(entrySet().iterator());
    }

    public boolean standardContainsKey(Object obj) {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return o0OOO0o.eyd3OXAZgV(obj, o0OOO0o.R7N8DF4OVS(entrySet().iterator(), Maps$EntryFunction.KEY));
    }

    public boolean standardContainsValue(Object obj) {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        return o0OOO0o.eyd3OXAZgV(obj, o0OOO0o.R7N8DF4OVS(entrySet().iterator(), Maps$EntryFunction.VALUE));
    }

    public boolean standardEquals(Object obj) {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public int standardHashCode() {
        return C9850o000Ooo.OooO0oo(entrySet());
    }

    public boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    public void standardPutAll(Map<Object, Object> map) {
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        for (Map.Entry next : map.entrySet()) {
            put(next.getKey(), next.getValue());
        }
    }

    public Object standardRemove(Object obj) {
        Iterator<Map.Entry<Object, Object>> it2 = entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            if (C9591OooOO0o.OooO0oo(next.getKey(), obj)) {
                Object value = next.getValue();
                it2.remove();
                return value;
            }
        }
        return null;
    }

    public String standardToString() {
        return C6997OoooOOo.OyIbF7L6XB(this);
    }

    public Collection<Object> values() {
        return delegate().values();
    }
}
