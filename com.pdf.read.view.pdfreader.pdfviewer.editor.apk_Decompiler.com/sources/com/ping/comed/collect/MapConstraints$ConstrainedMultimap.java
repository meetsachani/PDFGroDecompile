package com.ping.comed.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9786Oooo;
import oOOO0O0O.oOo00Oo0.C9816o000000o;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o00000OO;

class MapConstraints$ConstrainedMultimap<K, V> extends C9786Oooo implements Serializable {
    transient Map<K, Collection<V>> asMap;
    final C9816o000000o constraint;
    final C9832o0000oOO delegate;
    transient Collection<Map.Entry<K, V>> entries;

    public MapConstraints$ConstrainedMultimap(C9832o0000oOO o0000ooo, C9816o000000o o000000o) {
        o0000ooo.getClass();
        this.delegate = o0000ooo;
        o000000o.getClass();
        this.constraint = o000000o;
    }

    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.asMap;
        if (map != null) {
            return map;
        }
        C6986Oooo0OO oooo0OO = new C6986Oooo0OO(this, this.delegate.asMap());
        this.asMap = oooo0OO;
        return oooo0OO;
    }

    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.entries;
        if (collection == null) {
            Collection entries2 = this.delegate.entries();
            C9816o000000o o000000o = this.constraint;
            collection = entries2 instanceof Set ? new o00000OO((Set) entries2, o000000o, 1) : new o00000OO(entries2, o000000o, 1);
            this.entries = collection;
        }
        return collection;
    }

    public Collection<V> get(K k) {
        return C9850o000Ooo.OooO0O0(this.delegate.get(k), new C6988Oooo0o0(this, k));
    }

    public boolean put(K k, V v) {
        this.constraint.checkKeyValue(k, v);
        return this.delegate.put(k, v);
    }

    public boolean putAll(K k, Iterable<? extends V> iterable) {
        C9832o0000oOO o0000ooo = this.delegate;
        C9816o000000o o000000o = this.constraint;
        ArrayList<Object> OooO = C9850o000Ooo.OooO(iterable);
        for (Object checkKeyValue : OooO) {
            o000000o.checkKeyValue(k, checkKeyValue);
        }
        return o0000ooo.putAll(k, OooO);
    }

    public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
        C9832o0000oOO o0000ooo = this.delegate;
        C9816o000000o o000000o = this.constraint;
        ArrayList<Object> OooO = C9850o000Ooo.OooO(iterable);
        for (Object checkKeyValue : OooO) {
            o000000o.checkKeyValue(k, checkKeyValue);
        }
        return o0000ooo.replaceValues(k, OooO);
    }

    public C9832o0000oOO delegate() {
        return this.delegate;
    }

    public boolean putAll(C9832o0000oOO o0000ooo) {
        boolean z = false;
        for (Map.Entry entry : o0000ooo.entries()) {
            z |= put(entry.getKey(), entry.getValue());
        }
        return z;
    }
}
