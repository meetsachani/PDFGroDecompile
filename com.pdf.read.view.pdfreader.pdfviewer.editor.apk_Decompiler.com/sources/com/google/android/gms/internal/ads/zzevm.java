package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzevm implements zzeuc {
    private final zzbzs zza;
    private final ScheduledExecutorService zzb;
    private final zzgdy zzc;

    public zzevm(String str, zzbbf zzbbf, zzbzs zzbzs, ScheduledExecutorService scheduledExecutorService, zzgdy zzgdy) {
        this.zza = zzbzs;
        this.zzb = scheduledExecutorService;
        this.zzc = zzgdy;
    }

    public final int zza() {
        return 43;
    }

    public final C5537OooOoOO zzb() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzdh)).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzdm)).booleanValue()) {
                C5537OooOoOO zza2 = zzfsj.zza(Tasks.forResult(null), (CancellationTokenSource) null);
                zzevk zzevk = new zzevk();
                zzgdy zzgdy = this.zzc;
                C5537OooOoOO zzn = zzgdn.zzn(zza2, zzevk, zzgdy);
                if (((Boolean) zzber.zza.zze()).booleanValue()) {
                    zzn = zzgdn.zzo(zzn, ((Long) zzber.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
                }
                return zzgdn.zze(zzn, Exception.class, new zzevl(this), zzgdy);
            }
        }
        return zzgdn.zzh(new zzevn((String) null, -1));
    }
}
