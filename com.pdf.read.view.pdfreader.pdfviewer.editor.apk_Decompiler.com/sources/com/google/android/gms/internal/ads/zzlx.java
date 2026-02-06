package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzlx extends zzuv {
    private final zzbk zzc = new zzbk();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzly, zzbl zzbl) {
        super(zzbl);
        Objects.requireNonNull(zzly);
    }

    public final zzbj zzd(int i, zzbj zzbj, boolean z) {
        zzbl zzbl = this.zzb;
        zzbj zzd = zzbl.zzd(i, zzbj, z);
        if (zzbl.zze(zzd.zzc, this.zzc, 0).zzb()) {
            zzd.zzi(zzbj.zza, zzbj.zzb, zzbj.zzc, zzbj.zzd, 0, zzb.zza, true);
        } else {
            zzd.zzf = true;
        }
        return zzd;
    }
}
