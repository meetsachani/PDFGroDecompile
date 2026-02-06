package com.ping.comed.base;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0OO;

class Functions$FunctionForMapNoDefault<K, V> implements OooO0OO, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    public Functions$FunctionForMapNoDefault(Map<K, V> map2) {
        map2.getClass();
        this.map = map2;
    }

    public V apply(K k) {
        V v = this.map.get(k);
        C6887OooO0oo.OooOO0O(v != null || this.map.containsKey(k), "Key '%s' not present in map", k);
        return v;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) obj).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        return "forMap(" + this.map + ")";
    }
}
