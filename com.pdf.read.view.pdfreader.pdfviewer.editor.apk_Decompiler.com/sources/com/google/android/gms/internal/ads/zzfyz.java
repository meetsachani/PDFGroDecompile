package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

final class zzfyz extends zzgaw {
    private final Object zza;
    private boolean zzb;

    public zzfyz(Object obj) {
        this.zza = obj;
    }

    public final boolean hasNext() {
        return !this.zzb;
    }

    public final Object next() {
        if (!this.zzb) {
            this.zzb = true;
            return this.zza;
        }
        throw new NoSuchElementException();
    }
}
