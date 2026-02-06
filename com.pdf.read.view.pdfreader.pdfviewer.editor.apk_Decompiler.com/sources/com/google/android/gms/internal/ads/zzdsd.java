package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.zzk;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.ads.nonagon.signalgeneration.zzaa;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class zzdsd {
    private final ConcurrentHashMap zza;
    private final zzbzw zzb;
    private final zzfcw zzc;
    private final String zzd;
    private final String zze;
    private final zzk zzf;
    private final Bundle zzg = new Bundle();
    private final Context zzh;

    public zzdsd(Context context, zzdso zzdso, zzbzw zzbzw, zzfcw zzfcw, String str, String str2, zzk zzk) {
        ActivityManager.MemoryInfo zzc2;
        ConcurrentHashMap zzc3 = zzdso.zzc();
        this.zza = zzc3;
        this.zzb = zzbzw;
        this.zzc = zzfcw;
        this.zzd = str;
        this.zze = str2;
        this.zzf = zzk;
        this.zzh = context;
        zzc3.put(FirebaseAnalytics.Param.AD_FORMAT, str2.toUpperCase(Locale.ROOT));
        String str3 = "1";
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjW)).booleanValue()) {
            int zzp = zzk.zzp();
            int i = zzp - 1;
            if (zzp != 0) {
                zzc3.put("asv", i != 0 ? i != 1 ? "na" : "2" : str3);
            } else {
                throw null;
            }
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcq)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            zzd("rt_f", String.valueOf(runtime.freeMemory()));
            zzd("rt_m", String.valueOf(runtime.maxMemory()));
            zzd("rt_t", String.valueOf(runtime.totalMemory()));
            zzd("wv_c", String.valueOf(zzv.zzp().zzb()));
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzcy)).booleanValue() && (zzc2 = zzf.zzc(context)) != null) {
                zzd("mem_avl", String.valueOf(zzc2.availMem));
                zzd("mem_tt", String.valueOf(zzc2.totalMem));
                zzd("low_m", true != zzc2.lowMemory ? "0" : str3);
            }
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzhg)).booleanValue()) {
            int zzg2 = zzaa.zzg(zzfcw) - 1;
            if (zzg2 != 0) {
                if (zzg2 == 1) {
                    zzc3.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str);
                    zzc3.put("se", "query_g");
                } else if (zzg2 == 2) {
                    zzc3.put("se", "r_adinfo");
                } else if (zzg2 != 3) {
                    zzc3.put("se", "r_both");
                } else {
                    zzc3.put("se", "r_adstring");
                }
                zzc3.put("scar", "true");
                zzd("ragent", zzfcw.zzd.zzp);
                zzd("rtype", zzaa.zzb(zzaa.zzc(zzfcw.zzd)));
                return;
            }
            zzc3.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str);
            zzc3.put("scar", PdfBoolean.FALSE);
        }
    }

    public final Bundle zza() {
        return this.zzg;
    }

    public final Map zzb() {
        return this.zza;
    }

    public final void zzc() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zznG)).booleanValue()) {
            zzd("brr", true != this.zzc.zzp ? "0" : "1");
        }
    }

    public final void zzd(String str, @Nullable String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.zza.put(str, str2);
        }
    }

    public final void zze(zzfcn zzfcn) {
        zzfcm zzfcm = zzfcn.zzb;
        List list = zzfcm.zza;
        if (!list.isEmpty()) {
            int i = ((zzfca) list.get(0)).zzb;
            zzd(FirebaseAnalytics.Param.AD_FORMAT, zzfca.zza(i));
            if (i == 6) {
                this.zza.put("as", true != this.zzb.zzm() ? "0" : "1");
            }
        }
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            zzd("mwl", Integer.toString(list.size()));
        }
        zzd("gqi", zzfcm.zzb.zzb);
    }

    public final void zzf(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey("cnt")) {
                zzd("network_coarse", Integer.toString(bundle.getInt("cnt")));
            }
            if (bundle.containsKey("gnt")) {
                zzd("network_fine", Integer.toString(bundle.getInt("gnt")));
            }
        }
    }
}
