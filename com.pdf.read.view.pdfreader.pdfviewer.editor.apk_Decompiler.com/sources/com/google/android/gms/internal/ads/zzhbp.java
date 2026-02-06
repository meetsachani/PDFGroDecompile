package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

final class zzhbp implements Map.Entry, Comparable {
    final /* synthetic */ zzhbt zza;
    private final Comparable zzb;
    private Object zzc;

    public zzhbp(zzhbt zzhbt, Comparable comparable, Object obj) {
        Objects.requireNonNull(zzhbt);
        this.zza = zzhbt;
        this.zzb = comparable;
        this.zzc = obj;
    }

    private static final boolean zzb(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.zzb.compareTo(((zzhbp) obj).zzb);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return zzb(this.zzb, entry.getKey()) && zzb(this.zzc, entry.getValue());
    }

    public final /* synthetic */ Object getKey() {
        return this.zzb;
    }

    public final Object getValue() {
        return this.zzc;
    }

    public final int hashCode() {
        Comparable comparable = this.zzb;
        int i = 0;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.zzc;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode ^ i;
    }

    public final Object setValue(Object obj) {
        this.zza.zzo();
        Object obj2 = this.zzc;
        this.zzc = obj;
        return obj2;
    }

    public final String toString() {
        return C0810OooO0o.OooO0oo(String.valueOf(this.zzb), d9.i.f4696b, String.valueOf(this.zzc));
    }

    public final Comparable zza() {
        return this.zzb;
    }
}
