package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzfsa;
import com.google.android.gms.internal.ads.zzfse;
import com.google.android.gms.internal.ads.zzfsf;
import com.google.android.gms.internal.ads.zzfsg;
import java.io.IOException;

public final class zzad {
    public static Bundle zza(Context context, String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (TextUtils.isEmpty(str)) {
            return Bundle.EMPTY;
        }
        PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return zzb(context, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001c  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.os.Bundle zzb(android.content.Context r11, java.lang.String r12) {
        /*
            r0 = 1
            r1 = -1
            boolean r2 = android.text.TextUtils.isEmpty(r12)
            r3 = 0
            if (r2 == 0) goto L_0x000b
        L_0x0009:
            r2 = r3
            goto L_0x001a
        L_0x000b:
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0011 }
            r2.<init>(r12)     // Catch:{ JSONException -> 0x0011 }
            goto L_0x001a
        L_0x0011:
            r12 = move-exception
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r2 = "JSON parsing error"
            com.google.android.gms.ads.internal.util.client.zzo.zzf(r2, r12)
            goto L_0x0009
        L_0x001a:
            if (r2 != 0) goto L_0x001f
            android.os.Bundle r11 = android.os.Bundle.EMPTY
            return r11
        L_0x001f:
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            r4 = 0
            r5 = r4
        L_0x0026:
            int r6 = r2.length()
            if (r5 >= r6) goto L_0x00f0
            org.json.JSONObject r6 = r2.optJSONObject(r5)
            java.lang.String r7 = "bk"
            java.lang.String r7 = r6.optString(r7)
            java.lang.String r8 = "sk"
            java.lang.String r8 = r6.optString(r8)
            java.lang.String r9 = "type"
            int r6 = r6.optInt(r9, r1)
            r9 = 2
            if (r6 == 0) goto L_0x004f
            if (r6 == r0) goto L_0x004d
            if (r6 == r9) goto L_0x004b
            r6 = r4
            goto L_0x0050
        L_0x004b:
            r6 = 3
            goto L_0x0050
        L_0x004d:
            r6 = r9
            goto L_0x0050
        L_0x004f:
            r6 = r0
        L_0x0050:
            boolean r10 = android.text.TextUtils.isEmpty(r7)
            if (r10 != 0) goto L_0x00ed
            boolean r10 = android.text.TextUtils.isEmpty(r8)
            if (r10 != 0) goto L_0x00ed
            if (r6 != 0) goto L_0x0060
            goto L_0x00ed
        L_0x0060:
            r10 = 47
            com.google.android.gms.internal.ads.zzfva r10 = com.google.android.gms.internal.ads.zzfva.zzc(r10)
            com.google.android.gms.internal.ads.zzfwe r10 = com.google.android.gms.internal.ads.zzfwe.zzb(r10)
            java.util.List r8 = r10.zzf(r8)
            int r10 = r8.size()
            if (r10 > r9) goto L_0x007a
            boolean r9 = r8.isEmpty()
            if (r9 == 0) goto L_0x007c
        L_0x007a:
            r8 = r3
            goto L_0x00a5
        L_0x007c:
            int r9 = r8.size()
            if (r9 != r0) goto L_0x008d
            android.content.SharedPreferences r9 = android.preference.PreferenceManager.getDefaultSharedPreferences(r11)
            java.lang.Object r8 = r8.get(r4)
            java.lang.String r8 = (java.lang.String) r8
            goto L_0x009d
        L_0x008d:
            java.lang.Object r9 = r8.get(r4)
            java.lang.String r9 = (java.lang.String) r9
            android.content.SharedPreferences r9 = r11.getSharedPreferences(r9, r4)
            java.lang.Object r8 = r8.get(r0)
            java.lang.String r8 = (java.lang.String) r8
        L_0x009d:
            java.util.Map r9 = r9.getAll()
            java.lang.Object r8 = r9.get(r8)
        L_0x00a5:
            if (r8 == 0) goto L_0x00ed
            int r6 = r6 + r1
            if (r6 == 0) goto L_0x00e4
            if (r6 == r0) goto L_0x00ba
            boolean r6 = r8 instanceof java.lang.Boolean
            if (r6 == 0) goto L_0x00ed
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            r12.putBoolean(r7, r6)
            goto L_0x00ed
        L_0x00ba:
            boolean r6 = r8 instanceof java.lang.Integer
            if (r6 == 0) goto L_0x00c8
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r6 = r8.intValue()
            r12.putInt(r7, r6)
            goto L_0x00ed
        L_0x00c8:
            boolean r6 = r8 instanceof java.lang.Long
            if (r6 == 0) goto L_0x00d6
            java.lang.Long r8 = (java.lang.Long) r8
            long r8 = r8.longValue()
            r12.putLong(r7, r8)
            goto L_0x00ed
        L_0x00d6:
            boolean r6 = r8 instanceof java.lang.Float
            if (r6 == 0) goto L_0x00ed
            java.lang.Float r8 = (java.lang.Float) r8
            float r6 = r8.floatValue()
            r12.putFloat(r7, r6)
            goto L_0x00ed
        L_0x00e4:
            boolean r6 = r8 instanceof java.lang.String
            if (r6 == 0) goto L_0x00ed
            java.lang.String r8 = (java.lang.String) r8
            r12.putString(r7, r8)
        L_0x00ed:
            int r5 = r5 + r0
            goto L_0x0026
        L_0x00f0:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.util.zzad.zzb(android.content.Context, java.lang.String):android.os.Bundle");
    }

    public static void zzc(Context context) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzgv)).booleanValue() && context != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
        try {
            zzfse zzj = zzfse.zzj(context);
            zzfsf zzi = zzfsf.zzi(context);
            zzfsg zza = zzfsg.zza(context);
            zzj.zzk();
            zzj.zzl();
            zzi.zzj();
            zza.zzb((zzfsa) null);
        } catch (IOException e) {
            zzv.zzp().zzw(e, "clearStorageOnIdlessMode");
        }
        try {
            if (!context.getSharedPreferences("query_info_shared_prefs", 0).edit().clear().commit()) {
                throw new IOException("Failed to remove query_info_shared_prefs");
            }
        } catch (IOException e2) {
            zzv.zzp().zzw(e2, "clearStorageOnIdlessMode_scar");
        }
    }
}
