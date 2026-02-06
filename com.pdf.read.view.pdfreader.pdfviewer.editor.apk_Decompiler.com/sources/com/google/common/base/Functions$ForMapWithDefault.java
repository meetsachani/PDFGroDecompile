package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

class Functions$ForMapWithDefault<K, V> implements C5368OooO0o, Serializable {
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
        if (!(obj instanceof Functions$ForMapWithDefault)) {
            return false;
        }
        Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
        return this.map.equals(functions$ForMapWithDefault.map) && C4651Wja3o2vx62.OooOo00(this.defaultValue, functions$ForMapWithDefault.defaultValue);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.map, this.defaultValue});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Functions.forMap(");
        sb.append(this.map);
        sb.append(", defaultValue=");
        return C0810OooO0o.OooOO0(sb, this.defaultValue, ")");
    }
}
