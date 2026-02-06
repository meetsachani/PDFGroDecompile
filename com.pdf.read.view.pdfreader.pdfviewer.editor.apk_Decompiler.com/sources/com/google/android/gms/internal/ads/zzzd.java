package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public abstract class zzzd {
    @Nullable
    private zzzc zza;
    @Nullable
    private zzzl zzb;

    @Nullable
    public zzmc zze() {
        throw null;
    }

    public void zzj() {
        this.zza = null;
        this.zzb = null;
    }

    public void zzk(zze zze) {
        throw null;
    }

    public boolean zzn() {
        throw null;
    }

    public abstract zzze zzo(zzmd[] zzmdArr, zzxk zzxk, zzvh zzvh, zzbl zzbl) throws zzin;

    public abstract void zzp(@Nullable Object obj);

    public final zzzl zzq() {
        zzzl zzzl = this.zzb;
        zzdd.zzb(zzzl);
        return zzzl;
    }

    public final void zzr(zzzc zzzc, zzzl zzzl) {
        zzdd.zzf(this.zza == null);
        this.zza = zzzc;
        this.zzb = zzzl;
    }

    public final void zzs() {
        zzzc zzzc = this.zza;
        if (zzzc != null) {
            zzzc.zzm();
        }
    }
}
