package com.google.android.gms.internal.ads;

final class zzagm extends zzaeh {
    private final long zza;

    public zzagm(zzadw zzadw, long j) {
        super(zzadw);
        zzdd.zzd(zzadw.zzf() >= j);
        this.zza = j;
    }

    public final long zzd() {
        return super.zzd() - this.zza;
    }

    public final long zze() {
        return super.zze() - this.zza;
    }

    public final long zzf() {
        return super.zzf() - this.zza;
    }
}
