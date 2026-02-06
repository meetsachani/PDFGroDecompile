package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzah implements Callable {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ Uri zzb;
    public final /* synthetic */ IObjectWrapper zzc;

    public /* synthetic */ zzah(zzau zzau, Uri uri, IObjectWrapper iObjectWrapper) {
        this.zza = zzau;
        this.zzb = uri;
        this.zzc = iObjectWrapper;
    }

    public final Object call() {
        return zzau.zzn(this.zza, this.zzb, this.zzc);
    }
}
