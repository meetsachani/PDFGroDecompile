package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.d9;
import com.ironsource.e9;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONArray;
import org.json.JSONObject;

public final class zzdln {
    private final zzgdy zza;
    private final zzdmc zzb;
    private final zzdmh zzc;
    /* access modifiers changed from: private */
    public final zzdsd zzd;

    public zzdln(zzgdy zzgdy, zzdmc zzdmc, zzdmh zzdmh, zzdsd zzdsd) {
        this.zza = zzgdy;
        this.zzb = zzdmc;
        this.zzc = zzdmh;
        this.zzd = zzdsd;
    }

    public static /* synthetic */ zzdit zza(zzdln zzdln, C5537OooOoOO oooOoOO, C5537OooOoOO oooOoOO2, C5537OooOoOO oooOoOO3, C5537OooOoOO oooOoOO4, C5537OooOoOO oooOoOO5, JSONObject jSONObject, C5537OooOoOO oooOoOO6, C5537OooOoOO oooOoOO7, C5537OooOoOO oooOoOO8, C5537OooOoOO oooOoOO9, C5537OooOoOO oooOoOO10) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            C3038OoooO.OooOO0O(zzdln.zzd.zza(), zzdrr.RENDERING_NATIVE_ASSETS_LOADING_END.zza());
        }
        zzdit zzdit = (zzdit) oooOoOO.get();
        zzdit.zzP((List) oooOoOO2.get());
        zzdit.zzM((zzbgp) oooOoOO3.get());
        zzdit.zzQ((zzbgp) oooOoOO4.get());
        zzdit.zzJ((zzbgi) oooOoOO5.get());
        zzdit.zzS(zzdmc.zzl(jSONObject));
        zzdit.zzL(zzdmc.zzk(jSONObject));
        zzcfg zzcfg = (zzcfg) oooOoOO6.get();
        if (zzcfg != null) {
            zzdit.zzad(zzcfg);
            zzdit.zzac(zzcfg.zzF());
            zzdit.zzab(zzcfg.zzq());
        }
        zzdit.zzd().putAll((Bundle) oooOoOO7.get());
        zzcfg zzcfg2 = (zzcfg) oooOoOO8.get();
        if (zzcfg2 != null) {
            zzdit.zzO(zzcfg2);
            zzdit.zzae(zzcfg2.zzF());
        }
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzfG)).booleanValue() || zzf(jSONObject)) {
            zzcfg zzcfg3 = (zzcfg) oooOoOO9.get();
            if (zzcfg3 != null) {
                zzdit.zzT(zzcfg3);
            }
        } else {
            zzdit.zzU(oooOoOO9);
            zzdit.zzX(new zzcak());
        }
        for (zzdmg zzdmg : (List) oooOoOO10.get()) {
            if (zzdmg.zza != 1) {
                zzdit.zzN(zzdmg.zzb, zzdmg.zzd);
            } else {
                zzdit.zzZ(zzdmg.zzb, zzdmg.zzc);
            }
        }
        return zzdit;
    }

    public static /* synthetic */ zzdit zzb(zzdln zzdln, zzfcn zzfcn, zzfca zzfca, JSONObject jSONObject) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            C3038OoooO.OooOO0O(zzdln.zzd.zza(), zzdrr.NATIVE_ASSETS_LOADING_BASIC_START.zza());
        }
        zzdit zzdit = new zzdit();
        zzdit.zzaa(jSONObject.optInt("template_id", -1));
        zzdit.zzK(jSONObject.optString("custom_template_id"));
        JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
        zzdit.zzV(optJSONObject != null ? optJSONObject.optString("omid_partner_name") : null);
        zzfcw zzfcw = zzfcn.zza.zza;
        if (zzfcw.zzg.contains(Integer.toString(zzdit.zzc()))) {
            if (zzdit.zzc() == 3) {
                if (zzdit.zzA() == null) {
                    throw new zzehf(1, "No custom template id for custom template ad response.");
                } else if (!zzfcw.zzh.contains(zzdit.zzA())) {
                    throw new zzehf(1, "Unexpected custom template id in the response.");
                }
            }
            zzdit.zzY(jSONObject.optDouble("rating", -1.0d));
            String optString = jSONObject.optString("headline", (String) null);
            if (zzfca.zzM) {
                zzv.zzr();
                optString = C0810OooO0o.OooO0oo(zzs.zzz(), " : ", optString);
            }
            zzdit.zzZ("headline", optString);
            zzdit.zzZ("body", jSONObject.optString("body", (String) null));
            zzdit.zzZ("call_to_action", jSONObject.optString("call_to_action", (String) null));
            zzdit.zzZ(d9.h.U, jSONObject.optString(d9.h.U, (String) null));
            zzdit.zzZ("price", jSONObject.optString("price", (String) null));
            zzdit.zzZ(d9.h.F0, jSONObject.optString(d9.h.F0, (String) null));
            return zzdit;
        }
        throw new zzehf(1, C2371HISPj7KHQ7.cWbN6pumKk(zzdit.zzc(), "Invalid template ID: "));
    }

    private final C5537OooOoOO zze(C5537OooOoOO oooOoOO, zzdrr zzdrr) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcx)).booleanValue()) {
            zzgdn.zzr(oooOoOO, new zzdlm(this, zzdrr), this.zza);
        }
        return oooOoOO;
    }

    private static final boolean zzf(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    public final C5537OooOoOO zzd(zzfcn zzfcn, zzfca zzfca, JSONObject jSONObject, @Nullable zzb zzb2, @Nullable zzbya zzbya) {
        C5537OooOoOO zzh;
        JSONArray optJSONArray;
        zzfcn zzfcn2 = zzfcn;
        JSONObject jSONObject2 = jSONObject;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzcs)).booleanValue()) {
            C3038OoooO.OooOO0O(this.zzd.zza(), zzdrr.RENDERING_NATIVE_ASSETS_LOADING_START.zza());
        }
        C5537OooOoOO zzb3 = this.zza.zzb(new zzdlk(this, zzfcn2, zzfca, jSONObject2));
        zze(zzb3, zzdrr.NATIVE_ASSETS_LOADING_BASIC_END);
        zzdmc zzdmc = this.zzb;
        C5537OooOoOO zzf = zzdmc.zzf(jSONObject2, "images", zzdrr.NATIVE_ASSETS_LOADING_IMAGE_START);
        zze(zzf, zzdrr.NATIVE_ASSETS_LOADING_IMAGE_END);
        zzfcd zzfcd = zzfcn2.zzb.zzb;
        C5537OooOoOO zzg = zzdmc.zzg(jSONObject, "images", zzfca, zzfcd, zzb2, zzbya);
        zze(zzg, zzdrr.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_END);
        C5537OooOoOO zze = zzdmc.zze(jSONObject2, "secondary_image", zzdrr.NATIVE_ASSETS_LOADING_LOGO_START);
        zze(zze, zzdrr.NATIVE_ASSETS_LOADING_LOGO_END);
        C5537OooOoOO zze2 = zzdmc.zze(jSONObject2, "app_icon", zzdrr.NATIVE_ASSETS_LOADING_ICON_START);
        zze(zze2, zzdrr.NATIVE_ASSETS_LOADING_ICON_END);
        C5537OooOoOO zzd2 = zzdmc.zzd(jSONObject2, e9.c, zzdrr.NATIVE_ASSETS_LOADING_ATTRIBUTION_START);
        zze(zzd2, zzdrr.NATIVE_ASSETS_LOADING_ATTRIBUTION_END);
        C5537OooOoOO oooOoOO = zzd2;
        C5537OooOoOO zzj = zzdmc.zzj(jSONObject, zzfca, zzfcd, zzb2, zzbya);
        zze(zzj, zzdrr.NATIVE_ASSETS_LOADING_VIDEO_END);
        if (((Boolean) zzbd.zzc().zzb(zzbde.zznr)).booleanValue() && jSONObject2.has("video")) {
            JSONObject optJSONObject = jSONObject2.optJSONObject("video");
            if (optJSONObject.has("flags") && (optJSONArray = optJSONObject.optJSONArray("flags")) != null) {
                int i = 0;
                while (true) {
                    if (i >= optJSONArray.length()) {
                        break;
                    }
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                    if (optJSONObject2 == null || !optJSONObject2.optString("key").equals("afma_video_player_type")) {
                        i++;
                    } else {
                        try {
                            if (Integer.parseInt(optJSONObject2.optString("value")) == 3) {
                                zzh = this.zzb.zzh(zzj);
                                zze(zzh, zzdrr.NATIVE_ASSETS_LOADING_MEDIA_END);
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            }
        }
        zzh = zzgdn.zzh(new Bundle());
        C5537OooOoOO oooOoOO2 = zzh;
        C5537OooOoOO zza2 = this.zzc.zza(jSONObject2, "custom_assets");
        zze(zza2, zzdrr.NATIVE_ASSETS_LOADING_CUSTOM_END);
        C5537OooOoOO zzi = this.zzb.zzi(jSONObject2, zzb2, zzbya);
        zze(zzi, zzdrr.NATIVE_ASSETS_LOADING_OMID_END);
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzb3);
        arrayList.add(zzf);
        arrayList.add(zzg);
        arrayList.add(zze);
        arrayList.add(zze2);
        arrayList.add(oooOoOO);
        arrayList.add(zzj);
        arrayList.add(oooOoOO2);
        arrayList.add(zza2);
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzfG)).booleanValue() || zzf(jSONObject)) {
            arrayList.add(zzi);
        }
        zzdll zzdll = r0;
        C5537OooOoOO oooOoOO3 = zzb3;
        C5537OooOoOO oooOoOO4 = zzf;
        C5537OooOoOO oooOoOO5 = zzi;
        C5537OooOoOO oooOoOO6 = zzj;
        zzgdl zza3 = zzgdn.zza(arrayList);
        C5537OooOoOO oooOoOO7 = oooOoOO2;
        zzgdl zzgdl = zza3;
        C5537OooOoOO oooOoOO8 = zzg;
        zzgdl zzgdl2 = zzgdl;
        zzdll zzdll2 = new zzdll(this, oooOoOO3, oooOoOO4, zze2, zze, oooOoOO, jSONObject, oooOoOO6, oooOoOO7, oooOoOO8, oooOoOO5, zza2);
        return zzgdl2.zza(zzdll, this.zza);
    }
}
