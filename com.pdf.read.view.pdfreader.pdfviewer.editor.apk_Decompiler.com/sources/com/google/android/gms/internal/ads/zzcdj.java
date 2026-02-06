package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Objects;
import oOOO0O0O.o00oO0o.C3038OoooO;

final class zzcdj implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ boolean zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ zzcdn zzj;

    public zzcdj(zzcdn zzcdn, String str, String str2, int i, int i2, long j, long j2, boolean z, int i3, int i4) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = i2;
        this.zze = j;
        this.zzf = j2;
        this.zzg = z;
        this.zzh = i3;
        this.zzi = i4;
        Objects.requireNonNull(zzcdn);
        this.zzj = zzcdn;
    }

    public final void run() {
        HashMap OooO0oo = C3038OoooO.OooO0oo(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        OooO0oo.put("src", this.zza);
        OooO0oo.put("cachedSrc", this.zzb);
        OooO0oo.put("bytesLoaded", Integer.toString(this.zzc));
        OooO0oo.put("totalBytes", Integer.toString(this.zzd));
        OooO0oo.put("bufferedDuration", Long.toString(this.zze));
        OooO0oo.put("totalDuration", Long.toString(this.zzf));
        OooO0oo.put("cacheReady", true != this.zzg ? "0" : "1");
        OooO0oo.put("playerCount", Integer.toString(this.zzh));
        OooO0oo.put("playerPreparedCount", Integer.toString(this.zzi));
        zzcdn.zze(this.zzj, "onPrecacheEvent", OooO0oo);
    }
}
