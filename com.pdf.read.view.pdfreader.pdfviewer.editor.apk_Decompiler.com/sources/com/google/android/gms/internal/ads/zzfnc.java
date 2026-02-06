package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class zzfnc extends zzfmy {
    /* access modifiers changed from: private */
    public WebView zza;
    private Long zzb = null;
    private final Map zzc;

    public zzfnc(String str, Map map, String str2) {
        super(str);
        this.zzc = map;
    }

    public final void zzc() {
        super.zzc();
        new Handler().postDelayed(new zzfnb(this), Math.max(4000 - (this.zzb == null ? 4000 : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.zzb.longValue(), TimeUnit.NANOSECONDS)), 2000));
        this.zza = null;
    }

    public final void zzi(zzflp zzflp, zzfln zzfln) {
        JSONObject jSONObject = new JSONObject();
        Map zzi = zzfln.zzi();
        Iterator it2 = zzi.keySet().iterator();
        if (!it2.hasNext()) {
            zzj(zzflp, zzfln, jSONObject);
        } else {
            zzflz zzflz = (zzflz) zzi.get((String) it2.next());
            throw null;
        }
    }

    public final void zzo() {
        WebView webView = new WebView(zzfmn.zzb().zza());
        this.zza = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.zza.getSettings().setAllowContentAccess(false);
        this.zza.getSettings().setAllowFileAccess(false);
        this.zza.setWebViewClient(new zzfna(this));
        zzn(this.zza);
        zzfmp.zzk(this.zza, (String) null);
        Map map = this.zzc;
        Iterator it2 = map.keySet().iterator();
        if (!it2.hasNext()) {
            this.zzb = Long.valueOf(System.nanoTime());
        } else {
            zzflz zzflz = (zzflz) map.get((String) it2.next());
            throw null;
        }
    }
}
