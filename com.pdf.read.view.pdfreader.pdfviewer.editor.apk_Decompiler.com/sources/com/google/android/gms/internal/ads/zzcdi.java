package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import java.util.HashMap;
import java.util.Objects;
import oOOO0O0O.o00oO0o.C3038OoooO;

final class zzcdi implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ long zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ zzcdn zzk;

    public zzcdi(zzcdn zzcdn, String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, int i, int i2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = j3;
        this.zzf = j4;
        this.zzg = j5;
        this.zzh = z;
        this.zzi = i;
        this.zzj = i2;
        Objects.requireNonNull(zzcdn);
        this.zzk = zzcdn;
    }

    public final void run() {
        HashMap OooO0oo = C3038OoooO.OooO0oo(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        OooO0oo.put("src", this.zza);
        OooO0oo.put("cachedSrc", this.zzb);
        OooO0oo.put("bufferedDuration", Long.toString(this.zzc));
        OooO0oo.put("totalDuration", Long.toString(this.zzd));
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcc)).booleanValue()) {
            OooO0oo.put("qoeLoadedBytes", Long.toString(this.zze));
            OooO0oo.put("qoeCachedBytes", Long.toString(this.zzf));
            OooO0oo.put("totalBytes", Long.toString(this.zzg));
            OooO0oo.put("reportTime", Long.toString(zzv.zzD().currentTimeMillis()));
        }
        OooO0oo.put("cacheReady", true != this.zzh ? "0" : "1");
        OooO0oo.put("playerCount", Integer.toString(this.zzi));
        OooO0oo.put("playerPreparedCount", Integer.toString(this.zzj));
        zzcdn.zze(this.zzk, "onPrecacheEvent", OooO0oo);
    }
}
