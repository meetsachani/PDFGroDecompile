package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.preload.PreloadCallback;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import com.google.android.gms.ads.preload.zzb;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbmd;
import com.google.android.gms.internal.ads.zzbml;
import com.google.android.gms.internal.ads.zzbmm;
import com.google.android.gms.internal.ads.zzfwg;
import com.ironsource.mediationsdk.metadata.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class zzey {
    public static final Set zza = new HashSet(Arrays.asList(new AdFormat[]{AdFormat.APP_OPEN_AD, AdFormat.INTERSTITIAL, AdFormat.REWARDED}));
    private static zzey zzb;
    private zzep zzc;
    private zzfc zzd;
    private zzeo zze;
    /* access modifiers changed from: private */
    public final Object zzf = new Object();
    private final Object zzg = new Object();
    /* access modifiers changed from: private */
    public final ArrayList zzh = new ArrayList();
    /* access modifiers changed from: private */
    public boolean zzi = false;
    /* access modifiers changed from: private */
    public boolean zzj = false;
    private final Object zzk = new Object();
    private zzdb zzl;
    /* access modifiers changed from: private */
    @Nullable
    public OnAdInspectorClosedListener zzm = null;
    @NonNull
    private RequestConfiguration zzn = new RequestConfiguration.Builder().build();

    private zzey() {
    }

    /* access modifiers changed from: private */
    public static InitializationStatus zzA(List list) {
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzbmd zzbmd = (zzbmd) it2.next();
            hashMap.put(zzbmd.zza, new zzbml(zzbmd.zzb ? AdapterStatus.State.READY : AdapterStatus.State.NOT_READY, zzbmd.zzd, zzbmd.zzc));
        }
        return new zzbmm(hashMap);
    }

    private final void zzB(@Nullable String str) {
        try {
            this.zzl.zzk();
            this.zzl.zzl((String) null, ObjectWrapper.wrap(null));
        } catch (RemoteException e) {
            zzo.zzk("MobileAdsSettingManager initialization failed", e);
        }
    }

    private final void zzC(Context context) {
        if (this.zzl == null) {
            this.zzl = (zzdb) new zzau(zzbb.zza(), context).zzd(context, false);
        }
    }

    private final void zzD(@NonNull RequestConfiguration requestConfiguration) {
        try {
            this.zzl.zzu(new zzfx(requestConfiguration));
        } catch (RemoteException e) {
            zzo.zzh("Unable to set request configuration parcel.", e);
        }
    }

    public static zzey zzf() {
        zzey zzey;
        synchronized (zzey.class) {
            try {
                if (zzb == null) {
                    zzb = new zzey();
                }
                zzey = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzey;
    }

    public static /* synthetic */ void zzl(zzey zzey, String str) {
        synchronized (zzey.zzk) {
            zzey.zzB((String) null);
        }
    }

    public static /* synthetic */ void zzm(zzey zzey, String str) {
        synchronized (zzey.zzk) {
            zzey.zzB((String) null);
        }
    }

    public final float zza() {
        float f;
        synchronized (this.zzk) {
            zzdb zzdb = this.zzl;
            f = 1.0f;
            if (zzdb == null) {
                return 1.0f;
            }
            try {
                f = zzdb.zze();
            } catch (RemoteException e) {
                zzo.zzh("Unable to get app volume.", e);
            }
        }
        return f;
    }

    @NonNull
    public final RequestConfiguration zzc() {
        return this.zzn;
    }

    public final InitializationStatus zze() {
        InitializationStatus zzA;
        synchronized (this.zzk) {
            try {
                Preconditions.checkState(this.zzl != null, "MobileAds.initialize() must be called prior to getting initialization status.");
                zzA = zzA(this.zzl.zzg());
            } catch (RemoteException unused) {
                zzo.zzg("Unable to get Initialization status.");
                return new zzeq(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzA;
    }

    @Nullable
    public final zzb zzg(AdFormat adFormat) {
        AdFormat adFormat2 = AdFormat.BANNER;
        int ordinal = adFormat.ordinal();
        if (ordinal == 1) {
            return this.zzc;
        }
        if (ordinal == 2) {
            return this.zzd;
        }
        if (ordinal != 5) {
            return null;
        }
        return this.zze;
    }

    public final Status zzh(@NonNull Context context, @NonNull List list, @NonNull PreloadCallback preloadCallback) {
        boolean z;
        Status status;
        zzbde.zza(context);
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PreloadConfiguration preloadConfiguration = (PreloadConfiguration) it2.next();
            String OooO0oo = C0810OooO0o.OooO0oo(String.valueOf(preloadConfiguration.getAdFormat()), "#", preloadConfiguration.getAdUnitId());
            hashMap.put(OooO0oo, Integer.valueOf(((Integer) zzf.zzi(hashMap, OooO0oo, 0)).intValue() + 1));
        }
        Iterator it3 = hashMap.entrySet().iterator();
        while (true) {
            if (it3.hasNext()) {
                if (((Integer) ((Map.Entry) it3.next()).getValue()).intValue() > 1) {
                    hashSet.add("Preload configurations include duplicated ad unit IDs and ad format combinations");
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        HashMap hashMap2 = new HashMap();
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            PreloadConfiguration preloadConfiguration2 = (PreloadConfiguration) it4.next();
            AdFormat adFormat = preloadConfiguration2.getAdFormat();
            if (!zza.contains(preloadConfiguration2.getAdFormat())) {
                hashSet.add("PreloadConfiguration ad format is not supported:".concat(String.valueOf(preloadConfiguration2.getAdFormat())));
            } else {
                hashMap2.put(adFormat, Integer.valueOf(((Integer) zzf.zzi(hashMap2, adFormat, 0)).intValue() + 1));
                if (preloadConfiguration2.getBufferSize() > 15) {
                    Locale locale = Locale.US;
                    hashSet.add("Preload configurations' buffer size exceeds the maximum limit 15 for " + adFormat.name());
                } else if (preloadConfiguration2.getBufferSize() < 0) {
                    Locale locale2 = Locale.US;
                    hashSet.add("Preload configurations' buffer size less than 0 for " + adFormat.name());
                }
            }
            z = true;
        }
        EnumMap enumMap = new EnumMap(AdFormat.class);
        enumMap.put(AdFormat.APP_OPEN_AD, (Integer) zzbd.zzc().zzb(zzbde.zzeO));
        enumMap.put(AdFormat.INTERSTITIAL, (Integer) zzbd.zzc().zzb(zzbde.zzeM));
        enumMap.put(AdFormat.REWARDED, (Integer) zzbd.zzc().zzb(zzbde.zzeN));
        for (Map.Entry entry : hashMap2.entrySet()) {
            AdFormat adFormat2 = (AdFormat) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            Integer num = (Integer) zzf.zzi(enumMap, adFormat2, 0);
            if (intValue > num.intValue()) {
                Locale locale3 = Locale.US;
                hashSet.add("Preload configurations' size exceeds the maximum limit " + num + " for " + adFormat2.name());
                z = true;
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                sb.append((String) it5.next());
                if (it5.hasNext()) {
                    sb.append(", ");
                }
            }
            String sb2 = sb.toString();
            zzo.zzg(sb2);
            status = new Status(13, sb2);
        } else {
            status = Status.RESULT_SUCCESS;
        }
        String statusMessage = status.getStatusMessage();
        if (statusMessage == null) {
            statusMessage = "";
        }
        Preconditions.checkArgument(status.isSuccess(), statusMessage);
        synchronized (this.zzg) {
            ArrayList arrayList = new ArrayList();
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                arrayList.add(zzf.zze(context, (PreloadConfiguration) it6.next(), 1));
            }
            try {
                com.google.android.gms.ads.zzb.zza(context).zzp(arrayList, new zzet(this, preloadCallback));
            } catch (RemoteException e) {
                zzo.zzh("Unable to start preload.", e);
                return Status.RESULT_INTERNAL_ERROR;
            }
        }
        return Status.RESULT_SUCCESS;
    }

    public final String zzj() {
        String zzc2;
        synchronized (this.zzk) {
            try {
                Preconditions.checkState(this.zzl != null, "MobileAds.initialize() must be called prior to getting version string.");
                zzc2 = zzfwg.zzc(this.zzl.zzf());
            } catch (RemoteException e) {
                zzo.zzh("Unable to get internal version.", e);
                return "";
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzc2;
    }

    public final void zzp(Context context) {
        synchronized (this.zzk) {
            zzC(context);
            try {
                this.zzl.zzi();
            } catch (RemoteException unused) {
                zzo.zzg("Unable to disable mediation adapter initialization.");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0013, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002e, code lost:
        if (r3 == null) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0030, code lost:
        r4 = r2.zzk;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0032, code lost:
        monitor-enter(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        zzC(r3);
        r2.zzl.zzs(new com.google.android.gms.ads.internal.client.zzew(r2, (com.google.android.gms.ads.internal.client.zzex) null));
        r2.zzl.zzo(new com.google.android.gms.internal.ads.zzbpm());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0052, code lost:
        if (r2.zzn.getTagForChildDirectedTreatment() != -1) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005a, code lost:
        if (r2.zzn.getTagForUnderAgeOfConsent() == -1) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005d, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0060, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0062, code lost:
        zzD(r2.zzn);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        com.google.android.gms.ads.internal.util.client.zzo.zzk("MobileAdsSettingManager initialization failed", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00eb, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00f3, code lost:
        throw new java.lang.IllegalArgumentException("Context cannot be null.");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzq(android.content.Context r3, @androidx.annotation.Nullable java.lang.String r4, @androidx.annotation.Nullable com.google.android.gms.ads.initialization.OnInitializationCompleteListener r5) {
        /*
            r2 = this;
            java.lang.Object r4 = r2.zzf
            monitor-enter(r4)
            boolean r0 = r2.zzi     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0014
            if (r5 == 0) goto L_0x0012
            java.util.ArrayList r3 = r2.zzh     // Catch:{ all -> 0x000f }
            r3.add(r5)     // Catch:{ all -> 0x000f }
            goto L_0x0012
        L_0x000f:
            r3 = move-exception
            goto L_0x00f4
        L_0x0012:
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            return
        L_0x0014:
            boolean r0 = r2.zzj     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0023
            if (r5 == 0) goto L_0x0021
            com.google.android.gms.ads.initialization.InitializationStatus r3 = r2.zze()     // Catch:{ all -> 0x000f }
            r5.onInitializationComplete(r3)     // Catch:{ all -> 0x000f }
        L_0x0021:
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            return
        L_0x0023:
            r0 = 1
            r2.zzi = r0     // Catch:{ all -> 0x000f }
            if (r5 == 0) goto L_0x002d
            java.util.ArrayList r0 = r2.zzh     // Catch:{ all -> 0x000f }
            r0.add(r5)     // Catch:{ all -> 0x000f }
        L_0x002d:
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            if (r3 == 0) goto L_0x00ec
            java.lang.Object r4 = r2.zzk
            monitor-enter(r4)
            r5 = 0
            r2.zzC(r3)     // Catch:{ RemoteException -> 0x0060 }
            com.google.android.gms.ads.internal.client.zzdb r0 = r2.zzl     // Catch:{ RemoteException -> 0x0060 }
            com.google.android.gms.ads.internal.client.zzew r1 = new com.google.android.gms.ads.internal.client.zzew     // Catch:{ RemoteException -> 0x0060 }
            r1.<init>(r2, r5)     // Catch:{ RemoteException -> 0x0060 }
            r0.zzs(r1)     // Catch:{ RemoteException -> 0x0060 }
            com.google.android.gms.ads.internal.client.zzdb r0 = r2.zzl     // Catch:{ RemoteException -> 0x0060 }
            com.google.android.gms.internal.ads.zzbpm r1 = new com.google.android.gms.internal.ads.zzbpm     // Catch:{ RemoteException -> 0x0060 }
            r1.<init>()     // Catch:{ RemoteException -> 0x0060 }
            r0.zzo(r1)     // Catch:{ RemoteException -> 0x0060 }
            com.google.android.gms.ads.RequestConfiguration r0 = r2.zzn     // Catch:{ RemoteException -> 0x0060 }
            int r0 = r0.getTagForChildDirectedTreatment()     // Catch:{ RemoteException -> 0x0060 }
            r1 = -1
            if (r0 != r1) goto L_0x0062
            com.google.android.gms.ads.RequestConfiguration r0 = r2.zzn     // Catch:{ RemoteException -> 0x0060 }
            int r0 = r0.getTagForUnderAgeOfConsent()     // Catch:{ RemoteException -> 0x0060 }
            if (r0 == r1) goto L_0x006d
            goto L_0x0062
        L_0x005d:
            r3 = move-exception
            goto L_0x00ea
        L_0x0060:
            r0 = move-exception
            goto L_0x0068
        L_0x0062:
            com.google.android.gms.ads.RequestConfiguration r0 = r2.zzn     // Catch:{ RemoteException -> 0x0060 }
            r2.zzD(r0)     // Catch:{ RemoteException -> 0x0060 }
            goto L_0x006d
        L_0x0068:
            java.lang.String r1 = "MobileAdsSettingManager initialization failed"
            com.google.android.gms.ads.internal.util.client.zzo.zzk(r1, r0)     // Catch:{ all -> 0x005d }
        L_0x006d:
            com.google.android.gms.internal.ads.zzbde.zza(r3)     // Catch:{ all -> 0x005d }
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfc.zza     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x005d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x005d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x005d }
            if (r0 == 0) goto L_0x00a0
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzlD     // Catch:{ all -> 0x005d }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x005d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x005d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x005d }
            if (r0 == 0) goto L_0x00a0
            java.lang.String r0 = "Initializing on bg thread"
            com.google.android.gms.ads.internal.util.client.zzo.zze(r0)     // Catch:{ all -> 0x005d }
            java.util.concurrent.ThreadPoolExecutor r0 = com.google.android.gms.ads.internal.util.client.zzb.zza     // Catch:{ all -> 0x005d }
            com.google.android.gms.ads.internal.client.zzer r1 = new com.google.android.gms.ads.internal.client.zzer     // Catch:{ all -> 0x005d }
            r1.<init>(r2, r5)     // Catch:{ all -> 0x005d }
            r0.execute(r1)     // Catch:{ all -> 0x005d }
            goto L_0x00d3
        L_0x00a0:
            com.google.android.gms.internal.ads.zzbeo r0 = com.google.android.gms.internal.ads.zzbfc.zzb     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = r0.zze()     // Catch:{ all -> 0x005d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x005d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x005d }
            if (r0 == 0) goto L_0x00cb
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzlD     // Catch:{ all -> 0x005d }
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = r1.zzb(r0)     // Catch:{ all -> 0x005d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x005d }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x005d }
            if (r0 == 0) goto L_0x00cb
            java.util.concurrent.ExecutorService r0 = com.google.android.gms.ads.internal.util.client.zzb.zzb     // Catch:{ all -> 0x005d }
            com.google.android.gms.ads.internal.client.zzes r1 = new com.google.android.gms.ads.internal.client.zzes     // Catch:{ all -> 0x005d }
            r1.<init>(r2, r5)     // Catch:{ all -> 0x005d }
            r0.execute(r1)     // Catch:{ all -> 0x005d }
            goto L_0x00d3
        L_0x00cb:
            java.lang.String r0 = "Initializing on calling thread"
            com.google.android.gms.ads.internal.util.client.zzo.zze(r0)     // Catch:{ all -> 0x005d }
            r2.zzB(r5)     // Catch:{ all -> 0x005d }
        L_0x00d3:
            com.google.android.gms.ads.internal.client.zzep r5 = new com.google.android.gms.ads.internal.client.zzep     // Catch:{ all -> 0x005d }
            r5.<init>(r3)     // Catch:{ all -> 0x005d }
            r2.zzc = r5     // Catch:{ all -> 0x005d }
            com.google.android.gms.ads.internal.client.zzfc r5 = new com.google.android.gms.ads.internal.client.zzfc     // Catch:{ all -> 0x005d }
            r5.<init>(r3)     // Catch:{ all -> 0x005d }
            r2.zzd = r5     // Catch:{ all -> 0x005d }
            com.google.android.gms.ads.internal.client.zzeo r5 = new com.google.android.gms.ads.internal.client.zzeo     // Catch:{ all -> 0x005d }
            r5.<init>(r3)     // Catch:{ all -> 0x005d }
            r2.zze = r5     // Catch:{ all -> 0x005d }
            monitor-exit(r4)     // Catch:{ all -> 0x005d }
            return
        L_0x00ea:
            monitor-exit(r4)     // Catch:{ all -> 0x005d }
            throw r3
        L_0x00ec:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Context cannot be null."
            r3.<init>(r4)
            throw r3
        L_0x00f4:
            monitor-exit(r4)     // Catch:{ all -> 0x000f }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.client.zzey.zzq(android.content.Context, java.lang.String, com.google.android.gms.ads.initialization.OnInitializationCompleteListener):void");
    }

    public final void zzr(Context context, OnAdInspectorClosedListener onAdInspectorClosedListener) {
        synchronized (this.zzk) {
            zzC(context);
            this.zzm = onAdInspectorClosedListener;
            try {
                this.zzl.zzm(new zzev((zzex) null));
            } catch (RemoteException unused) {
                zzo.zzg("Unable to open the ad inspector.");
                if (onAdInspectorClosedListener != null) {
                    onAdInspectorClosedListener.onAdInspectorClosed(new AdInspectorError(0, "Ad inspector had an internal error.", MobileAds.ERROR_DOMAIN));
                }
            }
        }
    }

    public final void zzs(Context context, String str) {
        synchronized (this.zzk) {
            Preconditions.checkState(this.zzl != null, "MobileAds.initialize() must be called prior to opening debug menu.");
            try {
                this.zzl.zzn(ObjectWrapper.wrap(context), str);
            } catch (RemoteException e) {
                zzo.zzh("Unable to open debug menu.", e);
            }
        }
    }

    public final void zzt(Class cls) {
        synchronized (this.zzk) {
            try {
                this.zzl.zzh(cls.getCanonicalName());
            } catch (RemoteException e) {
                zzo.zzh("Unable to register RtbAdapter", e);
            }
        }
    }

    public final void zzu(boolean z) {
        synchronized (this.zzk) {
            Preconditions.checkState(this.zzl != null, "MobileAds.initialize() must be called prior to setting app muted state.");
            try {
                this.zzl.zzp(z);
            } catch (RemoteException e) {
                zzo.zzh("Unable to set app mute state.", e);
            }
        }
    }

    public final void zzv(float f) {
        boolean z = true;
        Preconditions.checkArgument(f >= 0.0f && f <= 1.0f, "The app volume must be a value between 0 and 1 inclusive.");
        synchronized (this.zzk) {
            if (this.zzl == null) {
                z = false;
            }
            Preconditions.checkState(z, "MobileAds.initialize() must be called prior to setting the app volume.");
            try {
                this.zzl.zzq(f);
            } catch (RemoteException e) {
                zzo.zzh("Unable to set app volume.", e);
            }
        }
    }

    public final void zzw(String str) {
        synchronized (this.zzk) {
            Preconditions.checkState(this.zzl != null, "MobileAds.initialize() must be called prior to setting the plugin.");
            try {
                this.zzl.zzt(str);
            } catch (RemoteException e) {
                zzo.zzh("Unable to set plugin.", e);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzx(@androidx.annotation.NonNull com.google.android.gms.ads.RequestConfiguration r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L_0x0004
            r0 = 1
            goto L_0x0005
        L_0x0004:
            r0 = 0
        L_0x0005:
            java.lang.String r1 = "Null passed to setRequestConfiguration."
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0, r1)
            java.lang.Object r0 = r4.zzk
            monitor-enter(r0)
            com.google.android.gms.ads.RequestConfiguration r1 = r4.zzn     // Catch:{ all -> 0x0017 }
            r4.zzn = r5     // Catch:{ all -> 0x0017 }
            com.google.android.gms.ads.internal.client.zzdb r2 = r4.zzl     // Catch:{ all -> 0x0017 }
            if (r2 != 0) goto L_0x0019
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            return
        L_0x0017:
            r5 = move-exception
            goto L_0x0032
        L_0x0019:
            int r2 = r1.getTagForChildDirectedTreatment()     // Catch:{ all -> 0x0017 }
            int r3 = r5.getTagForChildDirectedTreatment()     // Catch:{ all -> 0x0017 }
            if (r2 != r3) goto L_0x002d
            int r1 = r1.getTagForUnderAgeOfConsent()     // Catch:{ all -> 0x0017 }
            int r2 = r5.getTagForUnderAgeOfConsent()     // Catch:{ all -> 0x0017 }
            if (r1 == r2) goto L_0x0030
        L_0x002d:
            r4.zzD(r5)     // Catch:{ all -> 0x0017 }
        L_0x0030:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            return
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.client.zzey.zzx(com.google.android.gms.ads.RequestConfiguration):void");
    }

    public final boolean zzy() {
        boolean z;
        synchronized (this.zzk) {
            zzdb zzdb = this.zzl;
            z = false;
            if (zzdb == null) {
                return false;
            }
            try {
                z = zzdb.zzv();
            } catch (RemoteException e) {
                zzo.zzh("Unable to get app mute state.", e);
            }
        }
        return z;
    }

    public final boolean zzz(boolean z) {
        synchronized (this.zzk) {
            try {
                Preconditions.checkState(this.zzl != null, "MobileAds.initialize() must be called prior to enable/disable the publisher first-party ID.");
                this.zzl.zzj(z);
            } catch (RemoteException e) {
                String str = z ? a.j : "disable";
                zzo.zzh("Unable to " + str + " the publisher first-party ID.", e);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
