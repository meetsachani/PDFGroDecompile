package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public final class zzbdh {
    private final String zza = ((String) zzbey.zza.zze());
    private final Map zzb;
    private final Context zzc;
    private final String zzd;

    public zzbdh(Context context, String str) {
        this.zzc = context;
        this.zzd = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER);
        linkedHashMap.put(ne.E, Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        zzv.zzr();
        linkedHashMap.put("device", zzs.zzs());
        linkedHashMap.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        zzv.zzr();
        String str2 = "1";
        linkedHashMap.put("is_lite_sdk", true != zzs.zzF(context) ? "0" : str2);
        Future zzb2 = zzv.zzn().zzb(context);
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((zzbvu) zzb2.get()).zzj));
            linkedHashMap.put("network_fine", Integer.toString(((zzbvu) zzb2.get()).zzk));
        } catch (Exception e) {
            zzv.zzp().zzw(e, "CsiConfiguration.CsiConfiguration");
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzlM)).booleanValue()) {
            Map map = this.zzb;
            zzv.zzr();
            map.put("is_bstar", true != zzs.zzC(context) ? "0" : str2);
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjQ)).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzcC)).booleanValue() && !zzfwg.zzd(zzv.zzp().zzn())) {
                this.zzb.put(ne.K, zzv.zzp().zzn());
            }
        }
    }

    public final Context zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zza;
    }

    public final Map zzd() {
        return this.zzb;
    }
}
