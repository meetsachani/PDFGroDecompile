package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzbdc implements SharedPreferences.OnSharedPreferenceChangeListener {
    volatile boolean zza = false;
    private final Object zzb = new Object();
    private final ConditionVariable zzc = new ConditionVariable();
    private volatile boolean zzd = false;
    @Nullable
    private SharedPreferences zze = null;
    private Bundle zzf = new Bundle();
    private Context zzg;
    private JSONObject zzh = new JSONObject();
    private boolean zzi = false;
    private boolean zzj = false;

    private final void zzg(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.zzh = new JSONObject((String) zzbdg.zza(new zzbcz(sharedPreferences)));
            } catch (JSONException unused) {
            }
        }
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zzg(sharedPreferences);
        }
    }

    public final Object zzb(zzbcv zzbcv) {
        if (!this.zzc.block(5000)) {
            synchronized (this.zzb) {
                try {
                    if (!this.zza) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!this.zzd || this.zze == null || this.zzj) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null) {
                    if (this.zzj) {
                    }
                }
                Object zzl = zzbcv.zzl();
                return zzl;
            }
        }
        if (zzbcv.zze() != 2) {
            return (zzbcv.zze() != 1 || !this.zzh.has(zzbcv.zzm())) ? zzbdg.zza(new zzbda(this, zzbcv)) : zzbcv.zza(this.zzh);
        }
        Bundle bundle = this.zzf;
        return bundle == null ? zzbcv.zzl() : zzbcv.zzb(bundle);
    }

    public final Object zzc(zzbcv zzbcv) {
        return (this.zzd || this.zza) ? zzb(zzbcv) : zzbcv.zzl();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:71:0x011a, code lost:
        if (new org.json.JSONObject((java.lang.String) com.google.android.gms.internal.ads.zzbdg.zza(new com.google.android.gms.internal.ads.zzbcy(r3))).optBoolean("local_flags_enabled") != false) goto L_0x011c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0120 A[SYNTHETIC, Splitter:B:76:0x0120] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0129 A[SYNTHETIC, Splitter:B:80:0x0129] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzd(android.content.Context r11) {
        /*
            r10 = this;
            boolean r0 = r10.zzd
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            java.lang.Object r0 = r10.zzb
            monitor-enter(r0)
            boolean r1 = r10.zzd     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0011
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x000e:
            r11 = move-exception
            goto L_0x015f
        L_0x0011:
            boolean r1 = r10.zza     // Catch:{ all -> 0x000e }
            r2 = 1
            if (r1 != 0) goto L_0x0018
            r10.zza = r2     // Catch:{ all -> 0x000e }
        L_0x0018:
            java.lang.String r1 = r11.getPackageName()     // Catch:{ all -> 0x000e }
            java.lang.String r3 = "com.google.android.gms"
            boolean r1 = android.text.TextUtils.equals(r1, r3)     // Catch:{ all -> 0x000e }
            r10.zzi = r1     // Catch:{ all -> 0x000e }
            android.content.Context r1 = r11.getApplicationContext()     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x002e
            android.content.Context r11 = r11.getApplicationContext()     // Catch:{ all -> 0x000e }
        L_0x002e:
            r10.zzg = r11     // Catch:{ all -> 0x000e }
            com.google.android.gms.common.wrappers.PackageManagerWrapper r11 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r11)     // Catch:{ NameNotFoundException | NullPointerException -> 0x0044 }
            android.content.Context r1 = r10.zzg     // Catch:{ NameNotFoundException | NullPointerException -> 0x0044 }
            java.lang.String r1 = r1.getPackageName()     // Catch:{ NameNotFoundException | NullPointerException -> 0x0044 }
            r3 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r11 = r11.getApplicationInfo(r1, r3)     // Catch:{ NameNotFoundException | NullPointerException -> 0x0044 }
            android.os.Bundle r11 = r11.metaData     // Catch:{ NameNotFoundException | NullPointerException -> 0x0044 }
            r10.zzf = r11     // Catch:{ NameNotFoundException | NullPointerException -> 0x0044 }
        L_0x0044:
            r11 = 0
            android.content.Context r1 = r10.zzg     // Catch:{ all -> 0x0057 }
            android.content.Context r3 = com.google.android.gms.common.GooglePlayServicesUtilLight.getRemoteContext(r1)     // Catch:{ all -> 0x0057 }
            if (r3 != 0) goto L_0x0055
            if (r1 == 0) goto L_0x0055
            android.content.Context r3 = r1.getApplicationContext()     // Catch:{ all -> 0x0057 }
            if (r3 == 0) goto L_0x005a
        L_0x0055:
            r1 = r3
            goto L_0x005a
        L_0x0057:
            r1 = move-exception
            goto L_0x0157
        L_0x005a:
            if (r1 == 0) goto L_0x0064
            com.google.android.gms.ads.internal.client.zzbd.zzb()     // Catch:{ all -> 0x0057 }
            android.content.SharedPreferences r3 = com.google.android.gms.internal.ads.zzbcx.zza(r1)     // Catch:{ all -> 0x0057 }
            goto L_0x0065
        L_0x0064:
            r3 = 0
        L_0x0065:
            if (r3 == 0) goto L_0x006f
            com.google.android.gms.internal.ads.zzbdb r4 = new com.google.android.gms.internal.ads.zzbdb     // Catch:{ all -> 0x0057 }
            r4.<init>(r10, r3)     // Catch:{ all -> 0x0057 }
            com.google.android.gms.internal.ads.zzbfv.zzc(r4)     // Catch:{ all -> 0x0057 }
        L_0x006f:
            boolean r3 = r10.zzi     // Catch:{ all -> 0x0057 }
            r4 = 0
            if (r3 != 0) goto L_0x00a7
            com.google.android.gms.internal.ads.zzbeo r3 = com.google.android.gms.internal.ads.zzbew.zzd     // Catch:{ all -> 0x0057 }
            java.lang.Object r6 = r3.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0057 }
            long r6 = r6.longValue()     // Catch:{ all -> 0x0057 }
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x00a7
            android.content.Context r6 = r10.zzg     // Catch:{ all -> 0x0057 }
            int r6 = com.google.android.gms.internal.ads.zzbco.zza(r6)     // Catch:{ all -> 0x0057 }
            long r6 = (long) r6     // Catch:{ all -> 0x0057 }
            java.lang.Object r3 = r3.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0057 }
            long r8 = r3.longValue()     // Catch:{ all -> 0x0057 }
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x00a7
            r10.zzj = r2     // Catch:{ all -> 0x0057 }
            r10.zzd = r2     // Catch:{ all -> 0x0057 }
            r10.zza = r11     // Catch:{ all -> 0x000e }
            android.os.ConditionVariable r11 = r10.zzc     // Catch:{ all -> 0x000e }
            r11.open()     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x00a7:
            boolean r3 = r10.zzi     // Catch:{ all -> 0x0057 }
            if (r3 != 0) goto L_0x00dd
            com.google.android.gms.internal.ads.zzbeo r3 = com.google.android.gms.internal.ads.zzbew.zzf     // Catch:{ all -> 0x0057 }
            java.lang.Object r6 = r3.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0057 }
            long r6 = r6.longValue()     // Catch:{ all -> 0x0057 }
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x00dd
            android.content.Context r4 = r10.zzg     // Catch:{ all -> 0x0057 }
            int r4 = com.google.android.gms.internal.ads.zzbco.zzb(r4)     // Catch:{ all -> 0x0057 }
            long r4 = (long) r4     // Catch:{ all -> 0x0057 }
            java.lang.Object r3 = r3.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0057 }
            long r6 = r3.longValue()     // Catch:{ all -> 0x0057 }
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 < 0) goto L_0x00dd
            r10.zzj = r2     // Catch:{ all -> 0x0057 }
            r10.zzd = r2     // Catch:{ all -> 0x0057 }
            r10.zza = r11     // Catch:{ all -> 0x000e }
            android.os.ConditionVariable r11 = r10.zzc     // Catch:{ all -> 0x000e }
            r11.open()     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x00dd:
            android.content.Context r3 = r10.zzg     // Catch:{ all -> 0x0057 }
            com.google.android.gms.internal.ads.zzbeo r4 = com.google.android.gms.internal.ads.zzbfe.zzg     // Catch:{ all -> 0x0057 }
            java.lang.Object r4 = r4.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0057 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0057 }
            if (r4 == 0) goto L_0x00ee
            goto L_0x011c
        L_0x00ee:
            com.google.android.gms.internal.ads.zzbeo r4 = com.google.android.gms.internal.ads.zzbfe.zzh     // Catch:{ all -> 0x0057 }
            java.lang.Object r4 = r4.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0057 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0057 }
            if (r4 == 0) goto L_0x011e
            java.lang.String r4 = "admob"
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r4, r11)     // Catch:{ all -> 0x0057 }
            if (r3 == 0) goto L_0x011e
            com.google.android.gms.internal.ads.zzbcy r4 = new com.google.android.gms.internal.ads.zzbcy     // Catch:{ all -> 0x0057 }
            r4.<init>(r3)     // Catch:{ all -> 0x0057 }
            java.lang.Object r3 = com.google.android.gms.internal.ads.zzbdg.zza(r4)     // Catch:{ all -> 0x0057 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0057 }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x011e }
            r4.<init>(r3)     // Catch:{ JSONException -> 0x011e }
            java.lang.String r3 = "local_flags_enabled"
            boolean r3 = r4.optBoolean(r3)     // Catch:{ JSONException -> 0x011e }
            if (r3 == 0) goto L_0x011e
        L_0x011c:
            android.content.Context r1 = r10.zzg     // Catch:{ all -> 0x0057 }
        L_0x011e:
            if (r1 != 0) goto L_0x0129
            r10.zza = r11     // Catch:{ all -> 0x000e }
            android.os.ConditionVariable r11 = r10.zzc     // Catch:{ all -> 0x000e }
            r11.open()     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x0129:
            com.google.android.gms.ads.internal.client.zzbd.zzb()     // Catch:{ all -> 0x0057 }
            android.content.SharedPreferences r1 = com.google.android.gms.internal.ads.zzbcx.zza(r1)     // Catch:{ all -> 0x0057 }
            r10.zze = r1     // Catch:{ all -> 0x0057 }
            com.google.android.gms.internal.ads.zzbeo r1 = com.google.android.gms.internal.ads.zzbfe.zza     // Catch:{ all -> 0x0057 }
            java.lang.Object r1 = r1.zze()     // Catch:{ all -> 0x0057 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x0057 }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x0057 }
            if (r1 != 0) goto L_0x0147
            android.content.SharedPreferences r1 = r10.zze     // Catch:{ all -> 0x0057 }
            if (r1 == 0) goto L_0x0147
            r1.registerOnSharedPreferenceChangeListener(r10)     // Catch:{ all -> 0x0057 }
        L_0x0147:
            android.content.SharedPreferences r1 = r10.zze     // Catch:{ all -> 0x0057 }
            r10.zzg(r1)     // Catch:{ all -> 0x0057 }
            r10.zzd = r2     // Catch:{ all -> 0x0057 }
            r10.zza = r11     // Catch:{ all -> 0x000e }
            android.os.ConditionVariable r11 = r10.zzc     // Catch:{ all -> 0x000e }
            r11.open()     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return
        L_0x0157:
            r10.zza = r11     // Catch:{ all -> 0x000e }
            android.os.ConditionVariable r11 = r10.zzc     // Catch:{ all -> 0x000e }
            r11.open()     // Catch:{ all -> 0x000e }
            throw r1     // Catch:{ all -> 0x000e }
        L_0x015f:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbdc.zzd(android.content.Context):void");
    }

    public final boolean zze() {
        return this.zzj;
    }

    public final boolean zzf() {
        return this.zzi;
    }
}
