package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzdsd;
import com.google.android.gms.internal.ads.zzdso;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public final class zzo {
    private final Map zza = new HashMap();
    private final Map zzb = new HashMap();
    private final Context zzc;
    private final zzdso zzd;
    private final ExecutorService zze;

    public zzo(Context context, zzdso zzdso, ExecutorService executorService) {
        this.zzc = context;
        this.zzd = zzdso;
        this.zze = executorService;
    }

    public static /* synthetic */ void zzb(zzo zzo, Object obj, Pair pair) {
        CookieManager zza2;
        boolean z = false;
        if ((obj instanceof WebView) && (zza2 = zzv.zzs().zza(zzo.zzc)) != null) {
            z = zza2.acceptThirdPartyCookies((WebView) obj);
        }
        Map map = zzo.zza;
        Boolean valueOf = Boolean.valueOf(z);
        zzq zzq = (zzq) map.get(valueOf);
        if (zzq == null || zzq.zze()) {
            Map map2 = zzo.zzb;
            List list = (List) map2.get(valueOf);
            if (list == null) {
                list = new ArrayList();
                map2.put(valueOf, list);
            }
            list.add(pair);
            return;
        }
        zzo.zzi(zzq, pair, true);
    }

    private final void zzh(boolean z) {
        Map map = this.zzb;
        Boolean valueOf = Boolean.valueOf(z);
        if (!map.containsKey(valueOf)) {
            map.put(valueOf, new ArrayList());
            this.zze.submit(new zzm(this, z));
        }
    }

    private final void zzi(zzq zzq, Pair pair, boolean z) {
        zzq.zzd();
        QueryInfo zzb2 = zzq.zzb();
        if (zzb2 != null) {
            ((QueryInfoGenerationCallback) pair.first).onSuccess(zzb2);
        } else {
            ((QueryInfoGenerationCallback) pair.first).onFailure(zzq.zzc());
        }
        zzaa.zzd(this.zzd, (zzdsd) null, "sgpcr", new Pair("se", "query_g"), new Pair(FirebaseAnalytics.Param.AD_FORMAT, AdFormat.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", "true"), new Pair("lat_ms", Long.toString(zzv.zzD().currentTimeMillis() - ((Long) pair.second).longValue())), new Pair("sgpc_h", Boolean.toString(z)), new Pair("sgpc_rs", Boolean.toString(zzq.zzb() != null)));
    }

    /* access modifiers changed from: private */
    public final synchronized void zzj(boolean z, boolean z2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            bundle.putBoolean("accept_3p_cookie", z);
            Map map = this.zza;
            Boolean valueOf = Boolean.valueOf(z);
            zzq zzq = (zzq) map.get(valueOf);
            int i = 0;
            if (z2) {
                if (zzq != null) {
                    i = zzq.zza() + 1;
                }
            }
            zzq zzq2 = (zzq) map.get(valueOf);
            zzp zzp = new zzp(this, z, i, zzq2 == null ? null : Boolean.valueOf(zzq2.zzf()), this.zzd);
            AdRequest build = ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, bundle)).build();
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzlz)).booleanValue()) {
                this.zze.submit(new zzn(this, build, zzp));
            } else {
                QueryInfo.generate(this.zzc, AdFormat.BANNER, build, zzp);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zze() {
        zzh(true);
        zzh(false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002d A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036 A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0049 A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004b A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006a A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006b A[Catch:{ all -> 0x0022 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzf(boolean r8, com.google.android.gms.ads.nonagon.signalgeneration.zzq r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.Map r0 = r7.zza     // Catch:{ all -> 0x0022 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)     // Catch:{ all -> 0x0022 }
            java.lang.Object r2 = r0.get(r1)     // Catch:{ all -> 0x0022 }
            com.google.android.gms.ads.nonagon.signalgeneration.zzq r2 = (com.google.android.gms.ads.nonagon.signalgeneration.zzq) r2     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0024
            boolean r3 = r2.zze()     // Catch:{ all -> 0x0022 }
            if (r3 != 0) goto L_0x0024
            com.google.android.gms.ads.query.QueryInfo r2 = r2.zzb()     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0024
            com.google.android.gms.ads.query.QueryInfo r2 = r9.zzb()     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0027
            goto L_0x0024
        L_0x0022:
            r8 = move-exception
            goto L_0x0081
        L_0x0024:
            r0.put(r1, r9)     // Catch:{ all -> 0x0022 }
        L_0x0027:
            com.google.android.gms.ads.query.QueryInfo r0 = r9.zzb()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0036
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfj.zzf     // Catch:{ all -> 0x0022 }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x0022 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0022 }
            goto L_0x003e
        L_0x0036:
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfj.zzg     // Catch:{ all -> 0x0022 }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x0022 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0022 }
        L_0x003e:
            long r2 = r0.longValue()     // Catch:{ all -> 0x0022 }
            com.google.android.gms.ads.query.QueryInfo r0 = r9.zzb()     // Catch:{ all -> 0x0022 }
            r4 = 0
            if (r0 != 0) goto L_0x004b
            r0 = 1
            goto L_0x004c
        L_0x004b:
            r0 = r4
        L_0x004c:
            java.util.concurrent.ScheduledExecutorService r5 = com.google.android.gms.internal.ads.zzcaf.zzd     // Catch:{ all -> 0x0022 }
            com.google.android.gms.ads.nonagon.signalgeneration.zzl r6 = new com.google.android.gms.ads.nonagon.signalgeneration.zzl     // Catch:{ all -> 0x0022 }
            r6.<init>(r7, r8, r0)     // Catch:{ all -> 0x0022 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x0022 }
            r5.schedule(r6, r2, r8)     // Catch:{ all -> 0x0022 }
            java.util.Map r8 = r7.zzb     // Catch:{ all -> 0x0022 }
            java.lang.Object r0 = r8.get(r1)     // Catch:{ all -> 0x0022 }
            java.util.List r0 = (java.util.List) r0     // Catch:{ all -> 0x0022 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0022 }
            r2.<init>()     // Catch:{ all -> 0x0022 }
            r8.put(r1, r2)     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x006b
            goto L_0x007f
        L_0x006b:
            java.util.Iterator r8 = r0.iterator()     // Catch:{ all -> 0x0022 }
        L_0x006f:
            boolean r0 = r8.hasNext()     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x007f
            java.lang.Object r0 = r8.next()     // Catch:{ all -> 0x0022 }
            android.util.Pair r0 = (android.util.Pair) r0     // Catch:{ all -> 0x0022 }
            r7.zzi(r9, r0, r4)     // Catch:{ all -> 0x0022 }
            goto L_0x006f
        L_0x007f:
            monitor-exit(r7)
            return
        L_0x0081:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.zzo.zzf(boolean, com.google.android.gms.ads.nonagon.signalgeneration.zzq):void");
    }

    public final synchronized void zzg(Object obj, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzcaf.zzf.execute(new zzk(this, obj, new Pair(queryInfoGenerationCallback, Long.valueOf(zzv.zzD().currentTimeMillis()))));
    }
}
