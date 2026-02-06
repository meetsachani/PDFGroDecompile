package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzbd;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final /* synthetic */ class zzdpg implements zzcgw {
    public final /* synthetic */ Bundle zza;
    public final /* synthetic */ zzcak zzb;

    public /* synthetic */ zzdpg(Bundle bundle, zzcak zzcak) {
        this.zza = bundle;
        this.zzb = zzcak;
    }

    public final void zza(boolean z, int i, String str, String str2) {
        zzcak zzcak = this.zzb;
        if (z) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzct)).booleanValue()) {
                C3038OoooO.OooOO0O(this.zza, zzdrr.RENDERING_WEBVIEW_LOAD_HTML_END.zza());
            }
            zzcak.zzc((Object) null);
            return;
        }
        zzcak.zzd(new Exception("Ad Web View failed to load. Error code: " + i + ", Description: " + str + ", Failing URL: " + str2));
    }
}
