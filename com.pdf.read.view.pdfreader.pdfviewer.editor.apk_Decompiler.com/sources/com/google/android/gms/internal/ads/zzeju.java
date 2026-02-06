package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.artifex.mupdf.fitz.Document;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.ironsource.ne;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzeju {
    private final Map zza = new HashMap();
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final Map zze = new HashMap();
    private final Executor zzf;
    @Nullable
    private JSONObject zzg;

    public zzeju(Executor executor) {
        this.zzf = executor;
    }

    private final synchronized zzfyt zzh(String str) {
        HashMap hashMap;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(zzv.zzp().zzi().zzg().zzc())) {
                    boolean matches = Pattern.matches((String) zzbd.zzc().zzb(zzbde.zzdx), str);
                    boolean matches2 = Pattern.matches((String) zzbd.zzc().zzb(zzbde.zzdy), str);
                    if (matches) {
                        hashMap = new HashMap(this.zze);
                    } else if (matches2) {
                        hashMap = new HashMap(this.zzd);
                    }
                    return zzfyt.zzc(hashMap);
                }
            }
            return zzfyt.zzd();
        } finally {
        }
    }

    private final synchronized List zzi(JSONObject jSONObject, String str) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle zzo = zzo(jSONObject.optJSONObject("data"));
                JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (optJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i, "");
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList2.add(optString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str2 = (String) arrayList2.get(i2);
                        zzg(str2);
                        if (((zzejw) this.zza.get(str2)) != null) {
                            arrayList.add(new zzejw(str2, str, zzo));
                        }
                    }
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final synchronized void zzj() {
        this.zzb.clear();
        this.zza.clear();
        this.zze.clear();
        this.zzd.clear();
        zzm();
        zzn();
        zzk();
    }

    private final synchronized void zzk() {
        try {
            if (!((Boolean) zzbfk.zzb.zze()).booleanValue()) {
                if (((Boolean) zzbd.zzc().zzb(zzbde.zzbY)).booleanValue()) {
                    JSONObject zzf2 = zzv.zzp().zzi().zzg().zzf();
                    if (zzf2 != null) {
                        JSONArray jSONArray = zzf2.getJSONArray("adapter_settings");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String optString = jSONObject.optString("adapter_class_name");
                            JSONArray optJSONArray = jSONObject.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(optString) && optJSONArray != null) {
                                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                                    boolean optBoolean = jSONObject2.optBoolean("enable_rendering", false);
                                    boolean optBoolean2 = jSONObject2.optBoolean("collect_secure_signals", false);
                                    boolean optBoolean3 = jSONObject2.optBoolean("collect_secure_signals_on_full_app", false);
                                    String optString2 = jSONObject2.optString(ne.G);
                                    zzejy zzejy = new zzejy(optString, optBoolean2, optBoolean, optBoolean3, new Bundle());
                                    if (optString2.equals("ADMOB")) {
                                        this.zzd.put(optString, zzejy);
                                    } else if (optString2.equals("AD_MANAGER")) {
                                        this.zze.put(optString, zzejy);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (JSONException e) {
            zze.zzb("Malformed config loading JSON.", e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0038, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized void zzl(java.lang.String r3, java.lang.String r4, java.util.List r5) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x0037
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x001d }
            if (r0 != 0) goto L_0x0037
            java.util.Map r0 = r2.zzc     // Catch:{ all -> 0x001d }
            java.lang.Object r1 = r0.get(r3)     // Catch:{ all -> 0x001d }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ all -> 0x001d }
            if (r1 != 0) goto L_0x001f
            java.util.HashMap r1 = new java.util.HashMap     // Catch:{ all -> 0x001d }
            r1.<init>()     // Catch:{ all -> 0x001d }
            goto L_0x001f
        L_0x001d:
            r3 = move-exception
            goto L_0x0039
        L_0x001f:
            r0.put(r3, r1)     // Catch:{ all -> 0x001d }
            java.lang.Object r3 = r1.get(r4)     // Catch:{ all -> 0x001d }
            java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x001d }
            if (r3 != 0) goto L_0x002f
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x001d }
            r3.<init>()     // Catch:{ all -> 0x001d }
        L_0x002f:
            r3.addAll(r5)     // Catch:{ all -> 0x001d }
            r1.put(r4, r3)     // Catch:{ all -> 0x001d }
            monitor-exit(r2)
            return
        L_0x0037:
            monitor-exit(r2)
            return
        L_0x0039:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeju.zzl(java.lang.String, java.lang.String, java.util.List):void");
    }

    private final synchronized void zzm() {
        try {
            JSONObject zzf2 = zzv.zzp().zzi().zzg().zzf();
            if (zzf2 != null) {
                JSONArray optJSONArray = zzf2.optJSONArray("ad_unit_id_settings");
                this.zzg = zzf2.optJSONObject("ad_unit_patterns");
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject jSONObject = optJSONArray.getJSONObject(i);
                        String lowerCase = ((Boolean) zzbd.zzc().zzb(zzbde.zzlq)).booleanValue() ? jSONObject.optString("ad_unit_id", "").toLowerCase(Locale.ROOT) : jSONObject.optString("ad_unit_id", "");
                        String optString = jSONObject.optString(Document.META_FORMAT, "");
                        ArrayList arrayList = new ArrayList();
                        JSONObject optJSONObject = jSONObject.optJSONObject("mediation_config");
                        if (optJSONObject != null) {
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("ad_networks");
                            if (optJSONArray2 != null) {
                                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                    arrayList.addAll(zzi(optJSONArray2.getJSONObject(i2), optString));
                                }
                            }
                        }
                        zzl(optString, lowerCase, arrayList);
                    }
                }
            }
        } catch (JSONException e) {
            zze.zzb("Malformed config loading JSON.", e);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void zzn() {
        if (!((Boolean) zzbfk.zze.zze()).booleanValue()) {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzbX)).booleanValue()) {
                JSONObject zzf2 = zzv.zzp().zzi().zzg().zzf();
                if (zzf2 != null) {
                    try {
                        JSONArray jSONArray = zzf2.getJSONArray("signal_adapters");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            Bundle zzo = zzo(jSONObject.optJSONObject("data"));
                            String optString = jSONObject.optString("adapter_class_name");
                            boolean optBoolean = jSONObject.optBoolean("render", false);
                            boolean optBoolean2 = jSONObject.optBoolean("collect_signals", false);
                            if (!TextUtils.isEmpty(optString)) {
                                this.zzb.put(optString, new zzejy(optString, optBoolean2, optBoolean, true, zzo));
                            }
                        }
                    } catch (JSONException e) {
                        zze.zzb("Malformed config loading JSON.", e);
                    }
                }
            }
        }
    }

    private static final Bundle zzo(@Nullable JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    public final synchronized Map zza(String str, String str2) {
        HashMap hashMap;
        try {
            Map zzb2 = zzb(str, str2);
            zzfyt zzh = zzh(str2);
            hashMap = new HashMap();
            for (Map.Entry entry : ((zzfyt) zzb2).entrySet()) {
                String str3 = (String) entry.getKey();
                if (zzh.containsKey(str3)) {
                    zzejy zzejy = (zzejy) zzh.get(str3);
                    List list = (List) entry.getValue();
                    hashMap.put(str3, new zzejy(str3, zzejy.zzb, zzejy.zzc, zzejy.zzd, (list == null || list.isEmpty()) ? new Bundle() : (Bundle) list.get(0)));
                }
            }
            zzgaw zze2 = zzh.entrySet().iterator();
            while (zze2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) zze2.next();
                String str4 = (String) entry2.getKey();
                if (!hashMap.containsKey(str4) && ((zzejy) entry2.getValue()).zzd) {
                    hashMap.put(str4, (zzejy) entry2.getValue());
                }
            }
        } finally {
        }
        return hashMap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.util.Map zzb(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0056 }
            if (r0 != 0) goto L_0x0098
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0056 }
            if (r0 != 0) goto L_0x0098
            com.google.android.gms.internal.ads.zzbzs r0 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ all -> 0x0056 }
            com.google.android.gms.ads.internal.util.zzg r0 = r0.zzi()     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.ads.zzbzm r0 = r0.zzg()     // Catch:{ all -> 0x0056 }
            java.lang.String r0 = r0.zzc()     // Catch:{ all -> 0x0056 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0056 }
            if (r0 == 0) goto L_0x0025
            goto L_0x0098
        L_0x0025:
            java.util.Map r0 = r3.zzc     // Catch:{ all -> 0x0056 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0056 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x0056 }
            if (r0 == 0) goto L_0x0098
            java.lang.Object r1 = r0.get(r5)     // Catch:{ all -> 0x0056 }
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0056 }
            if (r1 != 0) goto L_0x005f
            org.json.JSONObject r1 = r3.zzg     // Catch:{ all -> 0x0056 }
            java.lang.String r4 = com.google.android.gms.internal.ads.zzdqg.zza(r1, r5, r4)     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.ads.zzbcv r5 = com.google.android.gms.internal.ads.zzbde.zzlq     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0056 }
            java.lang.Object r5 = r1.zzb(r5)     // Catch:{ all -> 0x0056 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x0056 }
            boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x0056 }
            if (r5 == 0) goto L_0x0058
            java.util.Locale r5 = java.util.Locale.ROOT     // Catch:{ all -> 0x0056 }
            java.lang.String r4 = r4.toLowerCase(r5)     // Catch:{ all -> 0x0056 }
            goto L_0x0058
        L_0x0056:
            r4 = move-exception
            goto L_0x009e
        L_0x0058:
            java.lang.Object r4 = r0.get(r4)     // Catch:{ all -> 0x0056 }
            r1 = r4
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0056 }
        L_0x005f:
            if (r1 == 0) goto L_0x0098
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ all -> 0x0056 }
            r4.<init>()     // Catch:{ all -> 0x0056 }
            java.util.Iterator r5 = r1.iterator()     // Catch:{ all -> 0x0056 }
        L_0x006a:
            boolean r0 = r5.hasNext()     // Catch:{ all -> 0x0056 }
            if (r0 == 0) goto L_0x0092
            java.lang.Object r0 = r5.next()     // Catch:{ all -> 0x0056 }
            com.google.android.gms.internal.ads.zzejw r0 = (com.google.android.gms.internal.ads.zzejw) r0     // Catch:{ all -> 0x0056 }
            java.lang.String r1 = r0.zza     // Catch:{ all -> 0x0056 }
            boolean r2 = r4.containsKey(r1)     // Catch:{ all -> 0x0056 }
            if (r2 != 0) goto L_0x0086
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0056 }
            r2.<init>()     // Catch:{ all -> 0x0056 }
            r4.put(r1, r2)     // Catch:{ all -> 0x0056 }
        L_0x0086:
            java.lang.Object r1 = r4.get(r1)     // Catch:{ all -> 0x0056 }
            java.util.List r1 = (java.util.List) r1     // Catch:{ all -> 0x0056 }
            android.os.Bundle r0 = r0.zzb     // Catch:{ all -> 0x0056 }
            r1.add(r0)     // Catch:{ all -> 0x0056 }
            goto L_0x006a
        L_0x0092:
            com.google.android.gms.internal.ads.zzfyt r4 = com.google.android.gms.internal.ads.zzfyt.zzc(r4)     // Catch:{ all -> 0x0056 }
            monitor-exit(r3)
            return r4
        L_0x0098:
            com.google.android.gms.internal.ads.zzfyt r4 = com.google.android.gms.internal.ads.zzfyt.zzd()     // Catch:{ all -> 0x0056 }
            monitor-exit(r3)
            return r4
        L_0x009e:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeju.zzb(java.lang.String, java.lang.String):java.util.Map");
    }

    public final synchronized Map zzc() {
        if (TextUtils.isEmpty(zzv.zzp().zzi().zzg().zzc())) {
            return zzfyt.zzd();
        }
        return zzfyt.zzc(this.zzb);
    }

    public final void zzf() {
        zzv.zzp().zzi().zzo(new zzejt(this));
        this.zzf.execute(new zzejs(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzg(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0021 }
            if (r0 == 0) goto L_0x0008
            goto L_0x0023
        L_0x0008:
            java.util.Map r0 = r4.zza     // Catch:{ all -> 0x0021 }
            boolean r1 = r0.containsKey(r5)     // Catch:{ all -> 0x0021 }
            if (r1 != 0) goto L_0x0023
            com.google.android.gms.internal.ads.zzejw r1 = new com.google.android.gms.internal.ads.zzejw     // Catch:{ all -> 0x0021 }
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ all -> 0x0021 }
            r2.<init>()     // Catch:{ all -> 0x0021 }
            java.lang.String r3 = ""
            r1.<init>(r5, r3, r2)     // Catch:{ all -> 0x0021 }
            r0.put(r5, r1)     // Catch:{ all -> 0x0021 }
            monitor-exit(r4)
            return
        L_0x0021:
            r5 = move-exception
            goto L_0x0025
        L_0x0023:
            monitor-exit(r4)
            return
        L_0x0025:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeju.zzg(java.lang.String):void");
    }
}
