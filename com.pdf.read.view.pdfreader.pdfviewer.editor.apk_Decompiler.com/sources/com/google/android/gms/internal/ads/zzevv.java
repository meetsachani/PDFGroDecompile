package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zze;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONException;
import org.json.JSONObject;

final class zzevv implements zzeuc {
    private final JSONObject zza;

    public zzevv(Context context) {
        this.zza = zzbvm.zzc(context, VersionInfoParcel.forPackage());
    }

    public static /* synthetic */ void zzc(zzevv zzevv, JSONObject jSONObject) {
        try {
            jSONObject.put("gms_sdk_env", zzevv.zza);
        } catch (JSONException unused) {
            zze.zza("Failed putting version constants.");
        }
    }

    public final int zza() {
        return 46;
    }

    public final C5537OooOoOO zzb() {
        return ((Boolean) zzbd.zzc().zzb(zzbde.zzms)).booleanValue() ? zzgdn.zzh(new zzevt()) : zzgdn.zzh(new zzevu(this));
    }
}
