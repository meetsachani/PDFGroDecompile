package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.dc;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zzcmc implements zzclg {
    @Nullable
    private final CookieManager zza;

    public zzcmc(Context context) {
        this.zza = zzv.zzs().zza(context);
    }

    public final void zza(Map map) {
        CookieManager cookieManager = this.zza;
        if (cookieManager != null) {
            if (((String) map.get("clear")) != null) {
                String str = (String) zzbd.zzc().zzb(zzbde.zzbc);
                String cookie = cookieManager.getCookie(str);
                if (cookie != null) {
                    List zzf = zzfwe.zzb(zzfva.zzc(';')).zzf(cookie);
                    int i = 0;
                    while (i < zzf.size()) {
                        Iterator it2 = zzfwe.zzb(zzfva.zzc(dc.T)).zzd((String) zzf.get(i)).iterator();
                        it2.getClass();
                        if (it2.hasNext()) {
                            cookieManager.setCookie(str, String.valueOf((String) it2.next()).concat(String.valueOf((String) zzbd.zzc().zzb(zzbde.zzaO))));
                            i++;
                        } else {
                            throw new IndexOutOfBoundsException(OooOOO0.SJowARcXwM("position (0) must be less than the number of elements that remained (", 0, ")"));
                        }
                    }
                    return;
                }
                return;
            }
            String str2 = (String) map.get("cookie");
            if (!TextUtils.isEmpty(str2)) {
                cookieManager.setCookie((String) zzbd.zzc().zzb(zzbde.zzbc), str2);
            }
        }
    }
}
