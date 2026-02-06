package com.ping.comed.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00OOO.OooO0OO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

class Functions$ForMapWithDefault<K, V> implements OooO0OO, Serializable {
    private static final long serialVersionUID = 0;
    final V defaultValue;
    final Map<K, ? extends V> map;

    public Functions$ForMapWithDefault(Map<K, ? extends V> map2, V v) {
        map2.getClass();
        this.map = map2;
        this.defaultValue = v;
    }

    public V apply(K k) {
        V v = this.map.get(k);
        return (v != null || this.map.containsKey(k)) ? v : this.defaultValue;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Functions$ForMapWithDefault) {
            Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
            return this.map.equals(functions$ForMapWithDefault.map) && C9591OooOO0o.OooO0oo(this.defaultValue, functions$ForMapWithDefault.defaultValue);
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.map, this.defaultValue});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("forMap(");
        sb.append(this.map);
        sb.append(", defaultValue=");
        return C0810OooO0o.OooOO0(sb, this.defaultValue, ")");
    }
}
