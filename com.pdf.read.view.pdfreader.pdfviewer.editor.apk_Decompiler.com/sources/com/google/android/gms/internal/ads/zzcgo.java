package com.google.android.gms.internal.ads;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class zzcgo extends zzcfo {
    public zzcgo(zzcfg zzcfg, zzbcc zzbcc, boolean z, @Nullable zzecl zzecl) {
        super(zzcfg, zzbcc, z, new zzbst(zzcfg, zzcfg.zzE(), new zzbcm(zzcfg.getContext())), (zzbso) null, zzecl);
    }

    @Nullable
    public final WebResourceResponse zzY(WebView webView, String str, @Nullable Map map) {
        String str2;
        if (!(webView instanceof zzcfg)) {
            int i = zze.zza;
            zzo.zzj("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzcfg zzcfg = (zzcfg) webView;
        zzbya zzbya = this.zza;
        if (zzbya != null) {
            zzbya.zze(str, map, 1);
        }
        zzfqs.zza();
        zzfqy zzfqy = zzfqy.zza;
        if (!C7804OooO0Oo.AD_MRAID_JS_FILE_NAME.equalsIgnoreCase(new File(str).getName())) {
            if (map == null) {
                map = Collections.emptyMap();
            }
            return zzc(str, map);
        }
        if (zzcfg.zzN() != null) {
            zzcfg.zzN().zzI();
        }
        if (zzcfg.zzO().zzi()) {
            str2 = (String) zzbd.zzc().zzb(zzbde.zzaf);
        } else if (zzcfg.zzaF()) {
            str2 = (String) zzbd.zzc().zzb(zzbde.zzae);
        } else {
            str2 = (String) zzbd.zzc().zzb(zzbde.zzad);
        }
        zzv.zzr();
        return zzs.zzy(zzcfg.getContext(), zzcfg.zzm().afmaVersion, str2);
    }
}
