package com.google.android.gms.internal.ads;

public final class zzdxh implements zzhgr {
    private final zzhha zza;

    private zzdxh(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdxh zza(zzhha zzhha) {
        return new zzdxh(zzhha);
    }

    /* renamed from: zzc */
    public final String zzb() {
        String packageName = ((zzchl) this.zza).zza().getPackageName();
        zzhgz.zzb(packageName);
        return packageName;
    }
}
