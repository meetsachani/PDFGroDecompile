package com.google.android.gms.internal.ads;

import androidx.core.app.NotificationCompat;
import java.util.HashMap;
import java.util.Objects;
import oOOO0O0O.o00oO0o.C3038OoooO;

final class zzcdk implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzcdn zzd;

    public zzcdk(zzcdn zzcdn, String str, String str2, int i) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        Objects.requireNonNull(zzcdn);
        this.zzd = zzcdn;
    }

    public final void run() {
        HashMap OooO0oo = C3038OoooO.OooO0oo(NotificationCompat.CATEGORY_EVENT, "precacheComplete");
        OooO0oo.put("src", this.zza);
        OooO0oo.put("cachedSrc", this.zzb);
        OooO0oo.put("totalBytes", Integer.toString(this.zzc));
        zzcdn.zze(this.zzd, "onPrecacheEvent", OooO0oo);
    }
}
