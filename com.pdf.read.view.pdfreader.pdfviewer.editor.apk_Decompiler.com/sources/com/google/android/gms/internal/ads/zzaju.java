package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.util.Objects;

final class zzaju implements zzaeu {
    final /* synthetic */ zzajw zza;

    public /* synthetic */ zzaju(zzajw zzajw, zzajv zzajv) {
        Objects.requireNonNull(zzajw);
        this.zza = zzajw;
    }

    public final long zza() {
        zzajw zzajw = this.zza;
        return zzajw.zzd.zzf(zzajw.zzf);
    }

    public final zzaes zzg(long j) {
        zzajw zzajw = this.zza;
        long zzg = zzajw.zzd.zzg(j);
        long longValue = BigInteger.valueOf(zzg).multiply(BigInteger.valueOf(zzajw.zzc - zzajw.zzb)).divide(BigInteger.valueOf(zzajw.zzf)).longValue() + zzajw.zzb;
        long zzb = zzajw.zzb;
        String str = zzex.zza;
        zzaev zzaev = new zzaev(j, Math.max(zzb, Math.min(longValue - 30000, zzajw.zzc - 1)));
        return new zzaes(zzaev, zzaev);
    }

    public final boolean zzh() {
        return true;
    }
}
