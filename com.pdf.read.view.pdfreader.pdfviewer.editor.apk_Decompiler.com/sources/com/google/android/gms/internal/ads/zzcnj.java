package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zzab;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.ch;
import com.ironsource.d9;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzcnj implements zzbop {
    private final Context zza;
    private final zzayz zzb;
    private final PowerManager zzc;

    public zzcnj(Context context, zzayz zzayz) {
        this.zza = context;
        this.zzb = zzayz;
        this.zzc = (PowerManager) context.getSystemService("power");
    }

    /* renamed from: zza */
    public final JSONObject zzb(zzcnm zzcnm) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        zzazc zzazc = zzcnm.zzf;
        if (zzazc == null) {
            jSONObject = new JSONObject();
        } else {
            zzayz zzayz = this.zzb;
            if (zzayz.zzd() != null) {
                boolean z = zzazc.zza;
                JSONObject jSONObject3 = new JSONObject();
                JSONObject put = jSONObject3.put("afmaVersion", zzayz.zzb()).put("activeViewJSON", zzayz.zzd()).put("timestamp", zzcnm.zzd).put("adFormat", zzayz.zza()).put("hashCode", zzayz.zzc()).put("isMraid", false).put("isStopped", false).put("isPaused", zzcnm.zzb).put("isNative", zzayz.zze()).put("isScreenOn", this.zzc.isInteractive()).put("appMuted", zzv.zzt().zze()).put("appVolume", (double) zzv.zzt().zza());
                Context context = this.zza;
                put.put(d9.i.P, (double) zzab.zzb(context.getApplicationContext()));
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                JSONObject put2 = jSONObject3.put("windowVisibility", zzazc.zzb).put("isAttachedToWindow", z);
                JSONObject jSONObject4 = new JSONObject();
                Rect rect = zzazc.zzc;
                JSONObject put3 = put2.put("viewBox", jSONObject4.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, rect.top).put("bottom", rect.bottom).put("left", rect.left).put(TtmlNode.RIGHT, rect.right));
                JSONObject jSONObject5 = new JSONObject();
                Rect rect2 = zzazc.zzd;
                JSONObject put4 = put3.put("adBox", jSONObject5.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put(TtmlNode.RIGHT, rect2.right));
                JSONObject jSONObject6 = new JSONObject();
                Rect rect3 = zzazc.zze;
                JSONObject put5 = put4.put("globalVisibleBox", jSONObject6.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put(TtmlNode.RIGHT, rect3.right)).put("globalVisibleBoxVisible", zzazc.zzf);
                JSONObject jSONObject7 = new JSONObject();
                Rect rect4 = zzazc.zzg;
                JSONObject put6 = put5.put("localVisibleBox", jSONObject7.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put(TtmlNode.RIGHT, rect4.right)).put("localVisibleBoxVisible", zzazc.zzh);
                JSONObject jSONObject8 = new JSONObject();
                Rect rect5 = zzazc.zzi;
                put6.put("hitBox", jSONObject8.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put(TtmlNode.RIGHT, rect5.right)).put("screenDensity", (double) displayMetrics.density);
                jSONObject3.put(ch.k, zzcnm.zza);
                if (((Boolean) zzbd.zzc().zzb(zzbde.zzbC)).booleanValue()) {
                    JSONArray jSONArray2 = new JSONArray();
                    List<Rect> list = zzazc.zzk;
                    if (list != null) {
                        for (Rect rect6 : list) {
                            jSONArray2.put(new JSONObject().put(ViewHierarchyConstants.DIMENSION_TOP_KEY, rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put(TtmlNode.RIGHT, rect6.right));
                        }
                    }
                    jSONObject3.put("scrollableContainerBoxes", jSONArray2);
                }
                if (!TextUtils.isEmpty(zzcnm.zze)) {
                    jSONObject3.put("doneReasonCode", "u");
                }
                jSONObject = jSONObject3;
            } else {
                throw new JSONException("Active view Info cannot be null.");
            }
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
