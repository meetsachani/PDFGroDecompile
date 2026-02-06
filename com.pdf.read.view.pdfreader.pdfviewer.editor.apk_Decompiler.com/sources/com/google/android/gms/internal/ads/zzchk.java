package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;

public final class zzchk implements zzhgr {
    private final zzhha zza;

    private zzchk(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzchk zza(zzhha zzhha) {
        return new zzchk(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        ApplicationInfo applicationInfo = ((zzchl) this.zza).zza().getApplicationInfo();
        zzhgz.zzb(applicationInfo);
        return applicationInfo;
    }
}
