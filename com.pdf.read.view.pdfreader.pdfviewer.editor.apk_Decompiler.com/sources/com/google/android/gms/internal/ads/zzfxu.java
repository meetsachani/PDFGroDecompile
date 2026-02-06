package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

abstract class zzfxu implements Iterator {
    int zzb;
    int zzc;
    int zzd = -1;
    final /* synthetic */ zzfxz zze;

    public /* synthetic */ zzfxu(zzfxz zzfxz, zzfxy zzfxy) {
        Objects.requireNonNull(zzfxz);
        this.zze = zzfxz;
        this.zzb = zzfxz.zzf;
        this.zzc = zzfxz.zze();
    }

    private final void zzb() {
        if (this.zze.zzf != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    public final Object next() {
        zzb();
        if (hasNext()) {
            int i = this.zzc;
            this.zzd = i;
            Object zza = zza(i);
            this.zzc = this.zze.zzf(this.zzc);
            return zza;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        zzb();
        zzfvp.zzm(this.zzd >= 0, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        int i = this.zzd;
        zzfxz zzfxz = this.zze;
        zzfxz.remove(zzfxz.zzg(zzfxz, i));
        this.zzc--;
        this.zzd = -1;
    }

    public abstract Object zza(int i);
}
