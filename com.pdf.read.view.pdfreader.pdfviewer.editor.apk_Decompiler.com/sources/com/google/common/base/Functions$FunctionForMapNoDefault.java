package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class Functions$FunctionForMapNoDefault<K, V> implements C5368OooO0o, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    public Functions$FunctionForMapNoDefault(Map<K, V> map2) {
        map2.getClass();
        this.map = map2;
    }

    public V apply(K k) {
        V v = this.map.get(k);
        C5505OooOOO0.Oooo0o0(k, "Key '%s' not present in map", v != null || this.map.containsKey(k));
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
        return "Functions.forMap(" + this.map + ")";
    }
}
