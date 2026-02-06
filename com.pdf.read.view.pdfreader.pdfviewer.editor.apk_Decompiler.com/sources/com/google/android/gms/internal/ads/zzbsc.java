package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.client.zzed;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.zza;
import com.google.android.gms.ads.zzc;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzbsc extends zzbro {
    private final RtbAdapter zza;
    /* access modifiers changed from: private */
    public MediationInterstitialAd zzb;
    /* access modifiers changed from: private */
    public MediationRewardedAd zzc;
    /* access modifiers changed from: private */
    public MediationAppOpenAd zzd;
    private String zze = "";

    public zzbsc(RtbAdapter rtbAdapter) {
        this.zza = rtbAdapter;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r2.getBundle(r1.zza.getClass().getName());
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.os.Bundle zzv(com.google.android.gms.ads.internal.client.zzm r2) {
        /*
            r1 = this;
            android.os.Bundle r2 = r2.zzm
            if (r2 == 0) goto L_0x0015
            com.google.android.gms.ads.mediation.rtb.RtbAdapter r0 = r1.zza
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            android.os.Bundle r2 = r2.getBundle(r0)
            if (r2 == 0) goto L_0x0015
            return r2
        L_0x0015:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbsc.zzv(com.google.android.gms.ads.internal.client.zzm):android.os.Bundle");
    }

    private static final Bundle zzw(String str) throws RemoteException {
        zzo.zzj("Server parameters: ".concat(String.valueOf(str)));
        try {
            Bundle bundle = new Bundle();
            if (str == null) {
                return bundle;
            }
            JSONObject jSONObject = new JSONObject(str);
            Bundle bundle2 = new Bundle();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle2.putString(next, jSONObject.getString(next));
            }
            return bundle2;
        } catch (JSONException e) {
            zzo.zzh("", e);
            throw new RemoteException();
        }
    }

    private static final boolean zzx(zzm zzm) {
        if (zzm.zzf) {
            return true;
        }
        zzbb.zzb();
        return zzf.zzw();
    }

    @Nullable
    private static final String zzy(String str, zzm zzm) {
        try {
            return new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
            return zzm.zzu;
        }
    }

    @Nullable
    public final zzed zze() {
        RtbAdapter rtbAdapter = this.zza;
        if (rtbAdapter instanceof zza) {
            try {
                return ((zza) rtbAdapter).getVideoController();
            } catch (Throwable th) {
                zzo.zzh("", th);
            }
        }
        return null;
    }

    public final zzbse zzf() throws RemoteException {
        return zzbse.zza(this.zza.getVersionInfo());
    }

    public final zzbse zzg() throws RemoteException {
        return zzbse.zza(this.zza.getSDKVersionInfo());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007a, code lost:
        throw new java.lang.IllegalArgumentException("Internal Error");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x008c, code lost:
        r1 = new com.google.android.gms.ads.mediation.MediationConfiguration(r6, r8);
        r6 = new java.util.ArrayList();
        r6.add(r1);
        r10.collectSignals(new com.google.android.gms.ads.mediation.rtb.RtbSignalData((android.content.Context) com.google.android.gms.dynamic.ObjectWrapper.unwrap(r5), r6, r7, com.google.android.gms.ads.zzc.zzc(r9.zze, r9.zzb, r9.zza)), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00af, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzh(com.google.android.gms.dynamic.IObjectWrapper r5, java.lang.String r6, android.os.Bundle r7, android.os.Bundle r8, com.google.android.gms.ads.internal.client.zzr r9, com.google.android.gms.internal.ads.zzbrs r10) throws android.os.RemoteException {
        /*
            r4 = this;
            com.google.android.gms.internal.ads.zzbsa r0 = new com.google.android.gms.internal.ads.zzbsa     // Catch:{ all -> 0x0071 }
            r0.<init>(r4, r10)     // Catch:{ all -> 0x0071 }
            com.google.android.gms.ads.mediation.rtb.RtbAdapter r10 = r4.zza     // Catch:{ all -> 0x0071 }
            com.google.android.gms.ads.mediation.MediationConfiguration r1 = new com.google.android.gms.ads.mediation.MediationConfiguration     // Catch:{ all -> 0x0071 }
            int r2 = r6.hashCode()     // Catch:{ all -> 0x0071 }
            switch(r2) {
                case -1396342996: goto L_0x004d;
                case -1052618729: goto L_0x0043;
                case -239580146: goto L_0x0039;
                case 604727084: goto L_0x002f;
                case 1167692200: goto L_0x0025;
                case 1778294298: goto L_0x001b;
                case 1911491517: goto L_0x0011;
                default: goto L_0x0010;
            }
        L_0x0010:
            goto L_0x0057
        L_0x0011:
            java.lang.String r2 = "rewarded_interstitial"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 3
            goto L_0x0058
        L_0x001b:
            java.lang.String r2 = "app_open_ad"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 6
            goto L_0x0058
        L_0x0025:
            java.lang.String r2 = "app_open"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 5
            goto L_0x0058
        L_0x002f:
            java.lang.String r2 = "interstitial"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 1
            goto L_0x0058
        L_0x0039:
            java.lang.String r2 = "rewarded"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 2
            goto L_0x0058
        L_0x0043:
            java.lang.String r2 = "native"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 4
            goto L_0x0058
        L_0x004d:
            java.lang.String r2 = "banner"
            boolean r6 = r6.equals(r2)
            if (r6 == 0) goto L_0x0057
            r6 = 0
            goto L_0x0058
        L_0x0057:
            r6 = -1
        L_0x0058:
            switch(r6) {
                case 0: goto L_0x008a;
                case 1: goto L_0x0087;
                case 2: goto L_0x0084;
                case 3: goto L_0x0081;
                case 4: goto L_0x007e;
                case 5: goto L_0x007b;
                case 6: goto L_0x005c;
                default: goto L_0x005b;
            }
        L_0x005b:
            goto L_0x0073
        L_0x005c:
            com.google.android.gms.internal.ads.zzbcv r6 = com.google.android.gms.internal.ads.zzbde.zzmm     // Catch:{ all -> 0x0071 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ all -> 0x0071 }
            java.lang.Object r6 = r2.zzb(r6)     // Catch:{ all -> 0x0071 }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x0071 }
            boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x0071 }
            if (r6 == 0) goto L_0x0073
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.APP_OPEN_AD     // Catch:{ all -> 0x0071 }
            goto L_0x008c
        L_0x0071:
            r6 = move-exception
            goto L_0x00b0
        L_0x0073:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0071 }
            java.lang.String r7 = "Internal Error"
            r6.<init>(r7)     // Catch:{ all -> 0x0071 }
            throw r6     // Catch:{ all -> 0x0071 }
        L_0x007b:
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.APP_OPEN_AD     // Catch:{ all -> 0x0071 }
            goto L_0x008c
        L_0x007e:
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.NATIVE     // Catch:{ all -> 0x0071 }
            goto L_0x008c
        L_0x0081:
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.REWARDED_INTERSTITIAL     // Catch:{ all -> 0x0071 }
            goto L_0x008c
        L_0x0084:
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.REWARDED     // Catch:{ all -> 0x0071 }
            goto L_0x008c
        L_0x0087:
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.INTERSTITIAL     // Catch:{ all -> 0x0071 }
            goto L_0x008c
        L_0x008a:
            com.google.android.gms.ads.AdFormat r6 = com.google.android.gms.ads.AdFormat.BANNER     // Catch:{ all -> 0x0071 }
        L_0x008c:
            r1.<init>(r6, r8)     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0071 }
            r6.<init>()     // Catch:{ all -> 0x0071 }
            r6.add(r1)     // Catch:{ all -> 0x0071 }
            com.google.android.gms.ads.mediation.rtb.RtbSignalData r8 = new com.google.android.gms.ads.mediation.rtb.RtbSignalData     // Catch:{ all -> 0x0071 }
            java.lang.Object r1 = com.google.android.gms.dynamic.ObjectWrapper.unwrap(r5)     // Catch:{ all -> 0x0071 }
            android.content.Context r1 = (android.content.Context) r1     // Catch:{ all -> 0x0071 }
            int r2 = r9.zze     // Catch:{ all -> 0x0071 }
            int r3 = r9.zzb     // Catch:{ all -> 0x0071 }
            java.lang.String r9 = r9.zza     // Catch:{ all -> 0x0071 }
            com.google.android.gms.ads.AdSize r9 = com.google.android.gms.ads.zzc.zzc(r2, r3, r9)     // Catch:{ all -> 0x0071 }
            r8.<init>(r1, r6, r7, r9)     // Catch:{ all -> 0x0071 }
            r10.collectSignals(r8, r0)     // Catch:{ all -> 0x0071 }
            return
        L_0x00b0:
            java.lang.String r7 = "Error generating signals for RTB"
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r7, r6)
            java.lang.String r7 = "adapter.collectSignals"
            com.google.android.gms.internal.ads.zzbpn.zza(r5, r6, r7)
            android.os.RemoteException r5 = new android.os.RemoteException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbsc.zzh(com.google.android.gms.dynamic.IObjectWrapper, java.lang.String, android.os.Bundle, android.os.Bundle, com.google.android.gms.ads.internal.client.zzr, com.google.android.gms.internal.ads.zzbrs):void");
    }

    public final void zzi(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbra zzbra, zzbpw zzbpw) throws RemoteException {
        zzm zzm2 = zzm;
        try {
            this.zza.loadRtbAppOpenAd(new MediationAppOpenAdConfiguration((Context) ObjectWrapper.unwrap(iObjectWrapper), str, zzw(str2), zzv(zzm2), zzx(zzm), zzm2.zzk, zzm2.zzg, zzm2.zzt, zzy(str2, zzm), this.zze), new zzbrz(this, zzbra, zzbpw));
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render app open ad.", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.loadRtbAppOpenAd");
            throw new RemoteException();
        }
    }

    public final void zzj(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrd zzbrd, zzbpw zzbpw, zzr zzr) throws RemoteException {
        zzm zzm2 = zzm;
        zzr zzr2 = zzr;
        try {
            zzbru zzbru = new zzbru(this, zzbrd, zzbpw);
            RtbAdapter rtbAdapter = this.zza;
            Bundle zzw = zzw(str2);
            Bundle zzv = zzv(zzm2);
            boolean zzx = zzx(zzm);
            Location location = zzm2.zzk;
            int i = zzm2.zzg;
            int i2 = zzm2.zzt;
            String zzy = zzy(str2, zzm);
            AdSize zzc2 = zzc.zzc(zzr2.zze, zzr2.zzb, zzr2.zza);
            String str3 = this.zze;
            MediationBannerAdConfiguration mediationBannerAdConfiguration = r5;
            MediationBannerAdConfiguration mediationBannerAdConfiguration2 = new MediationBannerAdConfiguration((Context) ObjectWrapper.unwrap(iObjectWrapper), str, zzw, zzv, zzx, location, i, i2, zzy, zzc2, str3);
            rtbAdapter.loadRtbBannerAd(mediationBannerAdConfiguration, zzbru);
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render banner ad.", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.loadRtbBannerAd");
            throw new RemoteException();
        }
    }

    public final void zzk(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrd zzbrd, zzbpw zzbpw, zzr zzr) throws RemoteException {
        try {
            zzbrv zzbrv = new zzbrv(this, zzbrd, zzbpw);
            RtbAdapter rtbAdapter = this.zza;
            Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
            zzw(str2);
            zzv(zzm);
            zzx(zzm);
            Location location = zzm.zzk;
            zzy(str2, zzm);
            zzc.zzc(zzr.zze, zzr.zzb, zzr.zza);
            zzbrv.onFailure(new AdError(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), MobileAds.ERROR_DOMAIN));
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render interscroller ad.", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.loadRtbInterscrollerAd");
            throw new RemoteException();
        }
    }

    public final void zzl(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrg zzbrg, zzbpw zzbpw) throws RemoteException {
        zzm zzm2 = zzm;
        try {
            this.zza.loadRtbInterstitialAd(new MediationInterstitialAdConfiguration((Context) ObjectWrapper.unwrap(iObjectWrapper), str, zzw(str2), zzv(zzm2), zzx(zzm), zzm2.zzk, zzm2.zzg, zzm2.zzt, zzy(str2, zzm), this.zze), new zzbrw(this, zzbrg, zzbpw));
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render interstitial ad.", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.loadRtbInterstitialAd");
            throw new RemoteException();
        }
    }

    public final void zzm(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrj zzbrj, zzbpw zzbpw) throws RemoteException {
        zzn(str, str2, zzm, iObjectWrapper, zzbrj, zzbpw, (zzbge) null);
    }

    public final void zzn(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrj zzbrj, zzbpw zzbpw, zzbge zzbge) throws RemoteException {
        zzm zzm2 = zzm;
        IObjectWrapper iObjectWrapper2 = iObjectWrapper;
        zzbrj zzbrj2 = zzbrj;
        zzbpw zzbpw2 = zzbpw;
        try {
            zzbrx zzbrx = new zzbrx(this, zzbrj2, zzbpw2);
            RtbAdapter rtbAdapter = this.zza;
            Bundle zzw = zzw(str2);
            Bundle zzv = zzv(zzm2);
            boolean zzx = zzx(zzm);
            Location location = zzm2.zzk;
            int i = zzm2.zzg;
            int i2 = zzm2.zzt;
            MediationNativeAdConfiguration mediationNativeAdConfiguration = r7;
            MediationNativeAdConfiguration mediationNativeAdConfiguration2 = new MediationNativeAdConfiguration((Context) ObjectWrapper.unwrap(iObjectWrapper), str, zzw, zzv, zzx, location, i, i2, zzy(str2, zzm), this.zze, zzbge);
            rtbAdapter.loadRtbNativeAdMapper(mediationNativeAdConfiguration, zzbrx);
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render native ad.", th);
            zzbpn.zza(iObjectWrapper2, th, "adapter.loadRtbNativeAd");
            throw new RemoteException();
        }
    }

    public final void zzo(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrm zzbrm, zzbpw zzbpw) throws RemoteException {
        zzm zzm2 = zzm;
        try {
            this.zza.loadRtbRewardedInterstitialAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.unwrap(iObjectWrapper), str, zzw(str2), zzv(zzm2), zzx(zzm), zzm2.zzk, zzm2.zzg, zzm2.zzt, zzy(str2, zzm), this.zze), new zzbsb(this, zzbrm, zzbpw));
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render rewarded interstitial ad.", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.loadRtbRewardedInterstitialAd");
            throw new RemoteException();
        }
    }

    public final void zzp(String str, String str2, zzm zzm, IObjectWrapper iObjectWrapper, zzbrm zzbrm, zzbpw zzbpw) throws RemoteException {
        zzm zzm2 = zzm;
        try {
            this.zza.loadRtbRewardedAd(new MediationRewardedAdConfiguration((Context) ObjectWrapper.unwrap(iObjectWrapper), str, zzw(str2), zzv(zzm2), zzx(zzm), zzm2.zzk, zzm2.zzg, zzm2.zzt, zzy(str2, zzm), this.zze), new zzbsb(this, zzbrm, zzbpw));
        } catch (Throwable th) {
            zzo.zzh("Adapter failed to render rewarded ad.", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.loadRtbRewardedAd");
            throw new RemoteException();
        }
    }

    public final void zzq(String str) {
        this.zze = str;
    }

    public final boolean zzr(IObjectWrapper iObjectWrapper) throws RemoteException {
        MediationAppOpenAd mediationAppOpenAd = this.zzd;
        if (mediationAppOpenAd == null) {
            return false;
        }
        try {
            mediationAppOpenAd.showAd((Context) ObjectWrapper.unwrap(iObjectWrapper));
            return true;
        } catch (Throwable th) {
            zzo.zzh("", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.showRtbAppOpenAd");
            return true;
        }
    }

    public final boolean zzs(IObjectWrapper iObjectWrapper) throws RemoteException {
        MediationInterstitialAd mediationInterstitialAd = this.zzb;
        if (mediationInterstitialAd == null) {
            return false;
        }
        try {
            mediationInterstitialAd.showAd((Context) ObjectWrapper.unwrap(iObjectWrapper));
            return true;
        } catch (Throwable th) {
            zzo.zzh("", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.showRtbInterstitialAd");
            return true;
        }
    }

    public final boolean zzt(IObjectWrapper iObjectWrapper) throws RemoteException {
        MediationRewardedAd mediationRewardedAd = this.zzc;
        if (mediationRewardedAd == null) {
            return false;
        }
        try {
            mediationRewardedAd.showAd((Context) ObjectWrapper.unwrap(iObjectWrapper));
            return true;
        } catch (Throwable th) {
            zzo.zzh("", th);
            zzbpn.zza(iObjectWrapper, th, "adapter.showRtbRewardedAd");
            return true;
        }
    }
}
