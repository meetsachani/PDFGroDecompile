package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

final class zzgae extends zzfyv {
    private final transient zzfyt zza;
    /* access modifiers changed from: private */
    public final transient Object[] zzb;
    /* access modifiers changed from: private */
    public final transient int zzc;

    public zzgae(zzfyt zzfyt, Object[] objArr, int i, int i2) {
        this.zza = zzfyt;
        this.zzb = objArr;
        this.zzc = i2;
    }

    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.zza.get(key));
        }
    }

    public final /* synthetic */ Iterator iterator() {
        return zzd().listIterator(0);
    }

    public final int size() {
        return this.zzc;
    }

    public final int zza(Object[] objArr, int i) {
        return zzd().zza(objArr, i);
    }

    public final zzgaw zze() {
        return zzd().listIterator(0);
    }

    public final boolean zzf() {
        return true;
    }

    public final zzfyq zzi() {
        return new zzgad(this);
    }
}
