package com.google.android.gms.internal.ads;

import java.util.Iterator;

final class zzgok implements Iterator {
    private final Iterator zza;
    private final Iterator zzb;

    public /* synthetic */ zzgok(Iterator it2, Iterator it3, zzgol zzgol) {
        this.zza = it2;
        this.zzb = it3;
    }

    public final boolean hasNext() {
        return this.zza.hasNext() || this.zzb.hasNext();
    }

    public final Object next() {
        Iterator it2 = this.zza;
        return it2.hasNext() ? it2.next() : this.zzb.next();
    }
}
