package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Map;

public final /* synthetic */ class zzdkd implements zzbkf {
    public final /* synthetic */ zzdkh zza;

    public /* synthetic */ zzdkd(zzdkh zzdkh) {
        this.zza = zzdkh;
    }

    public final void zza(Object obj, Map map) {
        zzcfg zzcfg = (zzcfg) obj;
        zzcfg.zzN().zzC(new zzdkg(this.zza, map));
        String str = (String) map.get("overlayHtml");
        String str2 = (String) map.get("baseUrl");
        if (TextUtils.isEmpty(str2)) {
            zzcfg.loadData(str, "text/html", C.UTF8_NAME);
        } else {
            zzcfg.loadDataWithBaseURL(str2, str, "text/html", C.UTF8_NAME, (String) null);
        }
    }
}
