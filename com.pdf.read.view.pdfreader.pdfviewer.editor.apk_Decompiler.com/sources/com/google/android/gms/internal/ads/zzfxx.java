package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

final class zzfxx extends AbstractCollection {
    final /* synthetic */ zzfxz zza;

    public zzfxx(zzfxz zzfxz) {
        Objects.requireNonNull(zzfxz);
        this.zza = zzfxz;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final Iterator iterator() {
        zzfxz zzfxz = this.zza;
        Map zzl = zzfxz.zzl();
        return zzl != null ? zzl.values().iterator() : new zzfxs(zzfxz);
    }

    public final int size() {
        return this.zza.size();
    }
}
