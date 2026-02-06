package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.internal.client.zzdv;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public final class zzdwf extends zzdv {
    final Map zza = new HashMap();
    private final Context zzb;
    private final WeakReference zzc;
    /* access modifiers changed from: private */
    public final zzdvt zzd;
    private final zzgdy zze;
    private zzdvi zzf;

    public zzdwf(Context context, WeakReference weakReference, zzdvt zzdvt, zzdwh zzdwh, zzgdy zzgdy) {
        this.zzb = context;
        this.zzc = weakReference;
        this.zzd = zzdvt;
        this.zze = zzgdy;
    }

    private final Context zzj() {
        Context context = (Context) this.zzc.get();
        return context == null ? this.zzb : context;
    }

    /* access modifiers changed from: private */
    public static String zzk(Object obj) {
        ResponseInfo responseInfo;
        zzea zzc2;
        if (obj instanceof LoadAdError) {
            responseInfo = ((LoadAdError) obj).getResponseInfo();
        } else if (obj instanceof AppOpenAd) {
            responseInfo = ((AppOpenAd) obj).getResponseInfo();
        } else if (obj instanceof InterstitialAd) {
            responseInfo = ((InterstitialAd) obj).getResponseInfo();
        } else if (obj instanceof RewardedAd) {
            responseInfo = ((RewardedAd) obj).getResponseInfo();
        } else if (obj instanceof RewardedInterstitialAd) {
            responseInfo = ((RewardedInterstitialAd) obj).getResponseInfo();
        } else if (obj instanceof AdView) {
            responseInfo = ((AdView) obj).getResponseInfo();
        } else if (!(obj instanceof NativeAd)) {
            return "";
        } else {
            responseInfo = ((NativeAd) obj).getResponseInfo();
        }
        if (responseInfo == null || (zzc2 = responseInfo.zzc()) == null) {
            return "";
        }
        try {
            return zzc2.zzh();
        } catch (RemoteException unused) {
            return "";
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void zzl(String str) {
        try {
            zzgdn.zzr(this.zzf.zzb(str), new zzdwd(this), this.zze);
        } catch (NullPointerException e) {
            zzv.zzp().zzw(e, "OutOfContextTester.setAdAsOutOfContext");
            this.zzd.zzk();
        }
    }

    private final synchronized void zzm(String str) {
        try {
            zzgdn.zzr(this.zzf.zzb(str), new zzdwe(this), this.zze);
        } catch (NullPointerException e) {
            zzv.zzp().zzw(e, "OutOfContextTester.setAdAsShown");
            this.zzd.zzk();
        }
    }

    public final void zze(String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        ViewGroup viewGroup = (ViewGroup) ObjectWrapper.unwrap(iObjectWrapper2);
        if (context != null && viewGroup != null) {
            Map map = this.zza;
            Object obj = map.get(str);
            if (obj != null) {
                map.remove(str);
            }
            if (obj instanceof AdView) {
                zzdwh.zza(context, viewGroup, (AdView) obj);
            } else if (obj instanceof NativeAd) {
                zzdwh.zzb(context, viewGroup, (NativeAd) obj);
            }
        }
    }

    public final void zzf(zzdvi zzdvi) {
        this.zzf = zzdvi;
    }

    public final synchronized void zzg(String str, Object obj) {
        this.zza.put(str, obj);
        zzl(zzk(obj));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzh(com.google.android.gms.internal.ads.zzdwg r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.lang.String r0 = r8.zzf()     // Catch:{ all -> 0x001c }
            int r1 = r0.hashCode()     // Catch:{ all -> 0x001c }
            r2 = 3
            r3 = 2
            r4 = 4
            r5 = 5
            r6 = 1
            switch(r1) {
                case -1999289321: goto L_0x0047;
                case -1372958932: goto L_0x003d;
                case -428325382: goto L_0x0033;
                case 543046670: goto L_0x0029;
                case 1854800829: goto L_0x001f;
                case 1951953708: goto L_0x0012;
                default: goto L_0x0011;
            }     // Catch:{ all -> 0x001c }
        L_0x0011:
            goto L_0x0051
        L_0x0012:
            java.lang.String r1 = "BANNER"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0051
            r0 = r6
            goto L_0x0052
        L_0x001c:
            r8 = move-exception
            goto L_0x0169
        L_0x001f:
            java.lang.String r1 = "REWARDED_INTERSTITIAL"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0051
            r0 = r5
            goto L_0x0052
        L_0x0029:
            java.lang.String r1 = "REWARDED"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0051
            r0 = r4
            goto L_0x0052
        L_0x0033:
            java.lang.String r1 = "APP_OPEN_AD"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0051
            r0 = 0
            goto L_0x0052
        L_0x003d:
            java.lang.String r1 = "INTERSTITIAL"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0051
            r0 = r3
            goto L_0x0052
        L_0x0047:
            java.lang.String r1 = "NATIVE"
            boolean r0 = r0.equals(r1)     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0051
            r0 = r2
            goto L_0x0052
        L_0x0051:
            r0 = -1
        L_0x0052:
            if (r0 == 0) goto L_0x0153
            if (r0 == r6) goto L_0x00e7
            if (r0 == r3) goto L_0x00d1
            if (r0 == r2) goto L_0x008c
            if (r0 == r4) goto L_0x0076
            if (r0 == r5) goto L_0x0060
            monitor-exit(r7)
            return
        L_0x0060:
            java.lang.String r0 = r8.zze()     // Catch:{ all -> 0x001c }
            android.content.Context r1 = r7.zzj()     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.AdRequest r8 = r8.zza()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdwb r2 = new com.google.android.gms.internal.ads.zzdwb     // Catch:{ all -> 0x001c }
            r2.<init>(r7, r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd.load((android.content.Context) r1, (java.lang.String) r0, (com.google.android.gms.ads.AdRequest) r8, (com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback) r2)     // Catch:{ all -> 0x001c }
            monitor-exit(r7)
            return
        L_0x0076:
            java.lang.String r0 = r8.zze()     // Catch:{ all -> 0x001c }
            android.content.Context r1 = r7.zzj()     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.AdRequest r8 = r8.zza()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdwa r2 = new com.google.android.gms.internal.ads.zzdwa     // Catch:{ all -> 0x001c }
            r2.<init>(r7, r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.rewarded.RewardedAd.load((android.content.Context) r1, (java.lang.String) r0, (com.google.android.gms.ads.AdRequest) r8, (com.google.android.gms.ads.rewarded.RewardedAdLoadCallback) r2)     // Catch:{ all -> 0x001c }
            monitor-exit(r7)
            return
        L_0x008c:
            java.lang.String r0 = r8.zze()     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.AdLoader$Builder r1 = new com.google.android.gms.ads.AdLoader$Builder     // Catch:{ all -> 0x001c }
            android.content.Context r2 = r7.zzj()     // Catch:{ all -> 0x001c }
            r1.<init>(r2, r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdvw r2 = new com.google.android.gms.internal.ads.zzdvw     // Catch:{ all -> 0x001c }
            r2.<init>(r7, r0)     // Catch:{ all -> 0x001c }
            r1.forNativeAd(r2)     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdwc r0 = new com.google.android.gms.internal.ads.zzdwc     // Catch:{ all -> 0x001c }
            r0.<init>(r7)     // Catch:{ all -> 0x001c }
            r1.withAdListener(r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.nativead.NativeAdOptions r0 = r8.zzd()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zzjP     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzbdc r3 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r3.zzb(r2)     // Catch:{ all -> 0x001c }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x001c }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x00c4
            if (r0 == 0) goto L_0x00c4
            r1.withNativeAdOptions(r0)     // Catch:{ all -> 0x001c }
        L_0x00c4:
            com.google.android.gms.ads.AdLoader r0 = r1.build()     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.AdRequest r8 = r8.zza()     // Catch:{ all -> 0x001c }
            r0.loadAd((com.google.android.gms.ads.AdRequest) r8)     // Catch:{ all -> 0x001c }
            monitor-exit(r7)
            return
        L_0x00d1:
            java.lang.String r0 = r8.zze()     // Catch:{ all -> 0x001c }
            android.content.Context r1 = r7.zzj()     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.AdRequest r8 = r8.zza()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdvz r2 = new com.google.android.gms.internal.ads.zzdvz     // Catch:{ all -> 0x001c }
            r2.<init>(r7, r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.interstitial.InterstitialAd.load(r1, r0, r8, r2)     // Catch:{ all -> 0x001c }
            monitor-exit(r7)
            return
        L_0x00e7:
            java.lang.String r0 = r8.zze()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzjP     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r2.zzb(r1)     // Catch:{ all -> 0x001c }
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ all -> 0x001c }
            boolean r2 = r2.booleanValue()     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x010d
            boolean r2 = r8.zzn()     // Catch:{ all -> 0x001c }
            if (r2 == 0) goto L_0x010d
            com.google.android.gms.ads.admanager.AdManagerAdView r2 = new com.google.android.gms.ads.admanager.AdManagerAdView     // Catch:{ all -> 0x001c }
            android.content.Context r3 = r7.zzj()     // Catch:{ all -> 0x001c }
            r2.<init>(r3)     // Catch:{ all -> 0x001c }
            goto L_0x0116
        L_0x010d:
            com.google.android.gms.ads.AdView r2 = new com.google.android.gms.ads.AdView     // Catch:{ all -> 0x001c }
            android.content.Context r3 = r7.zzj()     // Catch:{ all -> 0x001c }
            r2.<init>(r3)     // Catch:{ all -> 0x001c }
        L_0x0116:
            com.google.android.gms.ads.AdSize r3 = r8.zzb()     // Catch:{ all -> 0x001c }
            r2.setAdSize(r3)     // Catch:{ all -> 0x001c }
            r2.setAdUnitId(r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdvy r3 = new com.google.android.gms.internal.ads.zzdvy     // Catch:{ all -> 0x001c }
            r3.<init>(r7, r0, r2)     // Catch:{ all -> 0x001c }
            r2.setAdListener(r3)     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.VideoOptions r0 = r8.zzc()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzbdc r3 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x001c }
            java.lang.Object r1 = r3.zzb(r1)     // Catch:{ all -> 0x001c }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ all -> 0x001c }
            boolean r1 = r1.booleanValue()     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x014a
            boolean r1 = r8.zzn()     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x014a
            if (r0 == 0) goto L_0x014a
            r1 = r2
            com.google.android.gms.ads.admanager.AdManagerAdView r1 = (com.google.android.gms.ads.admanager.AdManagerAdView) r1     // Catch:{ all -> 0x001c }
            r1.setVideoOptions(r0)     // Catch:{ all -> 0x001c }
        L_0x014a:
            com.google.android.gms.ads.AdRequest r8 = r8.zza()     // Catch:{ all -> 0x001c }
            r2.loadAd(r8)     // Catch:{ all -> 0x001c }
            monitor-exit(r7)
            return
        L_0x0153:
            java.lang.String r0 = r8.zze()     // Catch:{ all -> 0x001c }
            android.content.Context r1 = r7.zzj()     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.AdRequest r8 = r8.zza()     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.ads.zzdvx r2 = new com.google.android.gms.internal.ads.zzdvx     // Catch:{ all -> 0x001c }
            r2.<init>(r7, r0)     // Catch:{ all -> 0x001c }
            com.google.android.gms.ads.appopen.AppOpenAd.load(r1, r0, r8, r2)     // Catch:{ all -> 0x001c }
            monitor-exit(r7)
            return
        L_0x0169:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdwf.zzh(com.google.android.gms.internal.ads.zzdwg):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ac, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0046 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004d A[SYNTHETIC, Splitter:B:26:0x004d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void zzi(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.google.android.gms.internal.ads.zzdvt r0 = r5.zzd     // Catch:{ all -> 0x0036 }
            android.app.Activity r0 = r0.zzg()     // Catch:{ all -> 0x0036 }
            if (r0 != 0) goto L_0x000b
            goto L_0x00ab
        L_0x000b:
            java.util.Map r1 = r5.zza     // Catch:{ all -> 0x0036 }
            java.lang.Object r2 = r1.get(r6)     // Catch:{ all -> 0x0036 }
            if (r2 == 0) goto L_0x00ab
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zzjO     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0036 }
            java.lang.Object r4 = r4.zzb(r3)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x0036 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x0038
            boolean r4 = r2 instanceof com.google.android.gms.ads.appopen.AppOpenAd     // Catch:{ all -> 0x0036 }
            if (r4 != 0) goto L_0x0038
            boolean r4 = r2 instanceof com.google.android.gms.ads.interstitial.InterstitialAd     // Catch:{ all -> 0x0036 }
            if (r4 != 0) goto L_0x0038
            boolean r4 = r2 instanceof com.google.android.gms.ads.rewarded.RewardedAd     // Catch:{ all -> 0x0036 }
            if (r4 != 0) goto L_0x0038
            boolean r4 = r2 instanceof com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x003b
            goto L_0x0038
        L_0x0036:
            r6 = move-exception
            goto L_0x00ad
        L_0x0038:
            r1.remove(r6)     // Catch:{ all -> 0x0036 }
        L_0x003b:
            java.lang.String r1 = zzk(r2)     // Catch:{ all -> 0x0036 }
            r5.zzm(r1)     // Catch:{ all -> 0x0036 }
            boolean r1 = r2 instanceof com.google.android.gms.ads.appopen.AppOpenAd     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x004d
            com.google.android.gms.ads.appopen.AppOpenAd r2 = (com.google.android.gms.ads.appopen.AppOpenAd) r2     // Catch:{ all -> 0x0036 }
            r2.show(r0)     // Catch:{ all -> 0x0036 }
            monitor-exit(r5)
            return
        L_0x004d:
            boolean r1 = r2 instanceof com.google.android.gms.ads.interstitial.InterstitialAd     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0058
            com.google.android.gms.ads.interstitial.InterstitialAd r2 = (com.google.android.gms.ads.interstitial.InterstitialAd) r2     // Catch:{ all -> 0x0036 }
            r2.show(r0)     // Catch:{ all -> 0x0036 }
            monitor-exit(r5)
            return
        L_0x0058:
            boolean r1 = r2 instanceof com.google.android.gms.ads.rewarded.RewardedAd     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0068
            com.google.android.gms.ads.rewarded.RewardedAd r2 = (com.google.android.gms.ads.rewarded.RewardedAd) r2     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.zzdvu r6 = new com.google.android.gms.internal.ads.zzdvu     // Catch:{ all -> 0x0036 }
            r6.<init>()     // Catch:{ all -> 0x0036 }
            r2.show(r0, r6)     // Catch:{ all -> 0x0036 }
            monitor-exit(r5)
            return
        L_0x0068:
            boolean r1 = r2 instanceof com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0078
            com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd r2 = (com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd) r2     // Catch:{ all -> 0x0036 }
            com.google.android.gms.internal.ads.zzdvv r6 = new com.google.android.gms.internal.ads.zzdvv     // Catch:{ all -> 0x0036 }
            r6.<init>()     // Catch:{ all -> 0x0036 }
            r2.show(r0, r6)     // Catch:{ all -> 0x0036 }
            monitor-exit(r5)
            return
        L_0x0078:
            com.google.android.gms.internal.ads.zzbdc r0 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0036 }
            java.lang.Object r0 = r0.zzb(r3)     // Catch:{ all -> 0x0036 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0036 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x00ab
            boolean r0 = r2 instanceof com.google.android.gms.ads.AdView     // Catch:{ all -> 0x0036 }
            if (r0 != 0) goto L_0x0090
            boolean r0 = r2 instanceof com.google.android.gms.ads.nativead.NativeAd     // Catch:{ all -> 0x0036 }
            if (r0 == 0) goto L_0x00ab
        L_0x0090:
            android.content.Intent r0 = new android.content.Intent     // Catch:{ all -> 0x0036 }
            r0.<init>()     // Catch:{ all -> 0x0036 }
            android.content.Context r1 = r5.zzj()     // Catch:{ all -> 0x0036 }
            java.lang.String r2 = "com.google.android.gms.ads.OutOfContextTestingActivity"
            r0.setClassName(r1, r2)     // Catch:{ all -> 0x0036 }
            java.lang.String r2 = "adUnit"
            r0.putExtra(r2, r6)     // Catch:{ all -> 0x0036 }
            com.google.android.gms.ads.internal.zzv.zzr()     // Catch:{ all -> 0x0036 }
            com.google.android.gms.ads.internal.util.zzs.zzU(r1, r0)     // Catch:{ all -> 0x0036 }
            monitor-exit(r5)
            return
        L_0x00ab:
            monitor-exit(r5)
            return
        L_0x00ad:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdwf.zzi(java.lang.String):void");
    }
}
