package oOOO0O0O.o0o0OO0;

import android.app.Activity;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel;
import com.grow.common.utilities.ads.model.AdDataModel;
import oOOO0O0O.o0o0OO.C6264eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0o0OO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6266Wja3o2vx62 extends FullScreenContentCallback {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ boolean o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ FullScreenShowListener o0000Oo;
    public final /* synthetic */ Activity o0000Oo0;
    public final /* synthetic */ Object o0000OoO;
    public final /* synthetic */ Object o0000o0;

    public C6266Wja3o2vx62(InterstitialAdDataModel interstitialAdDataModel, String str, boolean z, String str2, Activity activity, String str3, FullScreenShowListener fullScreenShowListener) {
        this.o0000OoO = interstitialAdDataModel;
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = str2;
        this.o0000Oo0 = activity;
        this.o0000o0 = str3;
        this.o0000Oo = fullScreenShowListener;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        r5 = r8.getMAppOpenAd();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAdClicked() {
        /*
            r9 = this;
            int r0 = r9.o0000OO0
            switch(r0) {
                case 0: goto L_0x0046;
                default: goto L_0x0005;
            }
        L_0x0005:
            super.onAdClicked()
            kotlin.jvm.functions.Function7 r1 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.Object r0 = r9.o0000OoO
            com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel r0 = (com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel) r0
            java.lang.String r2 = r0.getEventName()
            java.lang.String r3 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.CLICK
            com.google.android.gms.ads.interstitial.InterstitialAd r4 = r0.getMAdInterstitialAd()
            r5 = 0
            if (r4 == 0) goto L_0x0025
            java.lang.String r4 = r4.getAdUnitId()
            r6 = r4
            goto L_0x0026
        L_0x0025:
            r6 = r5
        L_0x0026:
            java.lang.String r7 = r0.getOldActName()
            com.google.android.gms.ads.interstitial.InterstitialAd r0 = r0.getMAdInterstitialAd()
            if (r0 == 0) goto L_0x003b
            com.google.android.gms.ads.ResponseInfo r0 = r0.getResponseInfo()
            if (r0 == 0) goto L_0x003b
            java.lang.String r0 = r0.getMediationAdapterClassName()
            goto L_0x003c
        L_0x003b:
            r0 = r5
        L_0x003c:
            r8 = 0
            java.lang.String r4 = r9.o0000OO
            r5 = r6
            r6 = r7
            r7 = r0
            r1.invoke(r2, r3, r4, r5, r6, r7, r8)
            return
        L_0x0046:
            super.onAdClicked()
            com.grow.common.utilities.ads.FullScreenShowListener r0 = r9.o0000Oo
            r0.onAdClick()
            kotlin.jvm.functions.Function6 r1 = oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.eyd3OXAZgV()
            java.lang.String r0 = ""
            java.lang.Object r2 = r9.o0000OoO
            r8 = r2
            com.grow.common.utilities.ads.model.AdDataModel r8 = (com.grow.common.utilities.ads.model.AdDataModel) r8
            if (r8 == 0) goto L_0x0061
            java.lang.String r2 = r8.getEventName()
            if (r2 != 0) goto L_0x0062
        L_0x0061:
            r2 = r0
        L_0x0062:
            java.lang.String r3 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.CLICK
            r4 = 0
            if (r8 == 0) goto L_0x0074
            com.google.android.gms.ads.appopen.AppOpenAd r5 = r8.getMAppOpenAd()
            if (r5 == 0) goto L_0x0074
            java.lang.String r5 = r5.getAdUnitId()
            goto L_0x0075
        L_0x0074:
            r5 = r4
        L_0x0075:
            if (r8 == 0) goto L_0x0087
            com.google.android.gms.ads.appopen.AppOpenAd r6 = r8.getMAppOpenAd()
            if (r6 == 0) goto L_0x0087
            com.google.android.gms.ads.ResponseInfo r6 = r6.getResponseInfo()
            if (r6 == 0) goto L_0x0087
            java.lang.String r4 = r6.getMediationAdapterClassName()
        L_0x0087:
            r6 = r4
            r7 = 0
            android.app.Activity r4 = r9.o0000Oo0
            r1.invoke(r2, r3, r4, r5, r6, r7)
            com.grow.common.utilities.debug.auto.AdAutoLogger r1 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            com.google.android.gms.ads.appopen.AppOpenAd r2 = r8.getMAppOpenAd()
            if (r2 == 0) goto L_0x009e
            java.lang.String r2 = r2.getAdUnitId()
            if (r2 != 0) goto L_0x009d
            goto L_0x009e
        L_0x009d:
            r0 = r2
        L_0x009e:
            java.lang.String r2 = r9.o0000OO
            android.app.Activity r3 = r9.o0000Oo0
            java.lang.String r4 = "AppOpen"
            r1.logAdClick(r3, r4, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0.C6266Wja3o2vx62.onAdClicked():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0097, code lost:
        r6 = r0.getMAppOpenAd();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAdDismissedFullScreenContent() {
        /*
            r10 = this;
            int r0 = r10.o0000OO0
            switch(r0) {
                case 0: goto L_0x0078;
                default: goto L_0x0005;
            }
        L_0x0005:
            super.onAdDismissedFullScreenContent()
            kotlin.jvm.functions.Function7 r1 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.Object r0 = r10.o0000OoO
            com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel r0 = (com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel) r0
            java.lang.String r2 = r0.getEventName()
            java.lang.String r3 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.DISMISS
            com.google.android.gms.ads.interstitial.InterstitialAd r4 = r0.getMAdInterstitialAd()
            r9 = 0
            if (r4 == 0) goto L_0x0025
            java.lang.String r4 = r4.getAdUnitId()
            r5 = r4
            goto L_0x0026
        L_0x0025:
            r5 = r9
        L_0x0026:
            java.lang.String r6 = r0.getOldActName()
            com.google.android.gms.ads.interstitial.InterstitialAd r4 = r0.getMAdInterstitialAd()
            if (r4 == 0) goto L_0x003c
            com.google.android.gms.ads.ResponseInfo r4 = r4.getResponseInfo()
            if (r4 == 0) goto L_0x003c
            java.lang.String r4 = r4.getMediationAdapterClassName()
            r7 = r4
            goto L_0x003d
        L_0x003c:
            r7 = r9
        L_0x003d:
            r8 = 0
            java.lang.String r4 = r10.o0000OO
            r1.invoke(r2, r3, r4, r5, r6, r7, r8)
            r0.setMAdInterstitialAd(r9)
            r1 = 5
            r0.setAdStatus(r1)
            boolean r1 = r10.o0000OOO
            if (r1 == 0) goto L_0x0069
            java.util.Map r1 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.interstitialAdMap
            java.lang.String r2 = r10.o0000OOo
            r1.put(r2, r9)
            oOOO0O0O.o0OOoOo0.OooO0O0 r1 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r3 = 22
            r1.<init>(r3)
            java.lang.String r3 = r10.o0000OO
            java.lang.Object r4 = r10.o0000o0
            java.lang.String r4 = (java.lang.String) r4
            android.app.Activity r5 = r10.o0000Oo0
            oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.OooO00o(r5, r3, r2, r4, r1)
        L_0x0069:
            r0.setOldActName(r9)
            r0 = 1
            oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.cWbN6pumKk(r0)
            com.grow.common.utilities.ads.FullScreenShowListener r0 = r10.o0000Oo
            if (r0 == 0) goto L_0x0077
            r0.onAdDismissed()
        L_0x0077:
            return
        L_0x0078:
            com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager r1 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.INSTANCE
            r0 = 0
            r1.setShowingAd(r0)
            kotlin.jvm.functions.Function6 r2 = oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.eyd3OXAZgV()
            java.lang.Object r0 = r10.o0000OoO
            com.grow.common.utilities.ads.model.AdDataModel r0 = (com.grow.common.utilities.ads.model.AdDataModel) r0
            if (r0 == 0) goto L_0x008e
            java.lang.String r3 = r0.getEventName()
            if (r3 != 0) goto L_0x0090
        L_0x008e:
            java.lang.String r3 = ""
        L_0x0090:
            java.lang.String r4 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.DISMISS
            r5 = 0
            if (r0 == 0) goto L_0x00a2
            com.google.android.gms.ads.appopen.AppOpenAd r6 = r0.getMAppOpenAd()
            if (r6 == 0) goto L_0x00a2
            java.lang.String r6 = r6.getAdUnitId()
            goto L_0x00a3
        L_0x00a2:
            r6 = r5
        L_0x00a3:
            if (r0 == 0) goto L_0x00b7
            com.google.android.gms.ads.appopen.AppOpenAd r0 = r0.getMAppOpenAd()
            if (r0 == 0) goto L_0x00b7
            com.google.android.gms.ads.ResponseInfo r0 = r0.getResponseInfo()
            if (r0 == 0) goto L_0x00b7
            java.lang.String r0 = r0.getMediationAdapterClassName()
            r7 = r0
            goto L_0x00b8
        L_0x00b7:
            r7 = r5
        L_0x00b8:
            r8 = 0
            android.app.Activity r5 = r10.o0000Oo0
            r2.invoke(r3, r4, r5, r6, r7, r8)
            boolean r0 = r10.o0000OOO
            if (r0 == 0) goto L_0x00d3
            oOOO0O0O.o00OoOO0.Oooo0o0 r5 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r0 = 10
            r5.<init>(r0)
            java.lang.String r3 = r10.o0000OO
            java.lang.String r4 = r10.o0000OOo
            android.app.Activity r2 = r10.o0000Oo0
            r6 = 0
            r1.loadOpenAd(r2, r3, r4, r5, r6)
        L_0x00d3:
            java.lang.Object r0 = r10.o0000o0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            com.grow.common.utilities.ads.FullScreenShowListener r0 = r10.o0000Oo
            r0.onAdDismissed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0.C6266Wja3o2vx62.onAdDismissedFullScreenContent():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d9, code lost:
        r9 = r4.getMAppOpenAd();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            int r2 = r0.o0000OO0
            switch(r2) {
                case 0: goto L_0x0088;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.String r2 = "p0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            super.onAdFailedToShowFullScreenContent(r22)
            java.lang.Object r2 = r0.o0000OoO
            com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel r2 = (com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel) r2
            r3 = 4
            r2.setAdStatus(r3)
            kotlin.jvm.functions.Function7 r4 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.String r5 = r2.getEventName()
            java.lang.String r6 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.FAIL_TO_SHOW
            com.google.android.gms.ads.interstitial.InterstitialAd r3 = r2.getMAdInterstitialAd()
            r12 = 0
            if (r3 == 0) goto L_0x0032
            java.lang.String r3 = r3.getAdUnitId()
            r8 = r3
            goto L_0x0033
        L_0x0032:
            r8 = r12
        L_0x0033:
            java.lang.String r9 = r2.getOldActName()
            com.google.android.gms.ads.interstitial.InterstitialAd r3 = r2.getMAdInterstitialAd()
            if (r3 == 0) goto L_0x0049
            com.google.android.gms.ads.ResponseInfo r3 = r3.getResponseInfo()
            if (r3 == 0) goto L_0x0049
            java.lang.String r3 = r3.getMediationAdapterClassName()
            r10 = r3
            goto L_0x004a
        L_0x0049:
            r10 = r12
        L_0x004a:
            int r1 = r22.getCode()
            java.lang.String r11 = java.lang.String.valueOf(r1)
            java.lang.String r7 = r0.o0000OO
            r4.invoke(r5, r6, r7, r8, r9, r10, r11)
            r2.setMAdInterstitialAd(r12)
            boolean r1 = r0.o0000OOO
            if (r1 == 0) goto L_0x0079
            java.util.Map r1 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.interstitialAdMap
            java.lang.String r3 = r0.o0000OOo
            r1.put(r3, r12)
            oOOO0O0O.o0OOoOo0.OooO0O0 r1 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r4 = 23
            r1.<init>(r4)
            java.lang.String r4 = r0.o0000OO
            java.lang.Object r5 = r0.o0000o0
            java.lang.String r5 = (java.lang.String) r5
            android.app.Activity r6 = r0.o0000Oo0
            oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.OooO00o(r6, r4, r3, r5, r1)
        L_0x0079:
            r2.setOldActName(r12)
            r1 = 1
            oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.cWbN6pumKk(r1)
            com.grow.common.utilities.ads.FullScreenShowListener r1 = r0.o0000Oo
            if (r1 == 0) goto L_0x0087
            r1.onAdFailToShow()
        L_0x0087:
            return
        L_0x0088:
            java.lang.String r2 = "adError"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager r3 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.INSTANCE
            r2 = 0
            r3.setShowingAd(r2)
            java.lang.String r2 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.TAG
            java.lang.String r4 = r22.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r2 = " onAdFailedToShowFullScreenContent: "
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = r5.toString()
            java.lang.String r4 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r4)
            boolean r4 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r4 == 0) goto L_0x00bf
            java.lang.String r4 = "AdLibrary"
            android.util.Log.d(r4, r2)
        L_0x00bf:
            kotlin.jvm.functions.Function6 r5 = oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.eyd3OXAZgV()
            java.lang.String r2 = ""
            java.lang.Object r4 = r0.o0000OoO
            com.grow.common.utilities.ads.model.AdDataModel r4 = (com.grow.common.utilities.ads.model.AdDataModel) r4
            if (r4 == 0) goto L_0x00d1
            java.lang.String r6 = r4.getEventName()
            if (r6 != 0) goto L_0x00d2
        L_0x00d1:
            r6 = r2
        L_0x00d2:
            java.lang.String r7 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.FAIL_TO_SHOW
            r8 = 0
            if (r4 == 0) goto L_0x00e4
            com.google.android.gms.ads.appopen.AppOpenAd r9 = r4.getMAppOpenAd()
            if (r9 == 0) goto L_0x00e4
            java.lang.String r9 = r9.getAdUnitId()
            goto L_0x00e5
        L_0x00e4:
            r9 = r8
        L_0x00e5:
            if (r4 == 0) goto L_0x00f7
            com.google.android.gms.ads.appopen.AppOpenAd r10 = r4.getMAppOpenAd()
            if (r10 == 0) goto L_0x00f7
            com.google.android.gms.ads.ResponseInfo r10 = r10.getResponseInfo()
            if (r10 == 0) goto L_0x00f7
            java.lang.String r8 = r10.getMediationAdapterClassName()
        L_0x00f7:
            r10 = r8
            int r8 = r22.getCode()
            java.lang.String r11 = java.lang.String.valueOf(r8)
            android.app.Activity r8 = r0.o0000Oo0
            r5.invoke(r6, r7, r8, r9, r10, r11)
            com.grow.common.utilities.debug.auto.AdAutoLogger r12 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            com.google.android.gms.ads.appopen.AppOpenAd r4 = r4.getMAppOpenAd()
            if (r4 == 0) goto L_0x0116
            java.lang.String r4 = r4.getAdUnitId()
            if (r4 != 0) goto L_0x0114
            goto L_0x0116
        L_0x0114:
            r15 = r4
            goto L_0x0117
        L_0x0116:
            r15 = r2
        L_0x0117:
            java.lang.String r2 = r22.getMessage()
            java.lang.String r4 = "Failed to show: "
            java.lang.String r19 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r4, r2)
            int r2 = r22.getCode()
            java.lang.String r20 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r0.o0000OO
            r17 = 0
            android.app.Activity r13 = r0.o0000Oo0
            java.lang.String r14 = "AppOpen"
            r16 = r2
            r12.logAdShowFailure(r13, r14, r15, r16, r17, r19, r20)
            int r1 = r22.getCode()
            r2 = 3
            if (r1 == r2) goto L_0x0159
            java.lang.Object r1 = r0.o0000o0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r1.invoke()
            boolean r1 = r0.o0000OOO
            if (r1 == 0) goto L_0x0159
            oOOO0O0O.o00OoOO0.Oooo0o0 r7 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r1 = 11
            r7.<init>(r1)
            java.lang.String r5 = r0.o0000OO
            java.lang.String r6 = r0.o0000OOo
            android.app.Activity r4 = r0.o0000Oo0
            r8 = 0
            r3.loadOpenAd(r4, r5, r6, r7, r8)
        L_0x0159:
            com.grow.common.utilities.ads.FullScreenShowListener r1 = r0.o0000Oo
            r1.onAdFailToShow()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0.C6266Wja3o2vx62.onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0072, code lost:
        r6 = r9.getMAppOpenAd();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAdImpression() {
        /*
            r22 = this;
            r0 = r22
            int r1 = r0.o0000OO0
            switch(r1) {
                case 0: goto L_0x004f;
                default: goto L_0x0007;
            }
        L_0x0007:
            super.onAdImpression()
            kotlin.jvm.functions.Function7 r2 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.Object r1 = r0.o0000OoO
            com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel r1 = (com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel) r1
            java.lang.String r3 = r1.getEventName()
            java.lang.String r4 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.IMPRESSION
            com.google.android.gms.ads.interstitial.InterstitialAd r5 = r1.getMAdInterstitialAd()
            r6 = 0
            if (r5 == 0) goto L_0x0027
            java.lang.String r5 = r5.getAdUnitId()
            r7 = r5
            goto L_0x0028
        L_0x0027:
            r7 = r6
        L_0x0028:
            java.lang.String r8 = r1.getOldActName()
            com.google.android.gms.ads.interstitial.InterstitialAd r1 = r1.getMAdInterstitialAd()
            if (r1 == 0) goto L_0x003d
            com.google.android.gms.ads.ResponseInfo r1 = r1.getResponseInfo()
            if (r1 == 0) goto L_0x003d
            java.lang.String r1 = r1.getMediationAdapterClassName()
            goto L_0x003e
        L_0x003d:
            r1 = r6
        L_0x003e:
            r9 = 0
            java.lang.String r5 = r0.o0000OO
            r6 = r7
            r7 = r8
            r8 = r1
            r2.invoke(r3, r4, r5, r6, r7, r8, r9)
            com.grow.common.utilities.ads.FullScreenShowListener r1 = r0.o0000Oo
            if (r1 == 0) goto L_0x004e
            r1.onAdImpression()
        L_0x004e:
            return
        L_0x004f:
            super.onAdImpression()
            com.grow.common.utilities.ads.FullScreenShowListener r1 = r0.o0000Oo
            r1.onAdImpression()
            kotlin.jvm.functions.Function6 r2 = oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.eyd3OXAZgV()
            java.lang.String r1 = ""
            java.lang.Object r3 = r0.o0000OoO
            r9 = r3
            com.grow.common.utilities.ads.model.AdDataModel r9 = (com.grow.common.utilities.ads.model.AdDataModel) r9
            if (r9 == 0) goto L_0x006a
            java.lang.String r3 = r9.getEventName()
            if (r3 != 0) goto L_0x006b
        L_0x006a:
            r3 = r1
        L_0x006b:
            java.lang.String r4 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.IMPRESSION
            r5 = 0
            if (r9 == 0) goto L_0x007d
            com.google.android.gms.ads.appopen.AppOpenAd r6 = r9.getMAppOpenAd()
            if (r6 == 0) goto L_0x007d
            java.lang.String r6 = r6.getAdUnitId()
            goto L_0x007e
        L_0x007d:
            r6 = r5
        L_0x007e:
            if (r9 == 0) goto L_0x0090
            com.google.android.gms.ads.appopen.AppOpenAd r7 = r9.getMAppOpenAd()
            if (r7 == 0) goto L_0x0090
            com.google.android.gms.ads.ResponseInfo r7 = r7.getResponseInfo()
            if (r7 == 0) goto L_0x0090
            java.lang.String r5 = r7.getMediationAdapterClassName()
        L_0x0090:
            r7 = r5
            r8 = 0
            android.app.Activity r5 = r0.o0000Oo0
            r2.invoke(r3, r4, r5, r6, r7, r8)
            com.grow.common.utilities.debug.auto.AdAutoLogger r10 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            com.google.android.gms.ads.appopen.AppOpenAd r2 = r9.getMAppOpenAd()
            if (r2 == 0) goto L_0x00a8
            java.lang.String r2 = r2.getAdUnitId()
            if (r2 != 0) goto L_0x00a6
            goto L_0x00a8
        L_0x00a6:
            r12 = r2
            goto L_0x00a9
        L_0x00a8:
            r12 = r1
        L_0x00a9:
            r17 = 0
            r19 = 0
            java.lang.String r11 = "AppOpen"
            java.lang.String r13 = r0.o0000OO
            java.lang.String r14 = "Impression"
            android.app.Activity r15 = r0.o0000Oo0
            r16 = 0
            r20 = 224(0xe0, float:3.14E-43)
            r21 = 0
            com.grow.common.utilities.debug.auto.AdAutoLogger.logAdEventAuto$default(r10, r11, r12, r13, r14, r15, r16, r17, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0.C6266Wja3o2vx62.onAdImpression():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0097, code lost:
        r6 = r1.getMAppOpenAd();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onAdShowedFullScreenContent() {
        /*
            r10 = this;
            int r0 = r10.o0000OO0
            switch(r0) {
                case 0: goto L_0x0053;
                default: goto L_0x0005;
            }
        L_0x0005:
            super.onAdShowedFullScreenContent()
            r0 = 0
            oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.cWbN6pumKk(r0)
            java.lang.Object r0 = r10.o0000OoO
            com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel r0 = (com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel) r0
            r1 = 3
            r0.setAdStatus(r1)
            kotlin.jvm.functions.Function7 r2 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.String r3 = r0.getEventName()
            java.lang.String r4 = oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI.SHOW
            com.google.android.gms.ads.interstitial.InterstitialAd r1 = r0.getMAdInterstitialAd()
            r5 = 0
            if (r1 == 0) goto L_0x002d
            java.lang.String r1 = r1.getAdUnitId()
            r6 = r1
            goto L_0x002e
        L_0x002d:
            r6 = r5
        L_0x002e:
            java.lang.String r7 = r0.getOldActName()
            com.google.android.gms.ads.interstitial.InterstitialAd r0 = r0.getMAdInterstitialAd()
            if (r0 == 0) goto L_0x0044
            com.google.android.gms.ads.ResponseInfo r0 = r0.getResponseInfo()
            if (r0 == 0) goto L_0x0044
            java.lang.String r0 = r0.getMediationAdapterClassName()
            r8 = r0
            goto L_0x0045
        L_0x0044:
            r8 = r5
        L_0x0045:
            r9 = 0
            java.lang.String r5 = r10.o0000OO
            r2.invoke(r3, r4, r5, r6, r7, r8, r9)
            com.grow.common.utilities.ads.FullScreenShowListener r0 = r10.o0000Oo
            if (r0 == 0) goto L_0x0052
            r0.onAdShow()
        L_0x0052:
            return
        L_0x0053:
            com.grow.common.utilities.ads.FullScreenShowListener r0 = r10.o0000Oo
            r0.onAdShow()
            java.lang.String r0 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " onAdShowedFullScreenContent."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            boolean r1 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r1 == 0) goto L_0x007d
            java.lang.String r1 = "AdLibrary"
            android.util.Log.d(r1, r0)
        L_0x007d:
            kotlin.jvm.functions.Function6 r2 = oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.eyd3OXAZgV()
            java.lang.String r0 = ""
            java.lang.Object r1 = r10.o0000OoO
            com.grow.common.utilities.ads.model.AdDataModel r1 = (com.grow.common.utilities.ads.model.AdDataModel) r1
            if (r1 == 0) goto L_0x008f
            java.lang.String r3 = r1.getEventName()
            if (r3 != 0) goto L_0x0090
        L_0x008f:
            r3 = r0
        L_0x0090:
            java.lang.String r4 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.SHOW
            r5 = 0
            if (r1 == 0) goto L_0x00a2
            com.google.android.gms.ads.appopen.AppOpenAd r6 = r1.getMAppOpenAd()
            if (r6 == 0) goto L_0x00a2
            java.lang.String r6 = r6.getAdUnitId()
            goto L_0x00a3
        L_0x00a2:
            r6 = r5
        L_0x00a3:
            if (r1 == 0) goto L_0x00b5
            com.google.android.gms.ads.appopen.AppOpenAd r7 = r1.getMAppOpenAd()
            if (r7 == 0) goto L_0x00b5
            com.google.android.gms.ads.ResponseInfo r7 = r7.getResponseInfo()
            if (r7 == 0) goto L_0x00b5
            java.lang.String r5 = r7.getMediationAdapterClassName()
        L_0x00b5:
            r7 = r5
            r8 = 0
            android.app.Activity r5 = r10.o0000Oo0
            r2.invoke(r3, r4, r5, r6, r7, r8)
            com.grow.common.utilities.debug.auto.AdAutoLogger r2 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            com.google.android.gms.ads.appopen.AppOpenAd r1 = r1.getMAppOpenAd()
            if (r1 == 0) goto L_0x00cc
            java.lang.String r1 = r1.getAdUnitId()
            if (r1 != 0) goto L_0x00cb
            goto L_0x00cc
        L_0x00cb:
            r0 = r1
        L_0x00cc:
            java.lang.String r1 = r10.o0000OO
            android.app.Activity r3 = r10.o0000Oo0
            java.lang.String r4 = "AppOpen"
            r2.logAdShow(r3, r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0.C6266Wja3o2vx62.onAdShowedFullScreenContent():void");
    }

    public C6266Wja3o2vx62(AdDataModel adDataModel, Activity activity, boolean z, String str, String str2, C6264eyd3OXAZgV eyd3oxazgv, FullScreenShowListener fullScreenShowListener) {
        this.o0000OoO = adDataModel;
        this.o0000Oo0 = activity;
        this.o0000OOO = z;
        this.o0000OO = str;
        this.o0000OOo = str2;
        this.o0000o0 = eyd3oxazgv;
        this.o0000Oo = fullScreenShowListener;
    }
}
