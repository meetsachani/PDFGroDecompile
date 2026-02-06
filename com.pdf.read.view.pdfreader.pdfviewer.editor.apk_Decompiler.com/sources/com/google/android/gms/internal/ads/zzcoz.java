package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Set;

public class zzcoz {
    private final zzcqy zza;
    private final View zzb;
    private final zzfcb zzc;
    @Nullable
    private final zzcfg zzd;

    public zzcoz(View view, @Nullable zzcfg zzcfg, zzcqy zzcqy, zzfcb zzfcb) {
        this.zzb = view;
        this.zzd = zzcfg;
        this.zza = zzcqy;
        this.zzc = zzfcb;
    }

    public final View zza() {
        return this.zzb;
    }

    @Nullable
    public final zzcfg zzb() {
        return this.zzd;
    }

    public final zzcqy zzc() {
        return this.zza;
    }

    public zzcxk zzd(Set set) {
        return new zzcxk(set);
    }

    public final zzfcb zze() {
        return this.zzc;
    }
}
