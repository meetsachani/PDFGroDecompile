package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

public final class zzchm implements zzhgr {
    private final zzchh zza;

    private zzchm(zzchh zzchh) {
        this.zza = zzchh;
    }

    public static zzchm zza(zzchh zzchh) {
        return new zzchm(zzchh);
    }

    public static WeakReference zzd(zzchh zzchh) {
        WeakReference zzg = zzchh.zzg();
        zzhgz.zzb(zzg);
        return zzg;
    }

    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }

    public final WeakReference zzc() {
        return zzd(this.zza);
    }
}
