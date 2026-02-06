package com.google.android.gms.internal.ads;

final class zzhbz extends zzhbx {
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzgzh zzgzh = (zzgzh) obj;
        zzhby zzhby = zzgzh.zzt;
        if (zzhby != zzhby.zzc()) {
            return zzhby;
        }
        zzhby zzf = zzhby.zzf();
        zzgzh.zzt = zzf;
        return zzf;
    }

    public final /* synthetic */ Object zzb() {
        return zzhby.zzf();
    }

    public final /* synthetic */ Object zzc(Object obj) {
        zzhby zzhby = (zzhby) obj;
        zzhby.zzh();
        return zzhby;
    }

    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i, int i2) {
        ((zzhby) obj).zzj((i << 3) | 5, Integer.valueOf(i2));
    }

    public final /* bridge */ /* synthetic */ void zze(Object obj, int i, long j) {
        ((zzhby) obj).zzj((i << 3) | 1, Long.valueOf(j));
    }

    public final /* bridge */ /* synthetic */ void zzf(Object obj, int i, Object obj2) {
        ((zzhby) obj).zzj((i << 3) | 3, (zzhby) obj2);
    }

    public final /* bridge */ /* synthetic */ void zzg(Object obj, int i, zzgxz zzgxz) {
        ((zzhby) obj).zzj((i << 3) | 2, zzgxz);
    }

    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i, long j) {
        ((zzhby) obj).zzj(i << 3, Long.valueOf(j));
    }

    public final void zzi(Object obj) {
        ((zzgzh) obj).zzt.zzh();
    }

    public final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzgzh) obj).zzt = (zzhby) obj2;
    }
}
