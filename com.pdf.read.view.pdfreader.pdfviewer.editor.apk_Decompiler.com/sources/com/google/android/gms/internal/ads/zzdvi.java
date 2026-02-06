package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.m5;
import com.ironsource.ne;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzdvi implements zzdwk, zzdut {
    private final zzdvt zza;
    private final zzdwl zzb;
    private final zzduu zzc;
    private final zzdvd zzd;
    private final zzdus zze;
    private final zzdwf zzf;
    private final zzdvp zzg;
    private final zzdvp zzh;
    private final String zzi;
    private final Context zzj;
    private final String zzk;
    private final Map zzl = new HashMap();
    private final Map zzm = new HashMap();
    private final Map zzn = new HashMap();
    private String zzo = JsonUtils.EMPTY_JSON;
    private JSONObject zzp;
    private long zzq = Long.MAX_VALUE;
    private zzdve zzr = zzdve.NONE;
    private boolean zzs;
    private int zzt;
    private boolean zzu;
    private zzdvh zzv = zzdvh.UNKNOWN;
    private long zzw = 0;
    private String zzx = "";

    public zzdvi(zzdvt zzdvt, zzdwl zzdwl, zzduu zzduu, Context context, VersionInfoParcel versionInfoParcel, zzdvd zzdvd, zzdwf zzdwf, zzdvp zzdvp, zzdvp zzdvp2, String str) {
        this.zza = zzdvt;
        this.zzb = zzdwl;
        this.zzc = zzduu;
        this.zze = new zzdus(context);
        this.zzi = versionInfoParcel.afmaVersion;
        this.zzk = str;
        this.zzd = zzdvd;
        this.zzf = zzdwf;
        this.zzg = zzdvp;
        this.zzh = zzdvp2;
        this.zzj = context;
        zzv.zzu().zzg(this);
    }

    private final synchronized void zzA(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                zzx(jSONObject.optBoolean("isTestMode", false), false);
                zzw((zzdve) Enum.valueOf(zzdve.class, jSONObject.optString("gesture", "NONE")), false);
                this.zzo = jSONObject.optString("networkExtras", JsonUtils.EMPTY_JSON);
                this.zzq = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
            } catch (JSONException unused) {
            }
        }
    }

    private final synchronized JSONObject zzt() throws JSONException {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.zzl.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (zzduw zzduw : (List) entry.getValue()) {
                    if (zzduw.zzg()) {
                        jSONArray.put(zzduw.zzd());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } finally {
        }
        return jSONObject;
    }

    private final void zzu() {
        this.zzu = true;
        this.zzd.zzc();
        this.zza.zzi(this);
        this.zzb.zzd(this);
        this.zzc.zzd(this);
        this.zzf.zzf(this);
        zzbcv zzbcv = zzbde.zzjT;
        if (!TextUtils.isEmpty((CharSequence) zzbd.zzc().zzb(zzbcv))) {
            this.zzg.zzb(PreferenceManager.getDefaultSharedPreferences(this.zzj), Arrays.asList(((String) zzbd.zzc().zzb(zzbcv)).split(",")));
        }
        zzbcv zzbcv2 = zzbde.zzjU;
        if (!TextUtils.isEmpty((CharSequence) zzbd.zzc().zzb(zzbcv2))) {
            this.zzh.zzb(this.zzj.getSharedPreferences(AppLovinMediationProvider.ADMOB, 0), Arrays.asList(((String) zzbd.zzc().zzb(zzbcv2)).split(",")));
        }
        zzA(zzv.zzp().zzi().zzk());
        this.zzx = zzv.zzp().zzi().zzl();
    }

    private final void zzv() {
        zzv.zzp().zzi().zzB(zzd());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0025, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void zzw(com.google.android.gms.internal.ads.zzdve r2, boolean r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.zzdve r0 = r1.zzr     // Catch:{ all -> 0x0010 }
            if (r0 != r2) goto L_0x0006
            goto L_0x0024
        L_0x0006:
            boolean r0 = r1.zzq()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            r1.zzy()     // Catch:{ all -> 0x0010 }
            goto L_0x0012
        L_0x0010:
            r2 = move-exception
            goto L_0x0026
        L_0x0012:
            r1.zzr = r2     // Catch:{ all -> 0x0010 }
            boolean r2 = r1.zzq()     // Catch:{ all -> 0x0010 }
            if (r2 == 0) goto L_0x001d
            r1.zzz()     // Catch:{ all -> 0x0010 }
        L_0x001d:
            if (r3 == 0) goto L_0x0024
            r1.zzv()     // Catch:{ all -> 0x0010 }
            monitor-exit(r1)
            return
        L_0x0024:
            monitor-exit(r1)
            return
        L_0x0026:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzw(com.google.android.gms.internal.ads.zzdve, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003e, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0038 A[Catch:{ all -> 0x0027 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void zzx(boolean r2, boolean r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.zzs     // Catch:{ all -> 0x0027 }
            if (r0 != r2) goto L_0x0006
            goto L_0x003d
        L_0x0006:
            r1.zzs = r2     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x002d
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zzjE     // Catch:{ all -> 0x0027 }
            com.google.android.gms.internal.ads.zzbdc r0 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0027 }
            java.lang.Object r2 = r0.zzb(r2)     // Catch:{ all -> 0x0027 }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x0027 }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x0027 }
            if (r2 == 0) goto L_0x0029
            com.google.android.gms.ads.internal.util.zzay r2 = com.google.android.gms.ads.internal.zzv.zzu()     // Catch:{ all -> 0x0027 }
            boolean r2 = r2.zzl()     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x002d
            goto L_0x0029
        L_0x0027:
            r2 = move-exception
            goto L_0x003f
        L_0x0029:
            r1.zzz()     // Catch:{ all -> 0x0027 }
            goto L_0x0036
        L_0x002d:
            boolean r2 = r1.zzq()     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x0036
            r1.zzy()     // Catch:{ all -> 0x0027 }
        L_0x0036:
            if (r3 == 0) goto L_0x003d
            r1.zzv()     // Catch:{ all -> 0x0027 }
            monitor-exit(r1)
            return
        L_0x003d:
            monitor-exit(r1)
            return
        L_0x003f:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzx(boolean, boolean):void");
    }

    private final synchronized void zzy() {
        int ordinal = this.zzr.ordinal();
        if (ordinal == 1) {
            this.zzb.zzb();
        } else if (ordinal == 2) {
            this.zzc.zzb();
        }
    }

    private final synchronized void zzz() {
        int ordinal = this.zzr.ordinal();
        if (ordinal == 1) {
            this.zzb.zzc();
        } else if (ordinal == 2) {
            this.zzc.zzc();
        }
    }

    public final zzdve zza() {
        return this.zzr;
    }

    public final synchronized C5537OooOoOO zzb(String str) {
        zzcak zzcak;
        try {
            zzcak = new zzcak();
            Map map = this.zzm;
            if (map.containsKey(str)) {
                zzcak.zzc((zzduw) map.get(str));
            } else {
                Map map2 = this.zzn;
                if (!map2.containsKey(str)) {
                    map2.put(str, new ArrayList());
                }
                ((List) map2.get(str)).add(zzcak);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzcak;
    }

    public final synchronized String zzc() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjp)).booleanValue()) {
            if (zzq()) {
                if (this.zzq < zzv.zzD().currentTimeMillis() / 1000) {
                    this.zzo = JsonUtils.EMPTY_JSON;
                    this.zzq = Long.MAX_VALUE;
                    return "";
                } else if (!this.zzo.equals(JsonUtils.EMPTY_JSON)) {
                    return this.zzo;
                }
            }
        }
        return "";
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:1|2|3|4|5|(1:7)|9|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0036 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String zzd() {
        /*
            r7 = this;
            monitor-enter(r7)
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x0034 }
            r0.<init>()     // Catch:{ all -> 0x0034 }
            java.lang.String r1 = "isTestMode"
            boolean r2 = r7.zzs     // Catch:{ JSONException -> 0x0036 }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x0036 }
            java.lang.String r1 = "gesture"
            com.google.android.gms.internal.ads.zzdve r2 = r7.zzr     // Catch:{ JSONException -> 0x0036 }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x0036 }
            long r1 = r7.zzq     // Catch:{ JSONException -> 0x0036 }
            com.google.android.gms.common.util.Clock r3 = com.google.android.gms.ads.internal.zzv.zzD()     // Catch:{ JSONException -> 0x0036 }
            long r3 = r3.currentTimeMillis()     // Catch:{ JSONException -> 0x0036 }
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0036
            java.lang.String r1 = "networkExtras"
            java.lang.String r2 = r7.zzo     // Catch:{ JSONException -> 0x0036 }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x0036 }
            java.lang.String r1 = "networkExtrasExpirationSecs"
            long r2 = r7.zzq     // Catch:{ JSONException -> 0x0036 }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x0036 }
            goto L_0x0036
        L_0x0034:
            r0 = move-exception
            goto L_0x003c
        L_0x0036:
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0034 }
            monitor-exit(r7)
            return r0
        L_0x003c:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzd():java.lang.String");
    }

    public final synchronized JSONObject zze() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            jSONObject = new JSONObject();
            jSONObject.put(ne.G, "ANDROID");
            String str = this.zzk;
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("sdkVersion", "afma-sdk-a-v" + str);
            }
            jSONObject.put("internalSdkVersion", this.zzi);
            jSONObject.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("adapters", this.zzd.zza());
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzjQ)).booleanValue()) {
                String zzn2 = zzv.zzp().zzn();
                if (!TextUtils.isEmpty(zzn2)) {
                    jSONObject.put(ne.K, zzn2);
                }
            }
            if (this.zzq < zzv.zzD().currentTimeMillis() / 1000) {
                this.zzo = JsonUtils.EMPTY_JSON;
            }
            jSONObject.put("networkExtras", this.zzo);
            jSONObject.put("adSlots", zzt());
            jSONObject.put("appInfo", this.zze.zza());
            String zzc2 = zzv.zzp().zzi().zzg().zzc();
            if (!TextUtils.isEmpty(zzc2)) {
                jSONObject.put("cld", new JSONObject(zzc2));
            }
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzjF)).booleanValue() && (jSONObject2 = this.zzp) != null) {
                String str2 = "Server data: " + jSONObject2.toString();
                int i = zze.zza;
                zzo.zze(str2);
                jSONObject.put(m5.s, this.zzp);
            }
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzjE)).booleanValue()) {
                jSONObject.put("openAction", this.zzv);
                jSONObject.put("gesture", this.zzr);
            }
            jSONObject.put("isGamRegisteredTestDevice", zzv.zzu().zzl());
            zzv.zzr();
            zzbb.zzb();
            jSONObject.put("isSimulator", zzf.zzw());
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzjS)).booleanValue()) {
                jSONObject.put("uiStorage", new JSONObject(this.zzx));
            }
            if (!TextUtils.isEmpty((CharSequence) zzbd.zzc().zzb(zzbde.zzjU))) {
                jSONObject.put("gmaDisk", this.zzh.zza());
            }
            if (!TextUtils.isEmpty((CharSequence) zzbd.zzc().zzb(zzbde.zzjT))) {
                jSONObject.put("userDisk", this.zzg.zza());
            }
        } catch (JSONException e) {
            zzv.zzp().zzv(e, "Inspector.toJson");
            int i2 = zze.zza;
            zzo.zzk("Ad inspector encountered an error", e);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzf(java.lang.String r4, com.google.android.gms.internal.ads.zzduw r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjp     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0038 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r0 == 0) goto L_0x009b
            boolean r0 = r3.zzq()     // Catch:{ all -> 0x0038 }
            if (r0 != 0) goto L_0x001b
            goto L_0x009b
        L_0x001b:
            int r0 = r3.zzt     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzjr     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ all -> 0x0038 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0038 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0038 }
            if (r0 < r1) goto L_0x003a
            int r4 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0038 }
            java.lang.String r4 = "Maximum number of ad requests stored reached. Dropping the current request."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r4)     // Catch:{ all -> 0x0038 }
            monitor-exit(r3)
            return
        L_0x0038:
            r4 = move-exception
            goto L_0x009d
        L_0x003a:
            java.util.Map r0 = r3.zzl     // Catch:{ all -> 0x0038 }
            boolean r1 = r0.containsKey(r4)     // Catch:{ all -> 0x0038 }
            if (r1 != 0) goto L_0x004a
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0038 }
            r1.<init>()     // Catch:{ all -> 0x0038 }
            r0.put(r4, r1)     // Catch:{ all -> 0x0038 }
        L_0x004a:
            int r1 = r3.zzt     // Catch:{ all -> 0x0038 }
            int r1 = r1 + 1
            r3.zzt = r1     // Catch:{ all -> 0x0038 }
            java.lang.Object r4 = r0.get(r4)     // Catch:{ all -> 0x0038 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0038 }
            r4.add(r5)     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzjN     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzbdc r0 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0038 }
            java.lang.Object r4 = r0.zzb(r4)     // Catch:{ all -> 0x0038 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0038 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0038 }
            if (r4 == 0) goto L_0x009b
            java.lang.String r4 = r5.zzc()     // Catch:{ all -> 0x0038 }
            java.util.Map r0 = r3.zzm     // Catch:{ all -> 0x0038 }
            r0.put(r4, r5)     // Catch:{ all -> 0x0038 }
            java.util.Map r0 = r3.zzn     // Catch:{ all -> 0x0038 }
            boolean r1 = r0.containsKey(r4)     // Catch:{ all -> 0x0038 }
            if (r1 == 0) goto L_0x009b
            java.lang.Object r4 = r0.get(r4)     // Catch:{ all -> 0x0038 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0038 }
            java.util.Iterator r0 = r4.iterator()     // Catch:{ all -> 0x0038 }
        L_0x0086:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0038 }
            if (r1 == 0) goto L_0x0096
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0038 }
            com.google.android.gms.internal.ads.zzcak r1 = (com.google.android.gms.internal.ads.zzcak) r1     // Catch:{ all -> 0x0038 }
            r1.zzc(r5)     // Catch:{ all -> 0x0038 }
            goto L_0x0086
        L_0x0096:
            r4.clear()     // Catch:{ all -> 0x0038 }
            monitor-exit(r3)
            return
        L_0x009b:
            monitor-exit(r3)
            return
        L_0x009d:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzf(java.lang.String, com.google.android.gms.internal.ads.zzduw):void");
    }

    public final void zzg() {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzjp)).booleanValue()) {
            if (!((Boolean) zzbd.zzc().zzb(zzbde.zzjE)).booleanValue() || !zzv.zzp().zzi().zzM()) {
                String zzk2 = zzv.zzp().zzi().zzk();
                if (!TextUtils.isEmpty(zzk2)) {
                    try {
                        if (new JSONObject(zzk2).optBoolean("isTestMode", false)) {
                            zzu();
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else {
                zzu();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:11|12|13|14) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:23|24|25|26) */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r4 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Ad inspector had an internal error.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0042, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0015 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x003a */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:11:0x0015=Splitter:B:11:0x0015, B:23:0x003a=Splitter:B:23:0x003a} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzh(com.google.android.gms.ads.internal.client.zzdn r4, com.google.android.gms.internal.ads.zzdvh r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.zzq()     // Catch:{ all -> 0x0013 }
            r1 = 0
            if (r0 != 0) goto L_0x001e
            r5 = 18
            com.google.android.gms.ads.internal.client.zze r5 = com.google.android.gms.internal.ads.zzfdx.zzd(r5, r1, r1)     // Catch:{ RemoteException -> 0x0015 }
            r4.zze(r5)     // Catch:{ RemoteException -> 0x0015 }
            monitor-exit(r3)
            return
        L_0x0013:
            r4 = move-exception
            goto L_0x005d
        L_0x0015:
            int r4 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r4)     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)
            return
        L_0x001e:
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjp     // Catch:{ all -> 0x0013 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0013 }
            java.lang.Object r0 = r2.zzb(r0)     // Catch:{ all -> 0x0013 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0013 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x0043
            r5 = 1
            com.google.android.gms.ads.internal.client.zze r5 = com.google.android.gms.internal.ads.zzfdx.zzd(r5, r1, r1)     // Catch:{ RemoteException -> 0x003a }
            r4.zze(r5)     // Catch:{ RemoteException -> 0x003a }
            monitor-exit(r3)
            return
        L_0x003a:
            int r4 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = "Ad inspector had an internal error."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r4)     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)
            return
        L_0x0043:
            r3.zzv = r5     // Catch:{ all -> 0x0013 }
            com.google.android.gms.internal.ads.zzdvt r5 = r3.zza     // Catch:{ all -> 0x0013 }
            com.google.android.gms.internal.ads.zzbkz r0 = new com.google.android.gms.internal.ads.zzbkz     // Catch:{ all -> 0x0013 }
            r0.<init>(r3)     // Catch:{ all -> 0x0013 }
            com.google.android.gms.internal.ads.zzdwf r1 = r3.zzf     // Catch:{ all -> 0x0013 }
            com.google.android.gms.internal.ads.zzbks r2 = new com.google.android.gms.internal.ads.zzbks     // Catch:{ all -> 0x0013 }
            r2.<init>(r1)     // Catch:{ all -> 0x0013 }
            com.google.android.gms.internal.ads.zzbkg r1 = new com.google.android.gms.internal.ads.zzbkg     // Catch:{ all -> 0x0013 }
            r1.<init>(r3)     // Catch:{ all -> 0x0013 }
            r5.zzj(r4, r0, r2, r1)     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)
            return
        L_0x005d:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzh(com.google.android.gms.ads.internal.client.zzdn, com.google.android.gms.internal.ads.zzdvh):void");
    }

    public final synchronized void zzi(String str, long j) {
        this.zzo = str;
        this.zzq = j;
        zzv();
    }

    public final synchronized void zzj(String str) {
        this.zzx = str;
        zzv.zzp().zzi().zzC(this.zzx);
    }

    public final synchronized void zzk(long j) {
        this.zzw += j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        if (r2 != false) goto L_0x000c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzl(boolean r2) {
        /*
            r1 = this;
            boolean r0 = r1.zzu
            if (r0 != 0) goto L_0x000a
            if (r2 == 0) goto L_0x0015
            r1.zzu()
            goto L_0x000c
        L_0x000a:
            if (r2 == 0) goto L_0x0015
        L_0x000c:
            boolean r2 = r1.zzs
            if (r2 == 0) goto L_0x0011
            goto L_0x0015
        L_0x0011:
            r1.zzz()
            return
        L_0x0015:
            boolean r2 = r1.zzq()
            if (r2 != 0) goto L_0x001e
            r1.zzy()
        L_0x001e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzl(boolean):void");
    }

    public final void zzm(zzdve zzdve) {
        zzw(zzdve, true);
    }

    public final synchronized void zzn(JSONObject jSONObject) {
        this.zzp = jSONObject;
    }

    public final void zzo(boolean z) {
        if (!this.zzu && z) {
            zzu();
        }
        zzx(z, true);
    }

    public final boolean zzp() {
        return this.zzp != null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean zzq() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzjE     // Catch:{ all -> 0x0025 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0025 }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x0025 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x002a
            boolean r0 = r2.zzs     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0027
            com.google.android.gms.ads.internal.util.zzay r0 = com.google.android.gms.ads.internal.zzv.zzu()     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.zzl()     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0022
            goto L_0x0027
        L_0x0022:
            monitor-exit(r2)
            r0 = 0
            return r0
        L_0x0025:
            r0 = move-exception
            goto L_0x002e
        L_0x0027:
            monitor-exit(r2)
            r0 = 1
            return r0
        L_0x002a:
            boolean r0 = r2.zzs     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return r0
        L_0x002e:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvi.zzq():boolean");
    }

    public final synchronized boolean zzr() {
        return this.zzs;
    }

    public final boolean zzs() {
        return this.zzw < ((Long) zzbd.zzc().zzb(zzbde.zzjK)).longValue();
    }
}
