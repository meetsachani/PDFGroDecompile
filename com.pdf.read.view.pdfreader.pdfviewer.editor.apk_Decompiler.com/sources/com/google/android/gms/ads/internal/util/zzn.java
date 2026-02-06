package com.google.android.gms.ads.internal.util;

import android.net.Uri;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzfrw;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzn implements Callable {
    public final /* synthetic */ Uri zza;

    public /* synthetic */ zzn(Uri uri) {
        this.zza = uri;
    }

    public final Object call() {
        zzfrw zzfrw = zzs.zza;
        zzv.zzr();
        return zzs.zzQ(this.zza);
    }
}
