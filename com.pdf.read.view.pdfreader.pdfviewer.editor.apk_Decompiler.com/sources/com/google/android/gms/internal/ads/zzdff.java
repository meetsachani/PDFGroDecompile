package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

public class zzdff {
    private final zzdgn zza;
    @Nullable
    private final zzcfg zzb;

    public zzdff(zzdgn zzdgn, @Nullable zzcfg zzcfg) {
        this.zza = zzdgn;
        this.zzb = zzcfg;
    }

    @Nullable
    public final View zza() {
        zzcfg zzcfg = this.zzb;
        if (zzcfg == null) {
            return null;
        }
        return zzcfg.zzG();
    }

    @Nullable
    public final View zzb() {
        zzcfg zzcfg = this.zzb;
        if (zzcfg != null) {
            return zzcfg.zzG();
        }
        return null;
    }

    @Nullable
    public final zzcfg zzc() {
        return this.zzb;
    }

    public final zzddv zzd(Executor executor) {
        return new zzddv(new zzdfe(this.zzb), executor);
    }

    public final zzdgn zze() {
        return this.zza;
    }

    public Set zzf(zzcur zzcur) {
        return Collections.singleton(new zzddv(zzcur, zzcaf.zzg));
    }

    public Set zzg(zzcur zzcur) {
        return Collections.singleton(new zzddv(zzcur, zzcaf.zzg));
    }
}
