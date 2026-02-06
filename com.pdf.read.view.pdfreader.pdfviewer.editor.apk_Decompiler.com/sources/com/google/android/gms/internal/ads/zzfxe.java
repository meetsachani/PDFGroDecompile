package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

class zzfxe implements Iterator {
    final Iterator zza;
    final Collection zzb;
    final /* synthetic */ zzfxf zzc;

    public zzfxe(zzfxf zzfxf) {
        Iterator it2;
        Objects.requireNonNull(zzfxf);
        this.zzc = zzfxf;
        Collection collection = zzfxf.zzb;
        this.zzb = collection;
        if (collection instanceof List) {
            it2 = ((List) collection).listIterator();
        } else {
            it2 = collection.iterator();
        }
        this.zza = it2;
    }

    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    public final Object next() {
        zza();
        return this.zza.next();
    }

    public final void remove() {
        this.zza.remove();
        zzfxf zzfxf = this.zzc;
        zzfxi zzfxi = zzfxf.zze;
        zzfxi.zzb = zzfxi.zzb - 1;
        zzfxf.zzc();
    }

    public final void zza() {
        zzfxf zzfxf = this.zzc;
        zzfxf.zzb();
        if (zzfxf.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    public zzfxe(zzfxf zzfxf, Iterator it2) {
        Objects.requireNonNull(zzfxf);
        this.zzc = zzfxf;
        this.zzb = zzfxf.zzb;
        this.zza = it2;
    }
}
