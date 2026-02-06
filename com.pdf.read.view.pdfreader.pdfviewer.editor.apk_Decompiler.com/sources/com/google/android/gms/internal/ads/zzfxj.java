package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

abstract class zzfxj implements Map.Entry {
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return zzfvm.zza(getKey(), entry.getKey()) && zzfvm.zza(getValue(), entry.getValue());
        }
    }

    public abstract Object getKey();

    public abstract Object getValue();

    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        int i = 0;
        int hashCode = key == null ? 0 : key.hashCode();
        if (value != null) {
            i = value.hashCode();
        }
        return hashCode ^ i;
    }

    public Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return C0810OooO0o.OooO0oo(String.valueOf(getKey()), d9.i.f4696b, String.valueOf(getValue()));
    }
}
