package com.google.android.gms.ads.nonagon.util.logging.csi;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzfwg;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class CsiParamDefaults {
    private final Context zza;
    private final String zzb;
    private final String zzc;

    public CsiParamDefaults(@NonNull Context context, @NonNull VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = context.getPackageName();
        this.zzc = versionInfoParcel.afmaVersion;
    }

    public void set(@NonNull Map<String, String> map) {
        map.put("s", "gmob_sdk");
        map.put("v", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
        map.put(ne.E, Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        zzv.zzr();
        map.put("device", zzs.zzs());
        map.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, this.zzb);
        zzv.zzr();
        Context context = this.zza;
        String str = "1";
        map.put("is_lite_sdk", true != zzs.zzF(context) ? "0" : str);
        zzbcv zzbcv = zzbde.zza;
        List zzb2 = zzbd.zza().zzb();
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzhc)).booleanValue()) {
            zzb2.addAll(zzv.zzp().zzi().zzg().zzd());
        }
        map.put("e", TextUtils.join(",", zzb2));
        map.put("sdkVersion", this.zzc);
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzlM)).booleanValue()) {
            zzv.zzr();
            if (true != zzs.zzC(context)) {
                str = "0";
            }
            map.put("is_bstar", str);
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjQ)).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzcC)).booleanValue()) {
                map.put(ne.K, zzfwg.zzc(zzv.zzp().zzn()));
            }
        }
    }
}
