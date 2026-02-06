package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

final class zzfxv extends AbstractSet {
    final /* synthetic */ zzfxz zza;

    public zzfxv(zzfxz zzfxz) {
        Objects.requireNonNull(zzfxz);
        this.zza = zzfxz;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final boolean contains(Object obj) {
        return this.zza.containsKey(obj);
    }

    public final Iterator iterator() {
        zzfxz zzfxz = this.zza;
        Map zzl = zzfxz.zzl();
        return zzl != null ? zzl.keySet().iterator() : new zzfxq(zzfxz);
    }

    public final boolean remove(Object obj) {
        zzfxz zzfxz = this.zza;
        Map zzl = zzfxz.zzl();
        return zzl != null ? zzl.keySet().remove(obj) : zzfxz.zzy(obj) != zzfxz.zzd;
    }

    public final int size() {
        return this.zza.size();
    }
}
