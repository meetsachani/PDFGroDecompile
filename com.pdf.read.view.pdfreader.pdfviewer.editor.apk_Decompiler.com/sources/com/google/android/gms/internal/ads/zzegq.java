package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONObject;

public abstract class zzegq implements zzedm {
    private static Bundle zzd(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    public final C5537OooOoOO zza(zzfcn zzfcn, zzfca zzfca) {
        zzfcn zzfcn2 = zzfcn;
        zzfca zzfca2 = zzfca;
        JSONObject jSONObject = zzfca2.zzv;
        String optString = jSONObject.optString("pubid", "");
        zzfcw zzfcw = zzfcn2.zza.zza;
        zzfcu zzfcu = new zzfcu();
        zzfcu.zzr(zzfcw);
        zzfcu.zzu(optString);
        zzm zzm = zzfcw.zzd;
        Bundle zzd = zzd(zzm.zzm);
        Bundle zzd2 = zzd(zzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        zzd2.putInt("gw", 1);
        String optString2 = jSONObject.optString("mad_hac", (String) null);
        if (optString2 != null) {
            zzd2.putString("mad_hac", optString2);
        }
        String optString3 = jSONObject.optString("adJson", (String) null);
        if (optString3 != null) {
            zzd2.putString("_ad", optString3);
        }
        zzd2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = zzfca2.zzD;
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString4 = jSONObject2.optString(next, (String) null);
            if (next != null) {
                zzd2.putString(next, optString4);
            }
        }
        zzd.putBundle("com.google.ads.mediation.admob.AdMobAdapter", zzd2);
        zzfcu.zzJ(new zzm(zzm.zza, zzm.zzb, zzd2, zzm.zzd, zzm.zze, zzm.zzf, zzm.zzg, zzm.zzh, zzm.zzi, zzm.zzj, zzm.zzk, zzm.zzl, zzd, zzm.zzn, zzm.zzo, zzm.zzp, zzm.zzq, zzm.zzr, zzm.zzs, zzm.zzt, zzm.zzu, zzm.zzv, zzm.zzw, zzm.zzx, zzm.zzy, zzm.zzz, zzm.zzA));
        zzfcw zzL = zzfcu.zzL();
        Bundle bundle = new Bundle();
        zzfcd zzfcd = zzfcn2.zzb.zzb;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList(zzfcd.zza));
        bundle2.putInt("refresh_interval", zzfcd.zzc);
        bundle2.putString("gws_query_id", zzfcd.zzb);
        bundle.putBundle("parent_common_config", bundle2);
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("initial_ad_unit_id", zzfcw.zzf);
        zzfca zzfca3 = zzfca;
        DxDJysLV5r.putString("allocation_id", zzfca3.zzw);
        DxDJysLV5r.putString("ad_source_name", zzfca3.zzF);
        DxDJysLV5r.putStringArrayList("click_urls", new ArrayList(zzfca3.zzc));
        DxDJysLV5r.putStringArrayList("imp_urls", new ArrayList(zzfca3.zzd));
        DxDJysLV5r.putStringArrayList("manual_tracking_urls", new ArrayList(zzfca3.zzp));
        DxDJysLV5r.putStringArrayList("fill_urls", new ArrayList(zzfca3.zzm));
        DxDJysLV5r.putStringArrayList("video_start_urls", new ArrayList(zzfca3.zzg));
        DxDJysLV5r.putStringArrayList("video_reward_urls", new ArrayList(zzfca3.zzh));
        DxDJysLV5r.putStringArrayList("video_complete_urls", new ArrayList(zzfca3.zzi));
        DxDJysLV5r.putString("transaction_id", zzfca3.zzj);
        DxDJysLV5r.putString("valid_from_timestamp", zzfca3.zzk);
        DxDJysLV5r.putBoolean("is_closable_area_disabled", zzfca3.zzP);
        DxDJysLV5r.putString("recursive_server_response_data", zzfca3.zzao);
        DxDJysLV5r.putBoolean("is_analytics_logging_enabled", zzfca3.zzW);
        zzbwo zzbwo = zzfca3.zzl;
        if (zzbwo != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("rb_amount", zzbwo.zzb);
            bundle3.putString("rb_type", zzbwo.zza);
            DxDJysLV5r.putParcelableArray("rewards", new Bundle[]{bundle3});
        }
        bundle.putBundle("parent_ad_config", DxDJysLV5r);
        return zzc(zzL, bundle, zzfca3, zzfcn2);
    }

    public final boolean zzb(zzfcn zzfcn, zzfca zzfca) {
        return !TextUtils.isEmpty(zzfca.zzv.optString("pubid", ""));
    }

    public abstract C5537OooOoOO zzc(zzfcw zzfcw, Bundle bundle, zzfca zzfca, zzfcn zzfcn);
}
