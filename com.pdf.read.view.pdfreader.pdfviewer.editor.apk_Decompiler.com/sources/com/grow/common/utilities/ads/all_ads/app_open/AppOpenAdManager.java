package com.grow.common.utilities.ads.all_ads.app_open;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o0o0OO.C6264eyd3OXAZgV;
import oOOO0O0O.o0o0OO0.C6266Wja3o2vx62;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.NotNull;

@Keep
public final class AppOpenAdManager {
    @NotNull
    private static String ADS_APPOPEN = "ads_appopen";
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
    /* access modifiers changed from: private */
    @NotNull
    public static String IMPRESSION = "f_impr";
    @NotNull
    public static final AppOpenAdManager INSTANCE = new AppOpenAdManager();
    /* access modifiers changed from: private */
    @NotNull
    public static String LOAD = "f_load";
    @NotNull
    private static String REQUEST = "f_request";
    /* access modifiers changed from: private */
    @NotNull
    public static String SHOW = "f_show";
    /* access modifiers changed from: private */
    @NotNull
    public static final String TAG = "app_open : ";
    private static boolean isShowingAd;

    private AppOpenAdManager() {
    }

    private final boolean isAdAvailable(AdDataModel adDataModel) {
        return adDataModel.getMAppOpenAd() != null && Wja3o2vx62.Ooooo0o(adDataModel.getLoadedTime(), C6287DxDJysLV5r.HISPj7KHQ7());
    }

    public static /* synthetic */ void loadOpenAd$default(AppOpenAdManager appOpenAdManager, Context context, String str, String str2, Function0 function0, FullScreenLoadListener fullScreenLoadListener, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new C2490Oooo0o0(8);
        }
        appOpenAdManager.loadOpenAd(context, str, str2, function0, fullScreenLoadListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadOpenAd$lambda$0() {
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void loadOpenAds(android.content.Context r13, java.lang.String r14, int r15, java.lang.String r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, com.grow.common.utilities.ads.FullScreenLoadListener r18) {
        /*
            r12 = this;
            r8 = r14
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r1 = "app_open"
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x0040
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002c
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            java.lang.String r3 = r3.getKeyFrom()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r14)
            if (r3 == 0) goto L_0x0014
            goto L_0x002d
        L_0x002c:
            r2 = r1
        L_0x002d:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x0040
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x0040
            r2 = r15
            java.lang.Object r0 = r0.get(r15)
            com.grow.common.utilities.ads.model.AdDataModel r0 = (com.grow.common.utilities.ads.model.AdDataModel) r0
            r9 = r0
            goto L_0x0041
        L_0x0040:
            r9 = r1
        L_0x0041:
            if (r9 == 0) goto L_0x00f8
            r10 = r12
            boolean r0 = r12.isAdAvailable(r9)
            if (r0 != 0) goto L_0x00f2
            android.content.res.Resources r0 = r13.getResources()
            r1 = 2131951636(0x7f130014, float:1.9539692E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r14, r0)
            if (r0 != 0) goto L_0x0076
            android.content.res.Resources r0 = r13.getResources()
            r1 = 2131951617(0x7f130001, float:1.9539654E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r14, r0)
            if (r0 == 0) goto L_0x006d
            goto L_0x0076
        L_0x006d:
            java.lang.String r0 = ADS_APPOPEN
            java.lang.String r1 = "_"
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r0, r1, r14)
            goto L_0x0078
        L_0x0076:
            java.lang.String r0 = ADS_APPOPEN
        L_0x0078:
            r9.setEventName(r0)
            int r0 = r16.length()
            if (r0 <= 0) goto L_0x00c9
            r0 = 1
            r9.setAdLoading(r0)
            kotlin.jvm.functions.Function6 r1 = oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7.eyd3OXAZgV()
            java.lang.String r2 = r9.getEventName()
            java.lang.String r3 = REQUEST
            r6 = 0
            r7 = 0
            r4 = r13
            r5 = r16
            r1.invoke(r2, r3, r4, r5, r6, r7)
            com.grow.common.utilities.debug.auto.AdAutoLogger r0 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            java.lang.String r2 = "AppOpen"
            r5 = 0
            r6 = 16
            r1 = r13
            r3 = r16
            r4 = r14
            com.grow.common.utilities.debug.auto.AdAutoLogger.logAdLoadStart$default(r0, r1, r2, r3, r4, r5, r6, r7)
            com.google.android.gms.ads.AdRequest$Builder r0 = new com.google.android.gms.ads.AdRequest$Builder
            r0.<init>()
            com.google.android.gms.ads.AdRequest r7 = r0.build()
            java.lang.String r0 = "build(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r0)
            oOOO0O0O.o0o0OO0.HISPj7KHQ7 r11 = new oOOO0O0O.o0o0OO0.HISPj7KHQ7
            r0 = r11
            r1 = r9
            r2 = r13
            r3 = r14
            r4 = r18
            r5 = r17
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = r13
            r1 = r16
            com.google.android.gms.ads.appopen.AppOpenAd.load(r13, r1, r7, r11)
            goto L_0x00fe
        L_0x00c9:
            if (r18 == 0) goto L_0x00ce
            r18.onAdNoIDFound()
        L_0x00ce:
            java.lang.String r0 = TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " open ads ids are null"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "message"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            boolean r1 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r1 == 0) goto L_0x00fe
            java.lang.String r1 = "AdLibrary"
            android.util.Log.d(r1, r0)
            goto L_0x00fe
        L_0x00f2:
            if (r18 == 0) goto L_0x00fe
            r18.onAdFailToLoad()
            goto L_0x00fe
        L_0x00f8:
            r10 = r12
            if (r18 == 0) goto L_0x00fe
            r18.onAdNoIDFound()
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.loadOpenAds(android.content.Context, java.lang.String, int, java.lang.String, kotlin.jvm.functions.Function0, com.grow.common.utilities.ads.FullScreenLoadListener):void");
    }

    /* access modifiers changed from: private */
    public final void logOpenAdImpressionData(Context context, String str, AppOpenAd appOpenAd) {
        appOpenAd.setOnPaidEventListener(new OyIbF7L6XB(str, 18, context, appOpenAd));
    }

    /* access modifiers changed from: private */
    public static final void logOpenAdImpressionData$lambda$13(String str, Context context, AppOpenAd appOpenAd, AdValue adValue) {
        C8255OooO0o0.OooOOO0(adValue, "adValue");
        Function6 eyd3OXAZgV = C6287DxDJysLV5r.eyd3OXAZgV();
        String string = context.getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        Long valueOf = Long.valueOf(adValue.getValueMicros());
        String currencyCode = adValue.getCurrencyCode();
        C8255OooO0o0.OooOO0o(currencyCode, "getCurrencyCode(...)");
        Integer valueOf2 = Integer.valueOf(adValue.getPrecisionType());
        String adUnitId = appOpenAd.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
        eyd3OXAZgV.invoke(str, string, valueOf, currencyCode, valueOf2, adUnitId);
        C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
        Function2 BsUTWEAMAI = C6287DxDJysLV5r.BsUTWEAMAI();
        String currencyCode2 = adValue.getCurrencyCode();
        C8255OooO0o0.OooOO0o(currencyCode2, "getCurrencyCode(...)");
        BsUTWEAMAI.invoke(currencyCode2, Long.valueOf(adValue.getValueMicros()));
    }

    /* access modifiers changed from: private */
    public static final Unit showAdIfAvailable$lambda$10(AdDataModel adDataModel, String str) {
        Object obj;
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get(FirebaseAnalytics.Event.APP_OPEN);
        ArrayList<AdDataModel> arrayList2 = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (adsCachedModel != null) {
                arrayList2 = adsCachedModel.getCachedAdList();
            }
        }
        if (arrayList2 != null && OooOO0.o00000(arrayList2, adDataModel)) {
            C8259OooOO0O.OyIbF7L6XB(arrayList2).remove(adDataModel);
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit showAdIfAvailable$lambda$11() {
        return Unit.INSTANCE;
    }

    public final boolean isAppOpenAdLoaded(@NotNull String str) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get(FirebaseAnalytics.Event.APP_OPEN);
        T t = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (!(adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null)) {
                Iterator<T> it3 = cachedAdList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    T next = it3.next();
                    if (((AdDataModel) next).getMAppOpenAd() != null) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        return Wja3o2vx62.Ooooo0o(t != null ? t.getLoadedTime() : 0, C6287DxDJysLV5r.HISPj7KHQ7());
    }

    public final boolean isShowingAd() {
        return isShowingAd;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void loadOpenAd(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.NotNull java.lang.String r22, @org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.Nullable com.grow.common.utilities.ads.FullScreenLoadListener r25) {
        /*
            r20 = this;
            r1 = r21
            r2 = r22
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "keyForAdIDFromAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "adID"
            r4 = r23
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "cachedCallback"
            r5 = r24
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r3 = "app_open"
            java.lang.Object r0 = r0.get(r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r6 = 0
            r7 = 0
            if (r0 == 0) goto L_0x0059
            java.util.Iterator r0 = r0.iterator()
        L_0x0030:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x0048
            java.lang.Object r8 = r0.next()
            r9 = r8
            com.grow.common.utilities.ads.model.AdsCachedModel r9 = (com.grow.common.utilities.ads.model.AdsCachedModel) r9
            java.lang.String r9 = r9.getKeyFrom()
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r2)
            if (r9 == 0) goto L_0x0030
            goto L_0x0049
        L_0x0048:
            r8 = r7
        L_0x0049:
            com.grow.common.utilities.ads.model.AdsCachedModel r8 = (com.grow.common.utilities.ads.model.AdsCachedModel) r8
            if (r8 == 0) goto L_0x0059
            java.util.ArrayList r0 = r8.getCachedAdList()
            if (r0 == 0) goto L_0x0059
            int r0 = r0.size()
            r8 = r0
            goto L_0x005a
        L_0x0059:
            r8 = r6
        L_0x005a:
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r0 = r0.get(r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x008b
            java.util.Iterator r0 = r0.iterator()
        L_0x006a:
            boolean r9 = r0.hasNext()
            if (r9 == 0) goto L_0x0082
            java.lang.Object r9 = r0.next()
            r10 = r9
            com.grow.common.utilities.ads.model.AdsCachedModel r10 = (com.grow.common.utilities.ads.model.AdsCachedModel) r10
            java.lang.String r10 = r10.getKeyFrom()
            boolean r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r10, r2)
            if (r10 == 0) goto L_0x006a
            goto L_0x0083
        L_0x0082:
            r9 = r7
        L_0x0083:
            com.grow.common.utilities.ads.model.AdsCachedModel r9 = (com.grow.common.utilities.ads.model.AdsCachedModel) r9
            if (r9 == 0) goto L_0x008b
            int r6 = r9.getAdListSize()
        L_0x008b:
            if (r8 >= r6) goto L_0x0100
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0095
            r0 = r1
            android.app.Activity r0 = (android.app.Activity) r0
            goto L_0x0096
        L_0x0095:
            r0 = r7
        L_0x0096:
            if (r0 == 0) goto L_0x0100
            boolean r0 = r0.isDestroyed()
            if (r0 != 0) goto L_0x0100
            r0 = r1
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L_0x0100
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r0 = r0.get(r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x00f0
            java.util.Iterator r0 = r0.iterator()
        L_0x00b7:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00cf
            java.lang.Object r3 = r0.next()
            r6 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r6 = (com.grow.common.utilities.ads.model.AdsCachedModel) r6
            java.lang.String r6 = r6.getKeyFrom()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r2)
            if (r6 == 0) goto L_0x00b7
            r7 = r3
        L_0x00cf:
            com.grow.common.utilities.ads.model.AdsCachedModel r7 = (com.grow.common.utilities.ads.model.AdsCachedModel) r7
            if (r7 == 0) goto L_0x00f0
            java.util.ArrayList r0 = r7.getCachedAdList()
            if (r0 == 0) goto L_0x00f0
            com.grow.common.utilities.ads.model.AdDataModel r3 = new com.grow.common.utilities.ads.model.AdDataModel
            r16 = 0
            r17 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 255(0xff, float:3.57E-43)
            r19 = 0
            r9 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.add(r8, r3)
        L_0x00f0:
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r8
            r4 = r23
            r5 = r24
            r6 = r25
            r0.loadOpenAds(r1, r2, r3, r4, r5, r6)
        L_0x0100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.loadOpenAd(android.content.Context, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, com.grow.common.utilities.ads.FullScreenLoadListener):void");
    }

    public final void setShowingAd(boolean z) {
        isShowingAd = z;
    }

    public final void showAdIfAvailable(@NotNull Activity activity, @NotNull String str, @NotNull String str2, boolean z, @NotNull FullScreenShowListener fullScreenShowListener) {
        AppOpenAd mAppOpenAd;
        AppOpenAd mAppOpenAd2;
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        Activity activity2 = activity;
        String str3 = str;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str2, "adID");
        C8255OooO0o0.OooOOO0(fullScreenShowListener, "fullScreenShowListener");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get(FirebaseAnalytics.Event.APP_OPEN);
        T t = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (!(adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null)) {
                Iterator<T> it3 = cachedAdList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    T next = it3.next();
                    if (((AdDataModel) next).getMAppOpenAd() != null) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        T t2 = t;
        C6264eyd3OXAZgV eyd3oxazgv = new C6264eyd3OXAZgV(t2, str, 1);
        if (isShowingAd) {
            String str5 = TAG + " The app open ad is not ready yet.";
            C8255OooO0o0.OooOOO0(str5, "message");
            if (C6287DxDJysLV5r.OooO00o()) {
                Log.d("AdLibrary", str5);
            }
            loadOpenAd(activity, str, str2, new C2490Oooo0o0(9), (FullScreenLoadListener) null);
            fullScreenShowListener.onAdFailToShow();
            return;
        }
        if (!(t2 == null || (mAppOpenAd2 = t2.getMAppOpenAd()) == null)) {
            mAppOpenAd2.setFullScreenContentCallback(new C6266Wja3o2vx62((AdDataModel) t2, activity, z, str, str2, eyd3oxazgv, fullScreenShowListener));
        }
        isShowingAd = true;
        if (t2 != null && (mAppOpenAd = t2.getMAppOpenAd()) != null) {
            mAppOpenAd.show(activity);
        }
    }
}
