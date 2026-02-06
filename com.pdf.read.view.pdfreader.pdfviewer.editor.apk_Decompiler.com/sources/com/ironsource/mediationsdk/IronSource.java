package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.ne;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public abstract class IronSource {

    @Deprecated
    public enum AD_UNIT {
        REWARDED_VIDEO(ne.E0),
        INTERSTITIAL("interstitial"),
        BANNER("banner"),
        NATIVE_AD("nativeAd");
        
        private String a;

        private AD_UNIT(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    @Deprecated
    public static void addImpressionDataListener(@NotNull ImpressionDataListener impressionDataListener) {
        p.j().b(impressionDataListener);
    }

    @Deprecated
    public static void clearRewardedVideoServerParameters() {
        p.j().clearRewardedVideoServerParameters();
    }

    @Deprecated
    public static IronSourceBannerLayout createBanner(Activity activity, ISBannerSize iSBannerSize) {
        return p.j().b(activity, iSBannerSize);
    }

    public static ISDemandOnlyBannerLayout createBannerForDemandOnly(Activity activity, ISBannerSize iSBannerSize) {
        return p.j().a(activity, iSBannerSize);
    }

    @Deprecated
    public static void destroyBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        p.j().a(ironSourceBannerLayout);
    }

    public static void destroyISDemandOnlyBanner(String str) {
        p.j().c(str);
    }

    @Deprecated
    public static String getAdvertiserId(Context context) {
        return p.j().getAdvertiserId(context);
    }

    public static synchronized String getISDemandOnlyBiddingData(Context context) {
        String a;
        synchronized (IronSource.class) {
            a = p.j().a(context);
        }
        return a;
    }

    @Deprecated
    public static InterstitialPlacement getInterstitialPlacementInfo(String str) {
        return p.j().getInterstitialPlacementInfo(str);
    }

    @Deprecated
    public static Placement getRewardedVideoPlacementInfo(String str) {
        return p.j().getRewardedVideoPlacementInfo(str);
    }

    @Deprecated
    public static void init(Context context, String str) {
        init(context, str, (AD_UNIT[]) null);
    }

    @Deprecated
    public static void initISDemandOnly(@NotNull Context context, String str, AD_UNIT... ad_unitArr) {
        p.j().a(context, str, ad_unitArr);
    }

    @Deprecated
    public static boolean isBannerPlacementCapped(String str) {
        return p.j().m(str);
    }

    public static boolean isISDemandOnlyInterstitialReady(String str) {
        return p.j().e(str);
    }

    public static boolean isISDemandOnlyRewardedVideoAvailable(String str) {
        return p.j().f(str);
    }

    @Deprecated
    public static boolean isInterstitialPlacementCapped(String str) {
        return p.j().n(str);
    }

    @Deprecated
    public static boolean isInterstitialReady() {
        return p.j().D();
    }

    @Deprecated
    public static boolean isRewardedVideoAvailable() {
        return p.j().I();
    }

    @Deprecated
    public static boolean isRewardedVideoPlacementCapped(String str) {
        return p.j().o(str);
    }

    @Deprecated
    public static void launchTestSuite(@NotNull Context context) {
        IronLog.API.info("");
        p.j().b(context);
    }

    @Deprecated
    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout) {
        p.j().b(ironSourceBannerLayout);
    }

    public static void loadISDemandOnlyBanner(@NotNull Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        p.j().a(activity, iSDemandOnlyBannerLayout, str);
    }

    public static void loadISDemandOnlyBannerWithAdm(@NotNull Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        p.j().a(activity, iSDemandOnlyBannerLayout, str, str2);
    }

    public static void loadISDemandOnlyInterstitial(@NotNull Activity activity, String str) {
        p.j().a(activity, str);
    }

    @Deprecated
    public static void loadISDemandOnlyInterstitialWithAdm(@NotNull Activity activity, String str, String str2) {
        p.j().b(activity, str, str2);
    }

    public static void loadISDemandOnlyRewardedVideo(@NotNull Activity activity, String str) {
        p.j().b(activity, str);
    }

    @Deprecated
    public static void loadISDemandOnlyRewardedVideoWithAdm(@NotNull Activity activity, String str, String str2) {
        p.j().a(activity, str, str2);
    }

    @Deprecated
    public static void loadInterstitial() {
        p.j().N();
    }

    @Deprecated
    public static void loadRewardedVideo() {
        p.j().O();
    }

    @Deprecated
    public static void onPause(Activity activity) {
        p.j().a(activity);
    }

    @Deprecated
    public static void onResume(Activity activity) {
        p.j().b(activity);
    }

    @Deprecated
    public static void removeImpressionDataListener(@NotNull ImpressionDataListener impressionDataListener) {
        p.j().a(impressionDataListener);
    }

    @Deprecated
    public static void removeInterstitialListener() {
        p.j().removeInterstitialListener();
    }

    @Deprecated
    public static void removeRewardedVideoListener() {
        p.j().removeRewardedVideoListener();
    }

    public static void setAdRevenueData(@NotNull String str, @NotNull JSONObject jSONObject) {
        p.j().a(str, jSONObject);
    }

    @Deprecated
    public static void setAdaptersDebug(boolean z) {
        p.j().setAdaptersDebug(z);
    }

    @Deprecated
    public static void setConsent(boolean z) {
        IronLog ironLog = IronLog.API;
        ironLog.info("consent = " + z);
        p.j().a(z);
    }

    @Deprecated
    public static boolean setDynamicUserId(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.info("dynamicUserId: " + str);
        return p.j().setDynamicUserId(str);
    }

    public static void setISDemandOnlyInterstitialListener(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        p.j().a(iSDemandOnlyInterstitialListener);
    }

    public static void setISDemandOnlyRewardedVideoListener(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        p.j().a(iSDemandOnlyRewardedVideoListener);
    }

    @Deprecated
    public static void setLevelPlayInterstitialListener(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        p.j().a(levelPlayInterstitialListener);
    }

    @Deprecated
    public static void setLevelPlayRewardedVideoListener(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        p.j().a(levelPlayRewardedVideoListener);
    }

    @Deprecated
    public static void setLevelPlayRewardedVideoManualListener(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        p.j().a(levelPlayRewardedVideoManualListener);
    }

    @Deprecated
    public static void setLogListener(LogListener logListener) {
        p.j().a(logListener);
    }

    public static void setMediationType(String str) {
        p.j().setMediationType(str);
    }

    @Deprecated
    public static void setMetaData(String str, String str2) {
        IronLog ironLog = IronLog.API;
        ironLog.info("key = " + str + ", value = " + str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        p.j().a(str, (List<String>) arrayList);
    }

    @Deprecated
    public static void setNetworkData(@NotNull String str, @NotNull JSONObject jSONObject) {
        IronLog ironLog = IronLog.API;
        ironLog.info("networkKey = " + str + ", networkData = " + jSONObject);
        p.j().b(str, jSONObject);
    }

    @Deprecated
    public static void setRewardedVideoServerParameters(Map<String, String> map) {
        p.j().setRewardedVideoServerParameters(map);
    }

    @Deprecated
    public static void setSegment(IronSourceSegment ironSourceSegment) {
        IronLog.API.info("");
        p.j().a(ironSourceSegment);
    }

    @Deprecated
    public static void setSegmentListener(SegmentListener segmentListener) {
        p.j().a(segmentListener);
    }

    @Deprecated
    public static void setUserId(String str) {
        p.j().p(str);
    }

    @Deprecated
    public static void setWaterfallConfiguration(@NotNull WaterfallConfiguration waterfallConfiguration, @NotNull AD_UNIT ad_unit) {
        p.j().a(ad_unit, waterfallConfiguration);
    }

    @Deprecated
    public static void shouldTrackNetworkState(Context context, boolean z) {
        p.j().shouldTrackNetworkState(context, z);
    }

    public static void showISDemandOnlyInterstitial(String str) {
        p.j().b(str);
    }

    public static void showISDemandOnlyRewardedVideo(String str) {
        p.j().a(str);
    }

    @Deprecated
    public static void showInterstitial() {
        p.j().c((Activity) null);
    }

    @Deprecated
    public static void showRewardedVideo() {
        p.j().d((Activity) null);
    }

    @Deprecated
    public static void init(Context context, String str, InitializationListener initializationListener) {
        init(context, str, initializationListener, (AD_UNIT[]) null);
    }

    @Deprecated
    public static void loadBanner(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        p.j().a(ironSourceBannerLayout, str);
    }

    @Deprecated
    public static void setMetaData(String str, List<String> list) {
        IronLog ironLog = IronLog.API;
        ironLog.info("key = " + str + ", values = " + list);
        p.j().a(str, list);
    }

    @Deprecated
    public static void showInterstitial(@NotNull Activity activity) {
        p.j().c(activity);
    }

    @Deprecated
    public static void showRewardedVideo(@NotNull Activity activity) {
        p.j().d(activity);
    }

    @Deprecated
    public static void init(Context context, String str, InitializationListener initializationListener, AD_UNIT... ad_unitArr) {
        p.j().a(context, str, false, initializationListener, ad_unitArr);
    }

    @Deprecated
    public static void showInterstitial(@NotNull Activity activity, String str) {
        p.j().c(activity, str);
    }

    @Deprecated
    public static void showRewardedVideo(@NotNull Activity activity, String str) {
        p.j().f(activity, str);
    }

    @Deprecated
    public static void init(Context context, String str, AD_UNIT... ad_unitArr) {
        p.j().a(context, str, false, (InitializationListener) null, ad_unitArr);
    }

    @Deprecated
    public static void showInterstitial(String str) {
        p.j().c((Activity) null, str);
    }

    @Deprecated
    public static void showRewardedVideo(String str) {
        p.j().f((Activity) null, str);
    }
}
