package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Objects;
import oOOO0O0O.o00oO0o.C3038OoooO;

final class zzcdh implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzcdn zze;

    public zzcdh(zzcdn zzcdn, String str, String str2, int i, int i2, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = i2;
        Objects.requireNonNull(zzcdn);
        this.zze = zzcdn;
    }

    public final void run() {
        HashMap OooO0oo = C3038OoooO.OooO0oo(NotificationCompat.CATEGORY_EVENT, "precacheProgress");
        OooO0oo.put("src", this.zza);
        OooO0oo.put("cachedSrc", this.zzb);
        OooO0oo.put("bytesLoaded", Integer.toString(this.zzc));
        OooO0oo.put("totalBytes", Integer.toString(this.zzd));
        OooO0oo.put("cacheReady", "0");
        zzcdn.zze(this.zze, "onPrecacheEvent", OooO0oo);
    }
}
