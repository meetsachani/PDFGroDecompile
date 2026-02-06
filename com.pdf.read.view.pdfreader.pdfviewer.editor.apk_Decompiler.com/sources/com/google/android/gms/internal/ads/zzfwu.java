package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

final class zzfwu implements Iterator {
    final Iterator zza;
    Collection zzb;
    final /* synthetic */ zzfwv zzc;

    public zzfwu(zzfwv zzfwv) {
        Objects.requireNonNull(zzfwv);
        this.zzc = zzfwv;
        this.zza = zzfwv.zza.entrySet().iterator();
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        this.zzb = (Collection) entry.getValue();
        return this.zzc.zza(entry);
    }

    public final void remove() {
        zzfvp.zzm(this.zzb != null, "no calls to next() since the last call to remove()");
        this.zza.remove();
        zzfxi zzfxi = this.zzc.zzb;
        zzfxi.zzb = zzfxi.zzb - this.zzb.size();
        this.zzb.clear();
        this.zzb = null;
    }
}
