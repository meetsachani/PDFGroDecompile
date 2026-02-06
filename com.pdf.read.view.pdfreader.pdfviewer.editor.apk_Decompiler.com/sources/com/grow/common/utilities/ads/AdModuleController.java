package com.grow.common.utilities.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager;
import com.grow.common.utilities.ads.all_ads.p000native.eyd3OXAZgV;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.ironsource.s;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0o0O.C6204BsUTWEAMAI;
import oOOO0O0O.o0o0O.C6205DxDJysLV5r;
import oOOO0O0O.o0o0O.C6206HISPj7KHQ7;
import oOOO0O0O.o0o0O.C6207OooO00o;
import oOOO0O0O.o0o0O.C6208OooO0O0;
import oOOO0O0O.o0o0O.C6209OooO0OO;
import oOOO0O0O.o0o0O.C6210OooO0Oo;
import oOOO0O0O.o0o0O.C6211OooO0o;
import oOOO0O0O.o0o0O.C6212OooO0o0;
import oOOO0O0O.o0o0O.C6214OyIbF7L6XB;
import oOOO0O0O.o0o0O.C6215R7N8DF4OVS;
import oOOO0O0O.o0o0O.C6216SJowARcXwM;
import oOOO0O0O.o0o0O.C6217Wja3o2vx62;
import oOOO0O0O.o0o0O.C6218cWbN6pumKk;
import oOOO0O0O.o0o0O.C6219eyd3OXAZgV;
import oOOO0O0O.o0o0OO.C6256HISPj7KHQ7;
import oOOO0O0O.o0o0OO0O.C6270OooO00o;
import oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS;
import oOOO0O0O.o0o0OO0O.C6273SJowARcXwM;
import oOOO0O0O.o0o0OO0o.C6277BsUTWEAMAI;
import oOOO0O0O.o0o0OO0o.C6281eyd3OXAZgV;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdModuleController {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8218SJowARcXwM instance$delegate = HISPj7KHQ7.Wja3o2vx62(new C2490Oooo0o0(5));

    @Keep
    public static final class Companion {
        private Companion() {
        }

        private final AdModuleController getInstance() {
            return (AdModuleController) AdModuleController.instance$delegate.getValue();
        }

        @NotNull
        public final AdModuleController with() {
            return getInstance();
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static final AdModuleController instance_delegate$lambda$26() {
        return new AdModuleController();
    }

    public static /* synthetic */ AdModuleController loadAdOpenInspector$default(AdModuleController adModuleController, Activity activity, boolean z, ArrayList arrayList, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            arrayList = new ArrayList();
        }
        if ((i & 8) != 0) {
            function2 = null;
        }
        return adModuleController.loadAdOpenInspector(activity, z, arrayList, function2);
    }

    /* access modifiers changed from: private */
    public static final void loadAdOpenInspector$lambda$6(Function2 function2, AdInspectorError adInspectorError) {
        if (function2 != null) {
            Integer num = null;
            String message = adInspectorError != null ? adInspectorError.getMessage() : null;
            if (adInspectorError != null) {
                num = Integer.valueOf(adInspectorError.getCode());
            }
            function2.invoke(message, num);
        }
    }

    public static /* synthetic */ int loadAndShowNativeAd$default(AdModuleController adModuleController, Context context, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, String str3, NativeAdListener nativeAdListener, int i, Object obj) {
        int i2 = i;
        return adModuleController.loadAndShowNativeAd(context, str, str2, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? false : z2, z3, z4, (i2 & 128) != 0 ? false : z5, z6, frameLayout, viewGroup, pair, str3, nativeAdListener);
    }

    public static /* synthetic */ void loadAppOpenInOnPause$default(AdModuleController adModuleController, Activity activity, String str, String str2, boolean z, boolean z2, int i, boolean z3, List list, FullScreenLoadListener fullScreenLoadListener, int i2, Object obj) {
        int i3 = i2;
        adModuleController.loadAppOpenInOnPause(activity, str, str2, (i3 & 8) != 0 ? true : z, z2, i, z3, list, (i3 & 256) != 0 ? null : fullScreenLoadListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadAppOpenInOnPause$lambda$12(List list, Activity activity, String str, String str2, int i, boolean z, FullScreenLoadListener fullScreenLoadListener) {
        if (C6291HISPj7KHQ7.BsUTWEAMAI()) {
            Unit unused = loadAppOpenInOnPause$lambda$12$lambda$11(activity, str, str2, i, z, fullScreenLoadListener);
        } else if (!list.contains(activity.getClass()) && C6291HISPj7KHQ7.HISPj7KHQ7() && C6291HISPj7KHQ7.Wja3o2vx62()) {
            Unit unused2 = loadAppOpenInOnPause$lambda$12$lambda$11(activity, str, str2, i, z, fullScreenLoadListener);
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit loadAppOpenInOnPause$lambda$12$lambda$11(Activity activity, String str, String str2, int i, boolean z, FullScreenLoadListener fullScreenLoadListener) {
        BsUTWEAMAI.DxDJysLV5r(activity, str, str2, i, z, 1, fullScreenLoadListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void loadBannerAdsWithoutCaching$default(AdModuleController adModuleController, Context context, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FrameLayout frameLayout, Pair pair, BannerAdListener bannerAdListener, int i, Object obj) {
        int i2 = i;
        adModuleController.loadBannerAdsWithoutCaching(context, str, (i2 & 4) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? true : z2, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? false : z4, (i2 & 256) != 0 ? true : z5, frameLayout, pair, bannerAdListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadBannerAdsWithoutCaching$lambda$20(Context context, String str, String str2, Pair pair, String str3, boolean z, FrameLayout frameLayout, boolean z2, boolean z3, BannerAdListener bannerAdListener) {
        C6270OooO00o.DxDJysLV5r(context, str, str2, pair, str3, z, frameLayout, z2, z3, bannerAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void loadCachedInterstitialAd$default(AdModuleController adModuleController, Activity activity, String str, String str2, String str3, boolean z, boolean z2, int i, boolean z3, FullScreenLoadListener fullScreenLoadListener, int i2, Object obj) {
        int i3 = i2;
        adModuleController.loadCachedInterstitialAd(activity, str, (i3 & 4) != 0 ? activity.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i3 & 16) != 0 ? true : z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? 1 : i, (i3 & 128) != 0 ? false : z3, (i3 & 256) != 0 ? null : fullScreenLoadListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadCachedInterstitialAd$lambda$8(Activity activity, String str, String str2, String str3, int i, boolean z, FullScreenLoadListener fullScreenLoadListener) {
        BsUTWEAMAI.R7N8DF4OVS(i, 1, activity, fullScreenLoadListener, str, str2, str3, z);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void loadCachedRewardAd$default(AdModuleController adModuleController, Activity activity, String str, String str2, String str3, boolean z, boolean z2, int i, boolean z3, FullScreenLoadListener fullScreenLoadListener, int i2, Object obj) {
        int i3 = i2;
        adModuleController.loadCachedRewardAd(activity, str, (i3 & 4) != 0 ? activity.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i3 & 16) != 0 ? true : z, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? 1 : i, (i3 & 128) != 0 ? true : z3, (i3 & 256) != 0 ? null : fullScreenLoadListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadCachedRewardAd$lambda$9(Activity activity, String str, String str2, String str3, int i, boolean z, FullScreenLoadListener fullScreenLoadListener) {
        BsUTWEAMAI.SJowARcXwM(i, 1, activity, fullScreenLoadListener, str, str2, str3, z);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void loadInlineBannerAdsInList$default(AdModuleController adModuleController, Context context, String str, String str2, boolean z, boolean z2, String str3, BannerAdListener bannerAdListener, AdDataModel adDataModel, int i, String str4, int i2, CommonAdModelListener commonAdModelListener, int i3, Object obj) {
        int i4 = i3;
        adModuleController.loadInlineBannerAdsInList(context, str, (i4 & 4) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_APP) : str2, (i4 & 8) != 0 ? true : z, (i4 & 16) != 0 ? false : z2, str3, (i4 & 64) != 0 ? null : bannerAdListener, (i4 & 128) != 0 ? null : adDataModel, (i4 & 256) != 0 ? -1 : i, (i4 & 512) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_INLINE_BANNER) : str4, (i4 & 1024) != 0 ? 50 : i2, (i4 & 2048) != 0 ? null : commonAdModelListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadInlineBannerAdsInList$lambda$5(Context context, String str, String str2, String str3, String str4, int i, AdDataModel adDataModel, int i2, CommonAdModelListener commonAdModelListener, BannerAdListener bannerAdListener) {
        BsUTWEAMAI.eyd3OXAZgV(context, str, str2, str3, str4, i, adDataModel, i2, commonAdModelListener, bannerAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void loadInterstitialAdExcludeCache$default(AdModuleController adModuleController, Activity activity, String str, String str2, String str3, boolean z, boolean z2, FullScreenLoadListener fullScreenLoadListener, int i, Object obj) {
        adModuleController.loadInterstitialAdExcludeCache(activity, str, (i & 4) != 0 ? activity.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, fullScreenLoadListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadInterstitialAdExcludeCache$lambda$24(Activity activity, String str, String str2, String str3, FullScreenLoadListener fullScreenLoadListener) {
        int i = C6277BsUTWEAMAI.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        C6277BsUTWEAMAI.OooO00o(activity, str, str2, str3, fullScreenLoadListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void loadNativeAdInList$default(AdModuleController adModuleController, Context context, String str, boolean z, boolean z2, String str2, AdDataModel adDataModel, int i, String str3, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener, int i2, Object obj) {
        int i3 = i2;
        adModuleController.loadNativeAdInList(context, str, (i3 & 4) != 0 ? true : z, (i3 & 8) != 0 ? false : z2, str2, adDataModel, i, (i3 & 128) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_APP) : str3, (i3 & 256) != 0 ? null : commonAdModelListener, (i3 & 512) != 0 ? null : nativeAdListener);
    }

    /* access modifiers changed from: private */
    public static final Unit loadNativeAdInList$lambda$1(Context context, String str, String str2, String str3, int i, AdDataModel adDataModel, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener) {
        BsUTWEAMAI.OyIbF7L6XB(context, str, str2, str3, i, adDataModel, commonAdModelListener, nativeAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void preLoadCachedBanner$default(AdModuleController adModuleController, Context context, String str, String str2, String str3, boolean z, boolean z2, int i, boolean z3, BannerAdListener bannerAdListener, String str4, int i2, int i3, Object obj) {
        int i4 = i3;
        adModuleController.preLoadCachedBanner(context, str, (i4 & 4) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? false : z2, i, (i4 & 128) != 0 ? true : z3, (i4 & 256) != 0 ? null : bannerAdListener, (i4 & 512) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_ADAPTIVE_BANNER) : str4, (i4 & 1024) != 0 ? 50 : i2);
    }

    /* access modifiers changed from: private */
    public static final Unit preLoadCachedBanner$lambda$10(Context context, String str, String str2, String str3, String str4, int i, int i2, boolean z, BannerAdListener bannerAdListener) {
        BsUTWEAMAI.BsUTWEAMAI(context, str, str2, str3, str4, i, i2, 1, z, bannerAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void preLoadCachedNative$default(AdModuleController adModuleController, Context context, String str, String str2, boolean z, boolean z2, String str3, boolean z3, int i, boolean z4, NativeAdListener nativeAdListener, int i2, Object obj) {
        int i3 = i2;
        adModuleController.preLoadCachedNative(context, str, (i3 & 4) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_APP) : str2, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? false : z2, str3, (i3 & 64) != 0 ? true : z3, i, (i3 & 256) != 0 ? true : z4, (i3 & 512) != 0 ? null : nativeAdListener);
    }

    /* access modifiers changed from: private */
    public static final Unit preLoadCachedNative$lambda$0(Context context, String str, String str2, String str3, boolean z, int i, boolean z2, NativeAdListener nativeAdListener) {
        BsUTWEAMAI.cWbN6pumKk(context, str, str2, str3, z, i, 1, z2, nativeAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void preloadSingleNativeAllAd$default(AdModuleController adModuleController, Context context, String str, String str2, Pair pair, boolean z, boolean z2, boolean z3, boolean z4, NativeAdListener nativeAdListener, int i, Object obj) {
        int i2 = i;
        adModuleController.preloadSingleNativeAllAd(context, str, (i2 & 4) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_APP) : str2, pair, (i2 & 16) != 0 ? true : z, z2, (i2 & 64) != 0 ? true : z3, (i2 & 128) != 0 ? true : z4, (i2 & 256) != 0 ? null : nativeAdListener);
    }

    /* access modifiers changed from: private */
    public static final Unit preloadSingleNativeAllAd$lambda$22(Context context, String str, boolean z, String str2, Pair pair, boolean z2, NativeAdListener nativeAdListener) {
        eyd3OXAZgV.R7N8DF4OVS(context, str, z, str2, pair, z2, nativeAdListener);
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit runtimeLoadBannerAdsWithLegacyClass$lambda$19(Activity activity, String str, String str2, boolean z, boolean z2, FrameLayout frameLayout, String str3, Pair pair, boolean z3, boolean z4, BannerAdListener bannerAdListener) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        FrameLayout frameLayout2 = frameLayout;
        C8255OooO0o0.OooOOO0(frameLayout2, "bannerAdFrameLayout");
        String str4 = str3;
        C8255OooO0o0.OooOOO0(str4, "keyForAdIDFromBannerAdIdModelMap");
        Pair pair2 = pair;
        C8255OooO0o0.OooOOO0(pair2, "adIds");
        C6273SJowARcXwM.HISPj7KHQ7(activity, str, str2, z, z2, z4, frameLayout2, str4, pair2, z3, true, bannerAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showAppOpenInResume$default(AdModuleController adModuleController, Activity activity, String str, boolean z, boolean z2, String str2, List list, boolean z3, FullScreenShowListener fullScreenShowListener, int i, Object obj) {
        adModuleController.showAppOpenInResume(activity, str, (i & 4) != 0 ? true : z, z2, str2, list, z3, fullScreenShowListener);
    }

    /* access modifiers changed from: private */
    public static final Unit showAppOpenInResume$lambda$14(List list, Activity activity, String str, String str2, boolean z, FullScreenShowListener fullScreenShowListener) {
        if (!list.contains(activity.getClass()) && C6291HISPj7KHQ7.HISPj7KHQ7() && C6291HISPj7KHQ7.Wja3o2vx62()) {
            if (C6291HISPj7KHQ7.BsUTWEAMAI()) {
                Unit unused = showAppOpenInResume$lambda$14$lambda$13(activity, str, str2, z, fullScreenShowListener);
            } else if (C6291HISPj7KHQ7.DxDJysLV5r()) {
                C6291HISPj7KHQ7.OooO00o(false);
            } else {
                Unit unused2 = showAppOpenInResume$lambda$14$lambda$13(activity, str, str2, z, fullScreenShowListener);
            }
        }
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit showAppOpenInResume$lambda$14$lambda$13(Activity activity, String str, String str2, boolean z, FullScreenShowListener fullScreenShowListener) {
        AppOpenAdManager appOpenAdManager = AppOpenAdManager.INSTANCE;
        if (fullScreenShowListener == null) {
            fullScreenShowListener = new C4456OooO0O0(15);
        }
        appOpenAdManager.showAdIfAvailable(activity, str, str2, z, fullScreenShowListener);
        return Unit.INSTANCE;
    }

    /* access modifiers changed from: private */
    public static final Unit showBannerAdsWithoutCaching$lambda$21(Context context, String str, String str2, String str3, FrameLayout frameLayout, boolean z, boolean z2, BannerAdListener bannerAdListener) {
        C6270OooO00o.cWbN6pumKk(context, str, str2, str3, frameLayout, bannerAdListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showInlineBannerAdsInList$default(AdModuleController adModuleController, Context context, AdDataModel adDataModel, boolean z, boolean z2, FrameLayout frameLayout, String str, boolean z3, int i, BannerAdListener bannerAdListener, int i2, Object obj) {
        int i3 = i2;
        adModuleController.showInlineBannerAdsInList(context, adDataModel, (i3 & 4) != 0 ? true : z, (i3 & 8) != 0 ? false : z2, frameLayout, (i3 & 32) != 0 ? context.getResources().getString(R.string.ADLIB_CONST_INLINE_BANNER) : str, (i3 & 64) != 0 ? true : z3, (i3 & 128) != 0 ? 50 : i, bannerAdListener);
    }

    /* access modifiers changed from: private */
    public static final Unit showInlineBannerAdsInList$lambda$4(Context context, AdDataModel adDataModel, boolean z, String str, FrameLayout frameLayout, int i, BannerAdListener bannerAdListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "bannerAdControl");
        C8255OooO0o0.OooOOO0(frameLayout, "bannerAdFrameLayout");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (z) {
            ref$ObjectRef.element = C6272R7N8DF4OVS.eyd3OXAZgV(context, str, Integer.valueOf(i));
            frameLayout.setVisibility(0);
            frameLayout.removeAllViews();
            frameLayout.addView((View) ref$ObjectRef.element);
            ((ShimmerFrameLayout) ref$ObjectRef.element).eyd3OXAZgV();
        }
        ViewParent viewParent = null;
        if ((adDataModel != null ? adDataModel.getMBannerAdView() : null) == null || !Wja3o2vx62.Ooooo0o(adDataModel.getLoadedTime(), C6287DxDJysLV5r.Wja3o2vx62())) {
            if (z) {
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) ref$ObjectRef.element;
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.DxDJysLV5r();
                }
                ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) ref$ObjectRef.element;
                if (shimmerFrameLayout2 != null) {
                    shimmerFrameLayout2.setVisibility(8);
                }
            }
            frameLayout.setVisibility(8);
            Unit unit = Unit.INSTANCE;
            if (adDataModel != null) {
                adDataModel.setMBannerAdView((AdView) null);
                adDataModel.setOldActName((String) null);
                adDataModel.setLoadedTime(0);
            }
        } else {
            AdView mBannerAdView = adDataModel.getMBannerAdView();
            if (mBannerAdView != null) {
                viewParent = mBannerAdView.getParent();
            }
            if (viewParent != null) {
                ViewParent parent = mBannerAdView.getParent();
                C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(mBannerAdView);
            }
            frameLayout.addView(mBannerAdView);
            if (z) {
                ShimmerFrameLayout shimmerFrameLayout3 = (ShimmerFrameLayout) ref$ObjectRef.element;
                if (shimmerFrameLayout3 != null) {
                    shimmerFrameLayout3.DxDJysLV5r();
                }
                ShimmerFrameLayout shimmerFrameLayout4 = (ShimmerFrameLayout) ref$ObjectRef.element;
                if (shimmerFrameLayout4 != null) {
                    shimmerFrameLayout4.setVisibility(8);
                }
            }
            adDataModel.setBannerAndNativeInUse(true);
            if (bannerAdListener != null) {
                bannerAdListener.onAdLoad();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showInterstitialAd$default(AdModuleController adModuleController, Activity activity, String str, String str2, String str3, boolean z, boolean z2, boolean z3, FullScreenShowListener fullScreenShowListener, int i, Object obj) {
        adModuleController.showInterstitialAd(activity, str, (i & 4) != 0 ? activity.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? false : z3, fullScreenShowListener);
    }

    /* access modifiers changed from: private */
    public static final Unit showInterstitialAd$lambda$3(Activity activity, String str, String str2, String str3, boolean z, FullScreenShowListener fullScreenShowListener) {
        C6281eyd3OXAZgV.HISPj7KHQ7.OyIbF7L6XB(activity, str, str2, str3, z, fullScreenShowListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showInterstitialAdExcludeCache$default(AdModuleController adModuleController, Activity activity, String str, String str2, boolean z, boolean z2, boolean z3, FullScreenShowListener fullScreenShowListener, int i, Object obj) {
        adModuleController.showInterstitialAdExcludeCache(activity, str, (i & 4) != 0 ? activity.getResources().getString(R.string.ADLIB_CONST_APP) : str2, (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, fullScreenShowListener);
    }

    /* access modifiers changed from: private */
    public static final Unit showInterstitialAdExcludeCache$lambda$25(Activity activity, String str, String str2, boolean z, FullScreenShowListener fullScreenShowListener) {
        C6277BsUTWEAMAI.OooO0O0(activity, str, str2, z, fullScreenShowListener);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showNativeAdInList$default(AdModuleController adModuleController, Activity activity, AdDataModel adDataModel, boolean z, boolean z2, boolean z3, boolean z4, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, NativeAdListener nativeAdListener, int i, Object obj) {
        int i2 = i;
        adModuleController.showNativeAdInList(activity, adDataModel, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? true : z2, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? true : z4, frameLayout, viewGroup, (i2 & 256) != 0 ? null : pair, (i2 & 512) != 0 ? null : nativeAdListener);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit showNativeAdInList$lambda$2(android.app.Activity r8, com.grow.common.utilities.ads.model.AdDataModel r9, boolean r10, boolean r11, android.view.ViewGroup r12, kotlin.Pair r13, android.widget.FrameLayout r14, com.grow.common.utilities.ads.NativeAdListener r15) {
        /*
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "customAdditionalAdView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "nativeAdFrameLayout"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            r0 = 0
            r14.setVisibility(r0)
            r1 = 0
            if (r11 == 0) goto L_0x0018
            r11 = r1
            goto L_0x001d
        L_0x0018:
            oOOO0O0O.o0o0OO.HISPj7KHQ7 r11 = new oOOO0O0O.o0o0OO.HISPj7KHQ7
            r11.<init>(r8, r12, r10)
        L_0x001d:
            if (r11 == 0) goto L_0x002c
            r14.removeAllViews()
            com.google.android.gms.ads.nativead.NativeAdView r10 = r11.HISPj7KHQ7()
            r14.addView(r10)
            r11.DxDJysLV5r()
        L_0x002c:
            if (r11 == 0) goto L_0x0034
            com.google.android.gms.ads.nativead.NativeAdView r10 = r11.HISPj7KHQ7()
        L_0x0032:
            r6 = r10
            goto L_0x007d
        L_0x0034:
            int r10 = r14.getChildCount()
            oOOO0O0O.oO0oOOoO.SJowARcXwM r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0000oo(r0, r10)
            java.util.ArrayList r12 = new java.util.ArrayList
            r0 = 10
            int r0 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r10, r0)
            r12.<init>(r0)
            oOOO0O0O.oO0oOOoO.cWbN6pumKk r10 = r10.iterator()
        L_0x004b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x005d
            int r0 = r10.HISPj7KHQ7()
            android.view.View r0 = r14.getChildAt(r0)
            r12.add(r0)
            goto L_0x004b
        L_0x005d:
            java.util.Iterator r10 = r12.iterator()
        L_0x0061:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x0073
            java.lang.Object r12 = r10.next()
            r14 = r12
            android.view.View r14 = (android.view.View) r14
            boolean r14 = r14 instanceof com.google.android.gms.ads.nativead.NativeAdView
            if (r14 == 0) goto L_0x0061
            goto L_0x0074
        L_0x0073:
            r12 = r1
        L_0x0074:
            boolean r10 = r12 instanceof com.google.android.gms.ads.nativead.NativeAdView
            if (r10 == 0) goto L_0x007c
            r10 = r12
            com.google.android.gms.ads.nativead.NativeAdView r10 = (com.google.android.gms.ads.nativead.NativeAdView) r10
            goto L_0x0032
        L_0x007c:
            r6 = r1
        L_0x007d:
            if (r9 == 0) goto L_0x0084
            com.google.android.gms.ads.nativead.NativeAd r10 = r9.getMNativeAd()
            goto L_0x0085
        L_0x0084:
            r10 = r1
        L_0x0085:
            if (r10 != 0) goto L_0x008d
            if (r11 == 0) goto L_0x00ce
            r11.DxDJysLV5r()
            goto L_0x00ce
        L_0x008d:
            long r2 = r9.getLoadedTime()
            long r4 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.SJowARcXwM()
            boolean r10 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(r2, r4)
            if (r10 == 0) goto L_0x00ba
            if (r11 == 0) goto L_0x00a0
            r11.BsUTWEAMAI()
        L_0x00a0:
            com.google.android.gms.ads.nativead.NativeAd r3 = r9.getMNativeAd()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            java.lang.String r4 = r9.getMNativeAdId()
            java.lang.String r5 = r9.getMAdUnitName()
            r2 = r8
            r7 = r13
            com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.BsUTWEAMAI(r2, r3, r4, r5, r6, r7)
            if (r15 == 0) goto L_0x00ce
            r15.onAdLoad()
            goto L_0x00ce
        L_0x00ba:
            r9.setMNativeAd(r1)
            r9.setOldActName(r1)
            r12 = 0
            r9.setLoadedTime(r12)
            r8 = 1
            r9.setWantToDestroyObjectAfterImpression(r8)
            if (r11 == 0) goto L_0x00ce
            r11.DxDJysLV5r()
        L_0x00ce:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.ads.AdModuleController.showNativeAdInList$lambda$2(android.app.Activity, com.grow.common.utilities.ads.model.AdDataModel, boolean, boolean, android.view.ViewGroup, kotlin.Pair, android.widget.FrameLayout, com.grow.common.utilities.ads.NativeAdListener):kotlin.Unit");
    }

    public static /* synthetic */ void showRewardAd$default(AdModuleController adModuleController, Activity activity, String str, String str2, String str3, boolean z, boolean z2, boolean z3, C6211OooO0o oooO0o, int i, Object obj) {
        adModuleController.showRewardAd(activity, str, (i & 4) != 0 ? activity.getResources().getString(R.string.ADLIB_CONST_APP) : str2, str3, (i & 16) != 0 ? true : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? false : z3, oooO0o);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit showRewardAd$lambda$7(android.app.Activity r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, oOOO0O0O.o0o0O.C6211OooO0o r19) {
        /*
            r9 = r14
            r5 = r16
            r8 = r19
            r10 = 19
            java.lang.String r0 = "activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "actName"
            r2 = r15
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "keyForAdIDFromAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "adID"
            r6 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "adFinishListener"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r1 = "reward"
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x0076
            java.util.Iterator r0 = r0.iterator()
        L_0x0036:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004e
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0036
            goto L_0x004f
        L_0x004e:
            r3 = r1
        L_0x004f:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            if (r3 == 0) goto L_0x0076
            java.util.ArrayList r0 = r3.getCachedAdList()
            if (r0 == 0) goto L_0x0076
            java.util.Iterator r0 = r0.iterator()
        L_0x005d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0071
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdDataModel r4 = (com.grow.common.utilities.ads.model.AdDataModel) r4
            com.google.android.gms.ads.rewarded.RewardedAd r4 = r4.getMRewardedAd()
            if (r4 == 0) goto L_0x005d
            goto L_0x0072
        L_0x0071:
            r3 = r1
        L_0x0072:
            com.grow.common.utilities.ads.model.AdDataModel r3 = (com.grow.common.utilities.ads.model.AdDataModel) r3
            r11 = r3
            goto L_0x0077
        L_0x0076:
            r11 = r1
        L_0x0077:
            if (r11 == 0) goto L_0x00d7
            long r3 = r11.getLoadedTime()
            long r12 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OyIbF7L6XB()
            boolean r0 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(r3, r12)
            if (r0 != 0) goto L_0x00a6
            r11.setMRewardedAd(r1)
            r0 = 0
            r11.setLoadedTime(r0)
            r0 = r8
            oOOO0O0O.o0oooo.OooOOo0 r0 = (oOOO0O0O.o0oooo.C7094OooOOo0) r0
            r0.onAdFailToShow()
            oOOO0O0O.o00OoOO0.Oooo0o0 r4 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r4.<init>(r10)
            r7 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r5 = r7
            oOOO0O0O.o0o0OOO0.C6286Wja3o2vx62.OooO0O0(r0, r1, r2, r3, r4, r5)
            goto L_0x00dd
        L_0x00a6:
            oOOO0O0O.o0o0OO.eyd3OXAZgV r7 = new oOOO0O0O.o0o0OO.eyd3OXAZgV
            r0 = 4
            r7.<init>(r11, r5, r0)
            com.google.android.gms.ads.rewarded.RewardedAd r12 = r11.getMRewardedAd()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r12)
            oOOO0O0O.o0o0OO0o.Wja3o2vx62 r13 = new oOOO0O0O.o0o0OO0o.Wja3o2vx62
            r0 = r13
            r1 = r11
            r2 = r15
            r3 = r18
            r4 = r14
            r5 = r16
            r6 = r17
            r8 = r19
            r0.<init>((com.grow.common.utilities.ads.model.AdDataModel) r1, (java.lang.String) r2, (boolean) r3, (android.app.Activity) r4, (java.lang.String) r5, (java.lang.String) r6, (oOOO0O0O.o0o0OO.C6264eyd3OXAZgV) r7, (oOOO0O0O.o0o0O.C6211OooO0o) r8)
            r12.setFullScreenContentCallback(r13)
            com.google.android.gms.ads.rewarded.RewardedAd r0 = r11.getMRewardedAd()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            oOOO0O0O.o0o00OOO.OooO00o r1 = new oOOO0O0O.o0o00OOO.OooO00o
            r1.<init>(r10)
            r0.show(r14, r1)
            goto L_0x00dd
        L_0x00d7:
            r0 = r8
            oOOO0O0O.o0oooo.OooOOo0 r0 = (oOOO0O0O.o0oooo.C7094OooOOo0) r0
            r0.onAdFailToShow()
        L_0x00dd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.ads.AdModuleController.showRewardAd$lambda$7(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, boolean, oOOO0O0O.o0o0O.OooO0o):kotlin.Unit");
    }

    /* access modifiers changed from: private */
    public static final Unit showSingleNativeAllAd$lambda$23(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, String str2, Pair pair2, boolean z5, NativeAdListener nativeAdListener) {
        eyd3OXAZgV.DxDJysLV5r(context, str, z, z2, z3, z4, frameLayout, viewGroup, pair, str2, pair2, z5, nativeAdListener);
        return Unit.INSTANCE;
    }

    public final void clearAdsCacheMap() {
        BsUTWEAMAI.HISPj7KHQ7();
    }

    @Nullable
    public final AdDataModel getBannerAdLoadedItem(@NotNull String str, @NotNull String str2) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        C8255OooO0o0.OooOOO0(str, "keyFromMap");
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("banner");
        T t = null;
        if (arrayList == null) {
            return null;
        }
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
        if (adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null) {
            return null;
        }
        Iterator<T> it3 = cachedAdList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            T next = it3.next();
            AdDataModel adDataModel = (AdDataModel) next;
            if (C6272R7N8DF4OVS.DxDJysLV5r(str, str2)) {
                t = next;
                break;
            }
        }
        return (AdDataModel) t;
    }

    @Nullable
    public final AdDataModel getNativeAdLoadedItem(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        return com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.HISPj7KHQ7(str);
    }

    public final void initNativeAdLoadingCallback(@NotNull String str, @NotNull Function0<Unit> function0) {
        T t;
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        C8255OooO0o0.OooOOO0(str, "keyFromMap");
        C8255OooO0o0.OooOOO0(function0, "callback");
        if (com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.Wja3o2vx62(str)) {
            function0.invoke();
            return;
        }
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                t = null;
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
                    if (((AdDataModel) next).isAdLoading()) {
                        t = next;
                        break;
                    }
                }
                AdDataModel adDataModel = (AdDataModel) t;
                if (adDataModel != null) {
                    adDataModel.setNativeOrBannerAdLoadedCallback(function0);
                    return;
                }
            }
        }
        function0.invoke();
    }

    public final boolean isAdRewardLoaded(@NotNull String str) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get(s.j);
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
                    if (((AdDataModel) next).getMRewardedAd() != null) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        return Wja3o2vx62.Ooooo0o(t != null ? t.getLoadedTime() : 0, C6287DxDJysLV5r.OyIbF7L6XB());
    }

    public final boolean isAppOpenLoaded(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        return AppOpenAdManager.INSTANCE.isAppOpenAdLoaded(str);
    }

    public final boolean isBannerAdLoaded(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        return C6272R7N8DF4OVS.DxDJysLV5r(str, str2);
    }

    public final int isIntAdLoadingStatus(@NotNull String str) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("interstitial");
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
                    if (((AdDataModel) next).getMAdInterstitialAd() != null) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        if (t != null) {
            return t.isAdStatus();
        }
        return -1;
    }

    public final boolean isInterstitialAdExcludeCachingLoaded(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "adFrom");
        return C6277BsUTWEAMAI.OyIbF7L6XB(str);
    }

    public final boolean isNativeAdLoaded(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        return com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.Wja3o2vx62(str);
    }

    public final boolean isSingleNativeAdLoaded(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "adFrom");
        return eyd3OXAZgV.eyd3OXAZgV(str);
    }

    @NotNull
    public final AdModuleController loadAdOpenInspector(@NotNull Activity activity, boolean z, @NotNull ArrayList<String> arrayList, @Nullable Function2<? super String, ? super Integer, Unit> function2) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(arrayList, "deviceIds");
        if (!arrayList.isEmpty()) {
            new RequestConfiguration.Builder().setTestDeviceIds(arrayList);
            if (z) {
                MobileAds.openAdInspector(activity, new C4762BsUTWEAMAI(function2, 12));
            }
        }
        return this;
    }

    public final int loadAndShowNativeAd(@NotNull Context context, @NotNull String str, @NotNull String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, @NotNull FrameLayout frameLayout, @NotNull ViewGroup viewGroup, @Nullable Pair<Integer, Integer> pair, @NotNull String str3, @Nullable NativeAdListener nativeAdListener) {
        C6256HISPj7KHQ7 hISPj7KHQ7;
        NativeAdView nativeAdView;
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        Object obj2;
        Context context2 = context;
        FrameLayout frameLayout2 = frameLayout;
        ViewGroup viewGroup2 = viewGroup;
        String str4 = str3;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adID");
        C8255OooO0o0.OooOOO0(frameLayout2, "nativeAdFrameLayout");
        C8255OooO0o0.OooOOO0(viewGroup2, "customAdditionalAdView");
        C8255OooO0o0.OooOOO0(str4, "keyForAdIDFromNativeAdIdModelMap");
        if (z) {
            if (!z2) {
                T t = null;
                if (z5) {
                    boolean z7 = z3;
                    hISPj7KHQ7 = null;
                } else {
                    hISPj7KHQ7 = new C6256HISPj7KHQ7(context, viewGroup2, z3);
                }
                if (hISPj7KHQ7 != null) {
                    frameLayout2.setVisibility(0);
                    frameLayout.removeAllViews();
                    frameLayout2.addView(hISPj7KHQ7.HISPj7KHQ7());
                    hISPj7KHQ7.DxDJysLV5r();
                }
                if (hISPj7KHQ7 != null) {
                    nativeAdView = hISPj7KHQ7.HISPj7KHQ7();
                } else {
                    C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, frameLayout.getChildCount());
                    ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo, 10));
                    C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
                    while (R7N8DF4OVS.hasNext()) {
                        arrayList.add(frameLayout2.getChildAt(R7N8DF4OVS.HISPj7KHQ7()));
                    }
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (((View) obj2) instanceof NativeAdView) {
                            break;
                        }
                    }
                    nativeAdView = obj2 instanceof NativeAdView ? (NativeAdView) obj2 : null;
                }
                ArrayList arrayList2 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
                if (arrayList2 != null) {
                    Iterator it3 = arrayList2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str4)) {
                            break;
                        }
                    }
                    AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
                    if (!(adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null)) {
                        Iterator<T> it4 = cachedAdList.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            T next = it4.next();
                            AdDataModel adDataModel = (AdDataModel) next;
                            if (com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.Wja3o2vx62(str3)) {
                                t = next;
                                break;
                            }
                        }
                        t = (AdDataModel) t;
                    }
                }
                return com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.eyd3OXAZgV(nativeAdView, nativeAdListener, str, context, str2, z3, z6, frameLayout, viewGroup, pair, str3, z4, t, new com.moloco.sdk.acm.db.eyd3OXAZgV(hISPj7KHQ7, 6));
            } else if (nativeAdListener == null) {
                return -1;
            } else {
                nativeAdListener.onAdFree();
                return -1;
            }
        } else if (nativeAdListener == null) {
            return -1;
        } else {
            nativeAdListener.onAdDisable();
            return -1;
        }
    }

    public final void loadAppOpenInOnPause(@NotNull Activity activity, @NotNull String str, @NotNull String str2, boolean z, boolean z2, int i, boolean z3, @NotNull List<Class<?>> list, @Nullable FullScreenLoadListener fullScreenLoadListener) {
        List<Class<?>> list2 = list;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str3 = str;
        C8255OooO0o0.OooOOO0(str, "adID");
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromAdIdModelMap");
        C8255OooO0o0.OooOOO0(list2, "preventActivityList");
        if (C6291HISPj7KHQ7.R7N8DF4OVS()) {
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0oO("ads_appopen onPause: start-------------------");
            StringBuilder sb = new StringBuilder("ads_appopen onPause: isAdFree -> ");
            sb.append(!z2);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0(sb.toString());
            StringBuilder sb2 = new StringBuilder("ads_appopen onPause: OpenAdUtils.getOpenAdEnableInOnResume -> ");
            boolean z4 = z;
            sb2.append(z);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0(sb2.toString());
            boolean BsUTWEAMAI = C6291HISPj7KHQ7.BsUTWEAMAI();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onPause: OpenAdUtils.getShowOpenAdAnyTime -> " + BsUTWEAMAI);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onPause: OpenAdUtils.getOpenAdPreventedActivity -> " + list2);
            boolean HISPj7KHQ7 = C6291HISPj7KHQ7.HISPj7KHQ7();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onPause: OpenAdUtils.getCanShowOpenAd -> " + HISPj7KHQ7);
            boolean Wja3o2vx62 = C6291HISPj7KHQ7.Wja3o2vx62();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onPause: OpenAdUtils.canShowOpenAdAfterAd -> " + Wja3o2vx62);
            boolean DxDJysLV5r = C6291HISPj7KHQ7.DxDJysLV5r();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onPause: OpenAdUtils.getPreventOpenAdForSystemDialogAndShare -> " + DxDJysLV5r);
            Class<?> cls = activity.getClass();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onPause: currentActivity -> " + cls);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0oO("ads_appopen onPause: end-------------------");
        } else {
            boolean z5 = z;
        }
        Wja3o2vx62.OooO0oo(activity, z2, z, true, new C6205DxDJysLV5r((List) list, activity, str, str2, i, z3, fullScreenLoadListener), fullScreenLoadListener);
    }

    public final void loadBannerAdsWithoutCaching(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @Nullable FrameLayout frameLayout, @NotNull Pair<String, String> pair, @Nullable BannerAdListener bannerAdListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str4, "adFrom");
        String str5 = str3;
        C8255OooO0o0.OooOOO0(str5, "bannerAdControl");
        Pair<String, String> pair2 = pair;
        C8255OooO0o0.OooOOO0(pair2, "adUnitId");
        Wja3o2vx62.OooO0oo(context, z3, z2, true, new C6216SJowARcXwM(context, str, str4, pair2, str5, z, frameLayout, z4, z5, bannerAdListener), bannerAdListener);
    }

    public final void loadCachedInterstitialAd(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, int i, boolean z3, @Nullable FullScreenLoadListener fullScreenLoadListener) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromInterstitialAdIdModelMap");
        C8255OooO0o0.OooOOO0(str3, "adID");
        Wja3o2vx62.OooO0oo(activity, z2, z, true, new C6209OooO0OO(i, 0, activity, fullScreenLoadListener, str, str2, str3, z3), fullScreenLoadListener);
    }

    public final void loadCachedRewardAd(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, int i, boolean z3, @Nullable FullScreenLoadListener fullScreenLoadListener) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromMap");
        C8255OooO0o0.OooOOO0(str3, "adID");
        Wja3o2vx62.OooO0oo(activity, z2, z, true, new C6209OooO0OO(i, 1, activity, fullScreenLoadListener, str, str2, str3, z3), fullScreenLoadListener);
    }

    public final void loadInlineBannerAdsInList(@NotNull Context context, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull String str3, @Nullable BannerAdListener bannerAdListener, @Nullable AdDataModel adDataModel, int i, @NotNull String str4, int i2, @Nullable CommonAdModelListener commonAdModelListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        String str5 = str2;
        C8255OooO0o0.OooOOO0(str5, "keyForAdIDFromBannerAdIdModelMap");
        String str6 = str3;
        C8255OooO0o0.OooOOO0(str6, "adID");
        String str7 = str4;
        C8255OooO0o0.OooOOO0(str7, "bannerAdControl");
        Wja3o2vx62.OooO0oo(context, z2, z, true, new C6219eyd3OXAZgV(context, str, str5, str6, str7, i, adDataModel, i2, commonAdModelListener, bannerAdListener), bannerAdListener);
    }

    public final void loadInterstitialAdExcludeCache(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, @Nullable FullScreenLoadListener fullScreenLoadListener) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        C8255OooO0o0.OooOOO0(str3, "adUnitId");
        FullScreenLoadListener fullScreenLoadListener2 = fullScreenLoadListener;
        Wja3o2vx62.OooO0oo(activity, z2, z, true, new C6215R7N8DF4OVS(activity, str, str2, str3, fullScreenLoadListener2, 0), fullScreenLoadListener2);
    }

    public final void loadNativeAdInList(@NotNull Context context, @NotNull String str, boolean z, boolean z2, @NotNull String str2, @Nullable AdDataModel adDataModel, int i, @NotNull String str3, @Nullable CommonAdModelListener commonAdModelListener, @Nullable NativeAdListener nativeAdListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str4, "adID");
        String str5 = str3;
        C8255OooO0o0.OooOOO0(str5, "keyForAdIDFromNativeAdIdModelMap");
        Wja3o2vx62.OooO0oo(context, z2, z, true, new C6207OooO00o(context, str, str5, str4, i, adDataModel, commonAdModelListener, nativeAdListener), nativeAdListener);
    }

    public final void preLoadCachedBanner(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, int i, boolean z3, @Nullable BannerAdListener bannerAdListener, @NotNull String str4, int i2) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromBannerAdIdModelMap");
        String str5 = str3;
        C8255OooO0o0.OooOOO0(str5, "adID");
        String str6 = str4;
        C8255OooO0o0.OooOOO0(str6, "bannerAdControl");
        Wja3o2vx62.OooO0oo(context, z2, z, true, new C6217Wja3o2vx62(context, str, str2, str6, str5, i2, i, z3, bannerAdListener), bannerAdListener);
    }

    public final void preLoadCachedNative(@NotNull Context context, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull String str3, boolean z3, int i, boolean z4, @Nullable NativeAdListener nativeAdListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromBannerAdIdModelMap");
        String str4 = str3;
        C8255OooO0o0.OooOOO0(str4, "adID");
        Wja3o2vx62.OooO0oo(context, z2, z, true, new C6204BsUTWEAMAI(context, str, str2, str4, z3, i, z4, nativeAdListener), nativeAdListener);
    }

    public final void preloadSingleNativeAllAd(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull Pair<String, String> pair, boolean z, boolean z2, boolean z3, boolean z4, @Nullable NativeAdListener nativeAdListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromNativeAdIdModelMap");
        C8255OooO0o0.OooOOO0(pair, "adUnitId");
        Wja3o2vx62.OooO0oo(context, z2, z, true, new C6210OooO0Oo(context, str, z3, str2, pair, z4, nativeAdListener), nativeAdListener);
    }

    public final void removeBannerRemoveAdItem(@Nullable AdDataModel adDataModel, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        C6272R7N8DF4OVS.cWbN6pumKk(adDataModel, str);
    }

    public final void removeNativeAdItem(@Nullable AdDataModel adDataModel, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromAdIdModelMap");
        com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.cWbN6pumKk(adDataModel, str);
    }

    public final void runtimeLoadBannerAdsWithLegacyClass(@NotNull Activity activity, @NotNull String str, @NotNull String str2, boolean z, boolean z2, boolean z3, @NotNull FrameLayout frameLayout, @NotNull String str3, @NotNull Pair<String, String> pair, boolean z4, boolean z5, @Nullable BannerAdListener bannerAdListener) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str4 = str;
        C8255OooO0o0.OooOOO0(str4, "actName");
        String str5 = str2;
        C8255OooO0o0.OooOOO0(str5, "bannerAdControl");
        FrameLayout frameLayout2 = frameLayout;
        C8255OooO0o0.OooOOO0(frameLayout2, "bannerAdFrameLayout");
        String str6 = str3;
        C8255OooO0o0.OooOOO0(str6, "keyForAdIDFromBannerAdIdModelMap");
        Pair<String, String> pair2 = pair;
        C8255OooO0o0.OooOOO0(pair2, "adIds");
        Wja3o2vx62.OooO0oo(activity, z3, z2, true, new C6218cWbN6pumKk(activity, str4, str5, z, z2, frameLayout2, str6, pair2, z4, z5, bannerAdListener), bannerAdListener);
    }

    @NotNull
    public final AdModuleController setAdExpireTimes(long j, long j2, long j3, long j4, long j5) {
        C6287DxDJysLV5r.OooO0O0(j, j2, j3, j4, j5);
        return this;
    }

    public final void setBannerAdAsNullObjectAndRemove(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "adFrom");
        C6270OooO00o.R7N8DF4OVS(str);
    }

    @NotNull
    public final AdModuleController setCanShowOpenAd(boolean z) {
        C6291HISPj7KHQ7.cWbN6pumKk(z);
        return this;
    }

    @NotNull
    public final AdModuleController setControlOnPreventOpenAdForSystemDialogAndShare(boolean z) {
        C6291HISPj7KHQ7.OooO00o(z);
        return this;
    }

    public final void setDataInListItem(@Nullable AdDataModel adDataModel, @Nullable AdDataModel adDataModel2) {
        BsUTWEAMAI.OooO00o(adDataModel, adDataModel2);
    }

    @NotNull
    public final AdModuleController setEvents(@NotNull Function7<? super String, ? super String, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> function7) {
        C8255OooO0o0.OooOOO0(function7, "eventCallback");
        C6287DxDJysLV5r.OooO0Oo(function7);
        return this;
    }

    @NotNull
    public final AdModuleController setEventsBundle(@NotNull Function6<? super String, ? super String, ? super Long, ? super String, ? super Integer, ? super String, Unit> function6) {
        C8255OooO0o0.OooOOO0(function6, "eventCallback");
        C6287DxDJysLV5r.OooO0OO(function6);
        return this;
    }

    @NotNull
    public final AdModuleController setFacebookEventCallback(@NotNull Function2<? super String, ? super Long, Unit> function2) {
        C8255OooO0o0.OooOOO0(function2, "eventCallback");
        C6287DxDJysLV5r.OooO0o0(function2);
        return this;
    }

    @NotNull
    public final AdModuleController setHltvEventCallback(@NotNull Function1<? super Long, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "eventCallback");
        C6287DxDJysLV5r.OooO0o(function1);
        return this;
    }

    @NotNull
    public final AdModuleController setIsProductionMode(boolean z) {
        C6287DxDJysLV5r.OooO0oO(z);
        return this;
    }

    public final void setNativeAdAsNullObjectAndRemove(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "adFrom");
        eyd3OXAZgV.cWbN6pumKk(str);
    }

    @NotNull
    public final AdModuleController setOpenAdEventCallback(@NotNull Function6<? super String, ? super String, ? super Context, ? super String, ? super String, ? super String, Unit> function6) {
        C8255OooO0o0.OooOOO0(function6, "eventCallback");
        C6291HISPj7KHQ7.OyIbF7L6XB(function6);
        return this;
    }

    @NotNull
    public final AdModuleController setWantToShowLogOfOpenAd(boolean z) {
        C6291HISPj7KHQ7.OooO0O0(z);
        String str = "appopen setWantToShowLogOfOpenAd: " + z;
        C8255OooO0o0.OooOOO0(str, "message");
        if (C6287DxDJysLV5r.OooO00o()) {
            Log.i("firebaseEvents", str);
        }
        return this;
    }

    public final void showAppOpenInResume(@NotNull Activity activity, @NotNull String str, boolean z, boolean z2, @NotNull String str2, @NotNull List<Class<?>> list, boolean z3, @Nullable FullScreenShowListener fullScreenShowListener) {
        List<Class<?>> list2 = list;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str3 = str;
        C8255OooO0o0.OooOOO0(str, "adID");
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromAdIdModelMap");
        C8255OooO0o0.OooOOO0(list2, "preventActivityList");
        if (C6291HISPj7KHQ7.R7N8DF4OVS()) {
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0oO("ads_appopen onResume: start-------------------");
            StringBuilder sb = new StringBuilder("ads_appopen onResume: isAdFree -> ");
            sb.append(!z2);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0(sb.toString());
            StringBuilder sb2 = new StringBuilder("ads_appopen onResume: OpenAdUtils.getOpenAdEnableInOnResume -> ");
            boolean z4 = z;
            sb2.append(z);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0(sb2.toString());
            boolean BsUTWEAMAI = C6291HISPj7KHQ7.BsUTWEAMAI();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onResume: OpenAdUtils.getShowOpenAdAnyTime -> " + BsUTWEAMAI);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onResume: OpenAdUtils.getOpenAdPreventedActivity -> " + list2);
            boolean HISPj7KHQ7 = C6291HISPj7KHQ7.HISPj7KHQ7();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onResume: OpenAdUtils.getCanShowOpenAd -> " + HISPj7KHQ7);
            boolean Wja3o2vx62 = C6291HISPj7KHQ7.Wja3o2vx62();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onResume: OpenAdUtils.canShowOpenAdAfterAd -> " + Wja3o2vx62);
            boolean DxDJysLV5r = C6291HISPj7KHQ7.DxDJysLV5r();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onResume: OpenAdUtils.getPreventOpenAdForSystemDialogAndShare -> " + DxDJysLV5r);
            Class<?> cls = activity.getClass();
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOoO0("ads_appopen onResume: currentActivity -> " + cls);
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0oO("ads_appopen onResume: end-------------------");
        } else {
            boolean z5 = z;
        }
        FullScreenShowListener fullScreenShowListener2 = fullScreenShowListener;
        Wja3o2vx62.OooO0oo(activity, z2, z, false, new C6206HISPj7KHQ7(list, activity, str2, str, z3, fullScreenShowListener2), fullScreenShowListener2);
    }

    public final int showBannerAds(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull FrameLayout frameLayout, boolean z3, boolean z4, int i, @Nullable BannerAdListener bannerAdListener) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        String str5 = str2;
        String str6 = str3;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromBannerAdIdModelMap");
        C8255OooO0o0.OooOOO0(str3, "bannerAdControl");
        C8255OooO0o0.OooOOO0(str4, "adIds");
        C8255OooO0o0.OooOOO0(frameLayout, "bannerAdFrameLayout");
        if (z) {
            if (!z2) {
                ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("banner");
                T t = null;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str2)) {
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
                            AdDataModel adDataModel = (AdDataModel) next;
                            if (adDataModel.getMBannerAdView() != null && !adDataModel.isBannerAndNativeInUse() && str3.equals(adDataModel.getBannerAdType())) {
                                t = next;
                                break;
                            }
                        }
                        t = (AdDataModel) t;
                    }
                }
                return C6272R7N8DF4OVS.SJowARcXwM(activity, str, str2, str3, str4, frameLayout, z3, z4, i, t, bannerAdListener);
            } else if (bannerAdListener == null) {
                return -1;
            } else {
                bannerAdListener.onAdFree();
                return -1;
            }
        } else if (bannerAdListener == null) {
            return -1;
        } else {
            bannerAdListener.onAdDisable();
            return -1;
        }
    }

    public final void showBannerAdsWithoutCaching(@NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable FrameLayout frameLayout, boolean z, boolean z2, boolean z3, boolean z4, @Nullable BannerAdListener bannerAdListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        C8255OooO0o0.OooOOO0(str3, "keyForAdIDFromBannerAdIdModelMap");
        Wja3o2vx62.OooO0oo(context, z4, z3, false, new C6208OooO0O0(context, str, str2, str3, frameLayout, z, z2, bannerAdListener), bannerAdListener);
    }

    public final void showInlineBannerAdsInList(@NotNull Context context, @Nullable AdDataModel adDataModel, boolean z, boolean z2, @NotNull FrameLayout frameLayout, @NotNull String str, boolean z3, int i, @Nullable BannerAdListener bannerAdListener) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(frameLayout, "bannerAdFrameLayout");
        String str2 = str;
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        Wja3o2vx62.OooO0oo(context, z2, z, false, new C6205DxDJysLV5r(context, adDataModel, z3, str2, frameLayout, i, bannerAdListener), bannerAdListener);
    }

    public final void showInterstitialAd(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, boolean z3, @NotNull FullScreenShowListener fullScreenShowListener) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromInterstitialAdIdModelMap");
        C8255OooO0o0.OooOOO0(str3, "adID");
        C8255OooO0o0.OooOOO0(fullScreenShowListener, "fullScreenShowListener");
        Wja3o2vx62.OooO0oo(activity, z2, z, false, new C6206HISPj7KHQ7(activity, str, str2, str3, z3, fullScreenShowListener, 2), fullScreenShowListener);
    }

    public final void showInterstitialAdExcludeCache(@NotNull Activity activity, @NotNull String str, @NotNull String str2, boolean z, boolean z2, boolean z3, @Nullable FullScreenShowListener fullScreenShowListener) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        FullScreenShowListener fullScreenShowListener2 = fullScreenShowListener;
        Wja3o2vx62.OooO0oo(activity, z2, z, false, new C6214OyIbF7L6XB(activity, str, str2, z3, fullScreenShowListener2), fullScreenShowListener2);
    }

    public final void showNativeAdInList(@NotNull Activity activity, @Nullable AdDataModel adDataModel, boolean z, boolean z2, boolean z3, boolean z4, @NotNull FrameLayout frameLayout, @NotNull ViewGroup viewGroup, @Nullable Pair<Integer, Integer> pair, @Nullable NativeAdListener nativeAdListener) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        FrameLayout frameLayout2 = frameLayout;
        C8255OooO0o0.OooOOO0(frameLayout2, "nativeAdFrameLayout");
        ViewGroup viewGroup2 = viewGroup;
        C8255OooO0o0.OooOOO0(viewGroup2, "customAdditionalAdView");
        Wja3o2vx62.OooO0oo(activity, z2, z, false, new C6208OooO0O0(activity, adDataModel, z4, z3, viewGroup2, (Pair) pair, frameLayout2, nativeAdListener), nativeAdListener);
    }

    public final void showRewardAd(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, boolean z3, @NotNull C6211OooO0o oooO0o) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromAdIdModelMap");
        C8255OooO0o0.OooOOO0(str3, "adID");
        C8255OooO0o0.OooOOO0(oooO0o, "adFinishListener");
        Wja3o2vx62.OooO0oo(activity, z2, z, false, new C6206HISPj7KHQ7(activity, str, str2, str3, z3, oooO0o, 1), oooO0o);
    }

    public final void showSingleNativeAllAd(@NotNull Context context, @NotNull String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, @NotNull FrameLayout frameLayout, @NotNull ViewGroup viewGroup, @Nullable Pair<Integer, Integer> pair, @NotNull String str2, @NotNull Pair<String, String> pair2, boolean z7, @Nullable NativeAdListener nativeAdListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        String str3 = str;
        C8255OooO0o0.OooOOO0(str3, "actName");
        FrameLayout frameLayout2 = frameLayout;
        C8255OooO0o0.OooOOO0(frameLayout2, "nativeAdFrameLayout");
        ViewGroup viewGroup2 = viewGroup;
        C8255OooO0o0.OooOOO0(viewGroup2, "customAdditionalAdView");
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str4, "keyForAdIDFromNativeAdIdModelMap");
        Pair<String, String> pair3 = pair2;
        C8255OooO0o0.OooOOO0(pair3, "adUnitId");
        Wja3o2vx62.OooO0oo(context, z2, z, true, new C6212OooO0o0(context, str3, z3, z4, z5, z6, frameLayout2, viewGroup2, pair, str4, pair3, z7, nativeAdListener), nativeAdListener);
    }
}
