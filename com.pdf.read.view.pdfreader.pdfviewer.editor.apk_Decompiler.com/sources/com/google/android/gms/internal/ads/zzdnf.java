package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import java.util.Objects;
import org.json.JSONObject;

final class zzdnf implements zzbgd {
    final /* synthetic */ String zza = NativeCustomFormatAd.ASSET_NAME_VIDEO;
    final /* synthetic */ zzdng zzb;

    public zzdnf(zzdng zzdng, String str) {
        Objects.requireNonNull(zzdng);
        this.zzb = zzdng;
    }

    public final JSONObject zza() {
        return null;
    }

    public final JSONObject zzb() {
        return null;
    }

    public final void zzc() {
        zzdng zzdng = this.zzb;
        if (zzdng.zzd != null) {
            zzdng.zzd.zzG(this.zza);
        }
    }

    public final void zzd(MotionEvent motionEvent) {
    }
}
