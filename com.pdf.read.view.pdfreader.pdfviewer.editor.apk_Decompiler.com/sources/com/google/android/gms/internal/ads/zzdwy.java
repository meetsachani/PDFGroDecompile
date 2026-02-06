package com.google.android.gms.internal.ads;

import android.webkit.CookieManager;
import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzdwy implements Callable {
    public final /* synthetic */ CookieManager zza;

    public /* synthetic */ zzdwy(CookieManager cookieManager) {
        this.zza = cookieManager;
    }

    public final Object call() {
        CookieManager cookieManager = this.zza;
        if (cookieManager == null) {
            return "";
        }
        return cookieManager.getCookie((String) zzbd.zzc().zzb(zzbde.zzbc));
    }
}
