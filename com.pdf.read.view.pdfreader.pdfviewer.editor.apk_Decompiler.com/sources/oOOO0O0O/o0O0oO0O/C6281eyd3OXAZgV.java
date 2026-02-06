package oOOO0O0O.o0o0OO0o;

import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6281eyd3OXAZgV {
    @NotNull
    private static String ADS_INTERSTITIAL = "ads_inter";
    /* access modifiers changed from: private */
    @NotNull
    public static String CLICK = "f_click";
    /* access modifiers changed from: private */
    @NotNull
    public static String DISMISS = "f_dismiss";
    /* access modifiers changed from: private */
    @NotNull
    public static String FAIL_TO_LOAD = "f_ftl";
    /* access modifiers changed from: private */
    @NotNull
    public static String FAIL_TO_SHOW = "f_fts";
    public static final C6281eyd3OXAZgV HISPj7KHQ7 = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static String IMPRESSION = "f_impr";
    /* access modifiers changed from: private */
    @NotNull
    public static String LOAD = "f_load";
    @NotNull
    private static String REQUEST = "f_request";
    /* access modifiers changed from: private */
    @NotNull
    public static String SHOW = "f_show";
    private static String TAG = "eyd3OXAZgV";

    /* JADX WARNING: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void SJowARcXwM(android.app.Activity r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, kotlin.jvm.functions.Function0 r28, com.grow.common.utilities.ads.FullScreenLoadListener r29) {
        /*
            r10 = r24
            r8 = r26
            r11 = r27
            java.lang.String r0 = "activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "actName"
            r9 = r25
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "keyForAdIDFromInterstitialAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "adId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "cachedCallBack"
            r12 = r28
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r1 = "interstitial"
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x005f
            java.util.Iterator r0 = r0.iterator()
        L_0x0037:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x004f
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r8)
            if (r5 == 0) goto L_0x0037
            goto L_0x0050
        L_0x004f:
            r4 = r3
        L_0x0050:
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            if (r4 == 0) goto L_0x005f
            java.util.ArrayList r0 = r4.getCachedAdList()
            if (r0 == 0) goto L_0x005f
            int r0 = r0.size()
            goto L_0x0060
        L_0x005f:
            r0 = r2
        L_0x0060:
            java.util.Map r4 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r4 = r4.get(r1)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x0092
            java.util.Iterator r4 = r4.iterator()
        L_0x0070:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0088
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.grow.common.utilities.ads.model.AdsCachedModel r6 = (com.grow.common.utilities.ads.model.AdsCachedModel) r6
            java.lang.String r6 = r6.getKeyFrom()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r8)
            if (r6 == 0) goto L_0x0070
            goto L_0x0089
        L_0x0088:
            r5 = r3
        L_0x0089:
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            if (r5 == 0) goto L_0x0092
            int r4 = r5.getAdListSize()
            goto L_0x0093
        L_0x0092:
            r4 = r2
        L_0x0093:
            if (r0 >= r4) goto L_0x01ef
            java.util.Map r4 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r4 = r4.get(r1)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x00e3
            java.util.Iterator r4 = r4.iterator()
        L_0x00a5:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00bd
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.grow.common.utilities.ads.model.AdsCachedModel r6 = (com.grow.common.utilities.ads.model.AdsCachedModel) r6
            java.lang.String r6 = r6.getKeyFrom()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r8)
            if (r6 == 0) goto L_0x00a5
            goto L_0x00be
        L_0x00bd:
            r5 = r3
        L_0x00be:
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            if (r5 == 0) goto L_0x00e3
            java.util.ArrayList r4 = r5.getCachedAdList()
            if (r4 == 0) goto L_0x00e3
            com.grow.common.utilities.ads.model.AdDataModel r5 = new com.grow.common.utilities.ads.model.AdDataModel
            r22 = 255(0xff, float:3.57E-43)
            r23 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r13 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r4.add(r0, r5)
        L_0x00e3:
            java.util.Map r4 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r1 = r4.get(r1)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L_0x011e
            java.util.Iterator r1 = r1.iterator()
        L_0x00f3:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x010b
            java.lang.Object r4 = r1.next()
            r5 = r4
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r8)
            if (r5 == 0) goto L_0x00f3
            goto L_0x010c
        L_0x010b:
            r4 = r3
        L_0x010c:
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            if (r4 == 0) goto L_0x011e
            java.util.ArrayList r1 = r4.getCachedAdList()
            if (r1 == 0) goto L_0x011e
            java.lang.Object r0 = r1.get(r0)
            com.grow.common.utilities.ads.model.AdDataModel r0 = (com.grow.common.utilities.ads.model.AdDataModel) r0
            r13 = r0
            goto L_0x011f
        L_0x011e:
            r13 = r3
        L_0x011f:
            if (r13 == 0) goto L_0x01ea
            boolean r0 = r13.isAdLoading()
            if (r0 != 0) goto L_0x01ef
            com.google.android.gms.ads.interstitial.InterstitialAd r0 = r13.getMAdInterstitialAd()
            if (r0 != 0) goto L_0x01ef
            r0 = 1
            r13.setAdLoading(r0)
            r13.setAdStatus(r2)
            r13.setOldActName(r3)
            android.content.res.Resources r0 = r24.getResources()
            r1 = 2131951636(0x7f130014, float:1.9539692E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0163
            android.content.res.Resources r0 = r24.getResources()
            r1 = 2131951617(0x7f130001, float:1.9539654E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L_0x015a
            goto L_0x0163
        L_0x015a:
            java.lang.String r0 = ADS_INTERSTITIAL
            java.lang.String r1 = "_"
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r0, r1, r8)
            goto L_0x0165
        L_0x0163:
            java.lang.String r0 = ADS_INTERSTITIAL
        L_0x0165:
            r13.setEventName(r0)
            int r0 = r27.length()
            if (r0 <= 0) goto L_0x01be
            long r14 = java.lang.System.currentTimeMillis()
            kotlin.jvm.functions.Function7 r0 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.String r1 = r13.getEventName()
            if (r1 != 0) goto L_0x017e
            java.lang.String r1 = ""
        L_0x017e:
            java.lang.String r2 = REQUEST
            java.lang.String r5 = r13.getOldActName()
            r6 = 0
            r7 = 0
            r3 = r25
            r4 = r27
            r0.invoke(r1, r2, r3, r4, r5, r6, r7)
            com.grow.common.utilities.debug.auto.AdAutoLogger r0 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            r6 = 16
            java.lang.String r2 = "Interstitial"
            r5 = 0
            r1 = r24
            r3 = r27
            r4 = r26
            com.grow.common.utilities.debug.auto.AdAutoLogger.logAdLoadStart$default(r0, r1, r2, r3, r4, r5, r6, r7)
            com.google.android.gms.ads.AdRequest$Builder r0 = new com.google.android.gms.ads.AdRequest$Builder
            r0.<init>()
            com.google.android.gms.ads.AdRequest r7 = r0.build()
            oOOO0O0O.o0o0OO0o.HISPj7KHQ7 r6 = new oOOO0O0O.o0o0OO0o.HISPj7KHQ7
            r0 = r6
            r1 = r13
            r2 = r25
            r4 = r14
            r13 = r6
            r6 = r24
            r14 = r7
            r7 = r26
            r8 = r28
            r9 = r29
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            com.google.android.gms.ads.interstitial.InterstitialAd.load(r10, r11, r14, r13)
            goto L_0x01ef
        L_0x01be:
            java.lang.String r0 = TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " loadInterstitialAd: Ad id not found for "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            boolean r1 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r1 == 0) goto L_0x01e4
            java.lang.String r1 = "AdLibrary"
            android.util.Log.w(r1, r0)
        L_0x01e4:
            if (r29 == 0) goto L_0x01ef
            r29.onAdNoIDFound()
            goto L_0x01ef
        L_0x01ea:
            if (r29 == 0) goto L_0x01ef
            r29.onAdNoIDFound()
        L_0x01ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0o.C6281eyd3OXAZgV.SJowARcXwM(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, com.grow.common.utilities.ads.FullScreenLoadListener):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB(android.app.Activity r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, com.grow.common.utilities.ads.FullScreenShowListener r19) {
        /*
            r13 = this;
            r9 = r14
            r3 = r15
            r5 = r16
            java.lang.String r0 = "activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "actName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "keyForAdIDFromInterstitialAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "adID"
            r8 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r1 = "interstitial"
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x006d
            java.util.Iterator r0 = r0.iterator()
        L_0x002d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0045
            java.lang.Object r2 = r0.next()
            r4 = r2
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x002d
            goto L_0x0046
        L_0x0045:
            r2 = r1
        L_0x0046:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x006d
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x006d
            java.util.Iterator r0 = r0.iterator()
        L_0x0054:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0068
            java.lang.Object r2 = r0.next()
            r4 = r2
            com.grow.common.utilities.ads.model.AdDataModel r4 = (com.grow.common.utilities.ads.model.AdDataModel) r4
            com.google.android.gms.ads.interstitial.InterstitialAd r4 = r4.getMAdInterstitialAd()
            if (r4 == 0) goto L_0x0054
            goto L_0x0069
        L_0x0068:
            r2 = r1
        L_0x0069:
            com.grow.common.utilities.ads.model.AdDataModel r2 = (com.grow.common.utilities.ads.model.AdDataModel) r2
            r10 = r2
            goto L_0x006e
        L_0x006d:
            r10 = r1
        L_0x006e:
            oOOO0O0O.o0o0OO.eyd3OXAZgV r6 = new oOOO0O0O.o0o0OO.eyd3OXAZgV
            r0 = 3
            r6.<init>(r10, r5, r0)
            if (r10 == 0) goto L_0x00d2
            java.lang.String r0 = r10.getOldActName()
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L_0x0083
            r10.setOldActName(r1)
        L_0x0083:
            long r0 = r10.getLoadedTime()
            long r11 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.cWbN6pumKk()
            boolean r0 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(r0, r11)
            if (r0 != 0) goto L_0x00ae
            r6.invoke()
            if (r18 == 0) goto L_0x00a8
            oOOO0O0O.o00OoOO0.Oooo0o0 r4 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r0 = 17
            r4.<init>(r0)
            r6 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r5 = r6
            SJowARcXwM(r0, r1, r2, r3, r4, r5)
        L_0x00a8:
            if (r19 == 0) goto L_0x00ad
            r19.onAdFailToShow()
        L_0x00ad:
            return
        L_0x00ae:
            com.google.android.gms.ads.interstitial.InterstitialAd r11 = r10.getMAdInterstitialAd()
            if (r11 == 0) goto L_0x00c8
            oOOO0O0O.o0o0OO0o.Wja3o2vx62 r12 = new oOOO0O0O.o0o0OO0o.Wja3o2vx62
            r0 = r12
            r1 = r19
            r2 = r10
            r3 = r15
            r4 = r14
            r5 = r16
            r7 = r18
            r8 = r17
            r0.<init>((com.grow.common.utilities.ads.FullScreenShowListener) r1, (com.grow.common.utilities.ads.model.AdDataModel) r2, (java.lang.String) r3, (android.app.Activity) r4, (java.lang.String) r5, (oOOO0O0O.o0o0OO.C6264eyd3OXAZgV) r6, (boolean) r7, (java.lang.String) r8)
            r11.setFullScreenContentCallback(r12)
        L_0x00c8:
            com.google.android.gms.ads.interstitial.InterstitialAd r0 = r10.getMAdInterstitialAd()
            if (r0 == 0) goto L_0x00fd
            r0.show(r14)
            goto L_0x00fd
        L_0x00d2:
            java.lang.String r0 = TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " showInterstitialAd: Ad id not found for "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            boolean r1 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r1 == 0) goto L_0x00f8
            java.lang.String r1 = "AdLibrary_error"
            android.util.Log.e(r1, r0)
        L_0x00f8:
            if (r19 == 0) goto L_0x00fd
            r19.onAdFailToShow()
        L_0x00fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0o.C6281eyd3OXAZgV.OyIbF7L6XB(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, boolean, com.grow.common.utilities.ads.FullScreenShowListener):void");
    }
}
