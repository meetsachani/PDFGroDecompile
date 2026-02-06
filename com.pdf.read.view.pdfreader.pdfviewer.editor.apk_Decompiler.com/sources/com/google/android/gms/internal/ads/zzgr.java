package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzgr implements zzgi {
    private final zzhd zza = new zzhd();
    @Nullable
    private zzhj zzb;
    @Nullable
    private String zzc;
    private int zzd = 8000;
    private int zze = 8000;
    private boolean zzf;

    public final zzgr zzb(boolean z) {
        this.zzf = true;
        return this;
    }

    public final zzgr zzc(int i) {
        this.zzd = i;
        return this;
    }

    public final zzgr zzd(int i) {
        this.zze = i;
        return this;
    }

    public final zzgr zze(@Nullable zzhj zzhj) {
        this.zzb = zzhj;
        return this;
    }

    public final zzgr zzf(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    /* renamed from: zzg */
    public final zzgw zza() {
        zzgw zzgw = new zzgw(this.zzc, this.zzd, this.zze, this.zzf, false, this.zza, (zzfvq) null, false, (zzgv) null);
        zzhj zzhj = this.zzb;
        if (zzhj != null) {
            zzgw.zzf(zzhj);
        }
        return zzgw;
    }
}
