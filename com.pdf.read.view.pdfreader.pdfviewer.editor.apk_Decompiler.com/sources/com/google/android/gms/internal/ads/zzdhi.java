package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzbd;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.Map;

final class zzdhi implements zzbkf {
    private final WeakReference zza;

    public /* synthetic */ zzdhi(zzdhn zzdhn, zzdhm zzdhm) {
        this.zza = new WeakReference(zzdhn);
    }

    public final void zza(Object obj, Map map) {
        zzdhn zzdhn = (zzdhn) this.zza.get();
        if (zzdhn != null && "_ac".equals((String) map.get(d9.h.j0))) {
            zzdhn.zzh.onAdClicked();
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzli)).booleanValue()) {
                zzdhn.zzi.zzdf();
                if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    zzdhn.zzi.zzdH();
                }
            }
        }
    }
}
