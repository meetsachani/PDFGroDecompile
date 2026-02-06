package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

public final class zzcvh {
    private final Context zza;
    private final zzfcw zzb;
    private final Bundle zzc;
    @Nullable
    private final zzfco zzd;
    @Nullable
    private final zzcuy zze;
    @Nullable
    private final zzedr zzf;
    private final int zzg;

    public /* synthetic */ zzcvh(zzcvf zzcvf, zzcvg zzcvg) {
        this.zza = zzcvf.zza;
        this.zzb = zzcvf.zzb;
        this.zzc = zzcvf.zzc;
        this.zzd = zzcvf.zzd;
        this.zze = zzcvf.zze;
        this.zzf = zzcvf.zzf;
        this.zzg = zzcvf.zzg;
    }

    public final int zza() {
        return this.zzg;
    }

    public final Context zzb(Context context) {
        return this.zza;
    }

    @Nullable
    public final Bundle zzc() {
        return this.zzc;
    }

    @Nullable
    public final zzcuy zzd() {
        return this.zze;
    }

    public final zzcvf zze() {
        zzcvf zzcvf = new zzcvf();
        zzcvf.zzf(this.zza);
        zzcvf.zzk(this.zzb);
        zzcvf.zzg(this.zzc);
        zzcvf.zzh(this.zze);
        zzcvf.zze(this.zzf);
        return zzcvf;
    }

    public final zzedr zzf(String str) {
        zzedr zzedr = this.zzf;
        return zzedr != null ? zzedr : new zzedr(str);
    }

    @Nullable
    public final zzfco zzg() {
        return this.zzd;
    }

    public final zzfcw zzh() {
        return this.zzb;
    }
}
