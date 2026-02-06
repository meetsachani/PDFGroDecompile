package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

final class zzfwt extends zzfzj {
    final /* synthetic */ zzfwv zza;

    public zzfwt(zzfwv zzfwv) {
        Objects.requireNonNull(zzfwv);
        this.zza = zzfwv;
    }

    public final boolean contains(Object obj) {
        return zzfxp.zza(this.zza.zza.entrySet(), obj);
    }

    public final Iterator iterator() {
        return new zzfwu(this.zza);
    }

    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        zzfwv zzfwv = this.zza;
        zzfxi.zzo(zzfwv.zzb, entry.getKey());
        return true;
    }

    public final Map zza() {
        return this.zza;
    }
}
