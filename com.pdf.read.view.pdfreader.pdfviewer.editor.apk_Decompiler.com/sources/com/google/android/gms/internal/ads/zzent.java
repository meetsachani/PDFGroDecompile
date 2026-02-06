package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzent implements zzeuc {
    final zzbzs zza;
    AppSetIdClient zzb;
    private final ScheduledExecutorService zzc;
    private final zzgdy zzd;
    private final Context zze;

    public zzent(Context context, zzbzs zzbzs, ScheduledExecutorService scheduledExecutorService, zzgdy zzgdy) {
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzdl)).booleanValue()) {
            this.zzb = AppSet.getClient(context);
        }
        this.zze = context;
        this.zza = zzbzs;
        this.zzc = scheduledExecutorService;
        this.zzd = zzgdy;
    }

    public final int zza() {
        return 11;
    }

    public final C5537OooOoOO zzb() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzdh)).booleanValue()) {
            if (!((Boolean) zzbd.zzc().zzb(zzbde.zzdm)).booleanValue()) {
                if (!((Boolean) zzbd.zzc().zzb(zzbde.zzdi)).booleanValue()) {
                    return zzgdn.zzm(zzfsj.zza(this.zzb.getAppSetIdInfo(), (CancellationTokenSource) null), new zzenq(), zzcaf.zzg);
                }
                Task<AppSetIdInfo> zza2 = ((Boolean) zzbd.zzc().zzb(zzbde.zzdl)).booleanValue() ? zzfea.zza(this.zze) : this.zzb.getAppSetIdInfo();
                if (zza2 == null) {
                    return zzgdn.zzh(new zzenu((String) null, -1));
                }
                C5537OooOoOO zzn = zzgdn.zzn(zzfsj.zza(zza2, (CancellationTokenSource) null), new zzenr(), zzcaf.zzg);
                if (((Boolean) zzbd.zzc().zzb(zzbde.zzdj)).booleanValue()) {
                    zzn = zzgdn.zzo(zzn, ((Long) zzbd.zzc().zzb(zzbde.zzdk)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzgdn.zze(zzn, Exception.class, new zzens(this), this.zzd);
            }
        }
        return zzgdn.zzh(new zzenu((String) null, -1));
    }
}
