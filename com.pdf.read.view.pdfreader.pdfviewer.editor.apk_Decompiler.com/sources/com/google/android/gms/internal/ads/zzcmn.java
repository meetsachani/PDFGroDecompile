package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzv;

public final /* synthetic */ class zzcmn implements Runnable {
    public final /* synthetic */ zzcmp zza;
    public final /* synthetic */ Throwable zzb;
    public final /* synthetic */ zzfjy zzc;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ zzv zze;

    public /* synthetic */ zzcmn(zzcmp zzcmp, Throwable th, zzfjy zzfjy, String str, zzv zzv) {
        this.zza = zzcmp;
        this.zzb = th;
        this.zzc = zzfjy;
        this.zzd = str;
        this.zze = zzv;
    }

    public final void run() {
        boolean booleanValue = ((Boolean) zzbd.zzc().zzb(zzbde.zzkL)).booleanValue();
        zzcmp zzcmp = this.zza;
        Throwable th = this.zzb;
        if (booleanValue) {
            zzcmq zzcmq = zzcmp.zzd;
            zzbup zzc2 = zzbun.zzc(zzcmq.zzc);
            zzcmq.zzb = zzc2;
            zzc2.zzh(th, "AttributionReporting.registerSourceAndPingClickUrl");
        } else {
            zzcmq zzcmq2 = zzcmp.zzd;
            zzbup zza2 = zzbun.zza(zzcmq2.zzc);
            zzcmq2.zza = zza2;
            zza2.zzh(th, "AttributionReportingSampled.registerSourceAndPingClickUrl");
        }
        zzv zzv = this.zze;
        this.zzc.zzd(this.zzd, zzv, (zzfhu) null, (zzcyi) null);
    }
}
