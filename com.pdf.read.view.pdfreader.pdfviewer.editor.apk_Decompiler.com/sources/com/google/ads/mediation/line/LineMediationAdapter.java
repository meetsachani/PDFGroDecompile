package com.google.ads.mediation.line;

import android.content.Context;
import android.util.Log;
import com.google.ads.mediation.line.LineNativeAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import oOOO0O0O.o0OO.OooO00o;
import oOOO0O0O.o0OO.OooO0O0;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.C3964DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineMediationAdapter extends RtbAdapter {
    @NotNull
    public static final String ADAPTER_ERROR_DOMAIN = "com.google.ads.mediation.line";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final int ERROR_CODE_FAILED_TO_SHOW_FULLSCREEN = 105;
    public static final int ERROR_CODE_MINIMUM_NATIVE_INFO_NOT_RECEIVED = 106;
    public static final int ERROR_CODE_MISSING_APP_ID = 101;
    public static final int ERROR_CODE_MISSING_SLOT_ID = 102;
    public static final int ERROR_CODE_NULL_AD_LOADER = 107;
    @NotNull
    public static final String ERROR_MSG_AD_LOADING = "FiveAd SDK returned a load error with code %s.";
    @NotNull
    public static final String ERROR_MSG_AD_SHOWING = "FiveAd SDK could not show ad with error with code %s.";
    @NotNull
    public static final String ERROR_MSG_FAILED_TO_SHOW_FULLSCREEN = "Failed to show the ad in fullscreen.";
    @NotNull
    public static final String ERROR_MSG_MINIMUM_NATIVE_INFO_NOT_RECEIVED = "Complete required data for Native ads was not received. Skipping Ad.";
    @NotNull
    public static final String ERROR_MSG_MISSING_APP_ID = "Missing or invalid Application ID configured for this ad source instance in the AdMob or Ad Manager UI.";
    @NotNull
    public static final String ERROR_MSG_MISSING_SLOT_ID = "Missing or invalid Slot ID configured for this ad source instance in the AdMob or Ad Manager UI.";
    @NotNull
    public static final String ERROR_MSG_NULL_AD_LOADER = "Null AdLoader from Five Ad SDK.";
    @NotNull
    public static final String KEY_APP_ID = "application_id";
    @NotNull
    public static final String KEY_SLOT_ID = "slot_id";
    @NotNull
    public static final String SDK_ERROR_DOMAIN = "com.five_corp.ad";
    @Nullable
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(LineMediationAdapter.class).getSimpleName();
    /* access modifiers changed from: private */
    @Nullable
    public static String adapterVersionDelegate;
    @NotNull
    private static String initAppId = "";
    /* access modifiers changed from: private */
    public static boolean isTestMode;
    private LineBannerAd bannerAd;
    private LineInterstitialAd interstitialAd;
    private LineNativeAd nativeAd;
    private LineRewardedAd rewardedAd;

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ void getAdapterVersionDelegate$annotations() {
        }

        @Nullable
        public final String getAdapterVersionDelegate() {
            return LineMediationAdapter.adapterVersionDelegate;
        }

        public final boolean isTestMode$line_release() {
            return LineMediationAdapter.isTestMode;
        }

        public final void setAdapterVersionDelegate(@Nullable String str) {
            LineMediationAdapter.adapterVersionDelegate = str;
        }

        public final void setTestMode(boolean z) {
            LineMediationAdapter.Companion.setTestMode$line_release(z);
        }

        public final void setTestMode$line_release(boolean z) {
            LineMediationAdapter.isTestMode = z;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public void collectSignals(@NotNull RtbSignalData rtbSignalData, @NotNull SignalCallbacks signalCallbacks) {
        C8255OooO0o0.OooOOO0(rtbSignalData, "signalData");
        C8255OooO0o0.OooOOO0(signalCallbacks, "signalCallbacks");
        List<MediationConfiguration> configurations = rtbSignalData.getConfigurations();
        C8255OooO0o0.OooOO0o(configurations, "getConfigurations(...)");
        ArrayList arrayList = new ArrayList();
        for (MediationConfiguration serverParameters : configurations) {
            String string = serverParameters.getServerParameters().getString(KEY_SLOT_ID);
            if (string == null || string.length() == 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty() || ((CharSequence) OooOO0.o00000oO(arrayList)).length() == 0) {
            signalCallbacks.onFailure(new AdError(102, ERROR_MSG_MISSING_SLOT_ID, "com.google.ads.mediation.line"));
        } else if (initAppId.length() == 0) {
            signalCallbacks.onFailure(new AdError(101, ERROR_MSG_MISSING_APP_ID, "com.google.ads.mediation.line"));
        } else {
            BsUTWEAMAI HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(rtbSignalData.getContext(), LineInitializer.INSTANCE.getFiveAdConfig(initAppId), false);
            if (HISPj7KHQ7 == null) {
                signalCallbacks.onFailure(new AdError(107, ERROR_MSG_NULL_AD_LOADER, SDK_ERROR_DOMAIN));
                return;
            }
            LineMediationAdapter$collectSignals$1 lineMediationAdapter$collectSignals$1 = new LineMediationAdapter$collectSignals$1(signalCallbacks);
            eyd3OXAZgV HISPj7KHQ72 = HISPj7KHQ7.BsUTWEAMAI.HISPj7KHQ7((String) OooOO0.o00000oO(arrayList));
            HISPj7KHQ7.OooO00o.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            C3964DxDJysLV5r dxDJysLV5r = new C3964DxDJysLV5r(HISPj7KHQ7, lineMediationAdapter$collectSignals$1);
            C3964DxDJysLV5r dxDJysLV5r2 = new C3964DxDJysLV5r(HISPj7KHQ7, lineMediationAdapter$collectSignals$1);
            OooO0O0 oooO0O0 = HISPj7KHQ7.cWbN6pumKk;
            oooO0O0.BsUTWEAMAI.post(new OooO00o(oooO0O0, dxDJysLV5r2, HISPj7KHQ72, dxDJysLV5r, currentTimeMillis, 1000));
        }
    }

    @NotNull
    public VersionInfo getSDKVersionInfo() {
        Collection collection;
        String sdkVersion = LineSdkWrapper.INSTANCE.getDelegate$line_release().getSdkVersion();
        List<String> split = new Regex("\\.").split(sdkVersion, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        collection = OooOO0.o0000o(split, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        collection = EmptyList.INSTANCE;
        String[] strArr = (String[]) collection.toArray(new String[0]);
        if (strArr.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]), Integer.parseInt(strArr[2]));
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", Arrays.copyOf(new Object[]{sdkVersion}, 1)));
        return new VersionInfo(0, 0, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = getVersionInfo(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.ads.VersionInfo getVersionInfo() {
        /*
            r1 = this;
            java.lang.String r0 = adapterVersionDelegate
            if (r0 == 0) goto L_0x000a
            com.google.android.gms.ads.VersionInfo r0 = r1.getVersionInfo(r0)
            if (r0 != 0) goto L_0x0010
        L_0x000a:
            java.lang.String r0 = "2.9.20250718.0"
            com.google.android.gms.ads.VersionInfo r0 = r1.getVersionInfo(r0)
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.mediation.line.LineMediationAdapter.getVersionInfo():com.google.android.gms.ads.VersionInfo");
    }

    public void initialize(@NotNull Context context, @NotNull InitializationCompleteCallback initializationCompleteCallback, @NotNull List<? extends MediationConfiguration> list) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(initializationCompleteCallback, "initializationCompleteCallback");
        C8255OooO0o0.OooOOO0(list, "mediationConfigurations");
        ArrayList arrayList = new ArrayList();
        for (MediationConfiguration serverParameters : list) {
            String string = serverParameters.getServerParameters().getString(KEY_APP_ID);
            if (string == null || string.length() == 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            initializationCompleteCallback.onInitializationFailed(ERROR_MSG_MISSING_APP_ID);
            return;
        }
        initAppId = (String) OooOO0.o00000oO(arrayList);
        if (arrayList.size() > 1) {
            String str = initAppId;
            Log.w(TAG, "Multiple application_id entries found: " + arrayList + ". Using '" + str + "' to initialize the Line SDK");
        }
        try {
            LineInitializer.INSTANCE.initialize(context, initAppId);
            initializationCompleteCallback.onInitializationSucceeded();
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            if (message != null) {
                initializationCompleteCallback.onInitializationFailed(message);
            }
        }
    }

    public void loadBannerAd(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationBannerAdConfiguration, "mediationBannerAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = LineBannerAd.Companion.m239newInstancegIAlus(mediationBannerAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            LineBannerAd lineBannerAd = (LineBannerAd) r2;
            this.bannerAd = lineBannerAd;
            if (lineBannerAd != null) {
                lineBannerAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("bannerAd");
                throw null;
            }
        }
    }

    public void loadInterstitialAd(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationInterstitialAdConfiguration, "mediationInterstitialAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = LineInterstitialAd.Companion.m240newInstancegIAlus(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            LineInterstitialAd lineInterstitialAd = (LineInterstitialAd) r2;
            this.interstitialAd = lineInterstitialAd;
            if (lineInterstitialAd != null) {
                lineInterstitialAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("interstitialAd");
                throw null;
            }
        }
    }

    public void loadNativeAdMapper(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationNativeAdConfiguration, "mediationNativeAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r8 = LineNativeAd.Companion.m241newInstance0E7RQCE$default(LineNativeAd.Companion, mediationNativeAdConfiguration, mediationAdLoadCallback, (C9869SJowARcXwM) null, 4, (Object) null);
        if (Result.m4398isSuccessimpl(r8)) {
            LineNativeAd lineNativeAd = (LineNativeAd) r8;
            this.nativeAd = lineNativeAd;
            if (lineNativeAd != null) {
                lineNativeAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("nativeAd");
                throw null;
            }
        }
    }

    public void loadRewardedAd(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationRewardedAdConfiguration, "mediationRewardedAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = LineRewardedAd.Companion.m243newInstancegIAlus(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            LineRewardedAd lineRewardedAd = (LineRewardedAd) r2;
            this.rewardedAd = lineRewardedAd;
            if (lineRewardedAd != null) {
                lineRewardedAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("rewardedAd");
                throw null;
            }
        }
    }

    public void loadRtbBannerAd(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationBannerAdConfiguration, "adConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = LineBannerAd.Companion.m239newInstancegIAlus(mediationBannerAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            LineBannerAd lineBannerAd = (LineBannerAd) r2;
            this.bannerAd = lineBannerAd;
            if (lineBannerAd != null) {
                lineBannerAd.loadRtbAd();
            } else {
                C8255OooO0o0.Ooooo00("bannerAd");
                throw null;
            }
        }
    }

    public void loadRtbInterstitialAd(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationInterstitialAdConfiguration, "adConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = LineInterstitialAd.Companion.m240newInstancegIAlus(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            LineInterstitialAd lineInterstitialAd = (LineInterstitialAd) r2;
            this.interstitialAd = lineInterstitialAd;
            if (lineInterstitialAd != null) {
                lineInterstitialAd.loadRtbAd();
            } else {
                C8255OooO0o0.Ooooo00("interstitialAd");
                throw null;
            }
        }
    }

    public void loadRtbNativeAdMapper(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationNativeAdConfiguration, "adConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r8 = LineNativeAd.Companion.m241newInstance0E7RQCE$default(LineNativeAd.Companion, mediationNativeAdConfiguration, mediationAdLoadCallback, (C9869SJowARcXwM) null, 4, (Object) null);
        if (Result.m4398isSuccessimpl(r8)) {
            LineNativeAd lineNativeAd = (LineNativeAd) r8;
            this.nativeAd = lineNativeAd;
            if (lineNativeAd != null) {
                lineNativeAd.loadRtbAd();
            } else {
                C8255OooO0o0.Ooooo00("nativeAd");
                throw null;
            }
        }
    }

    public void loadRtbRewardedAd(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationRewardedAdConfiguration, "adConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = LineRewardedAd.Companion.m243newInstancegIAlus(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            LineRewardedAd lineRewardedAd = (LineRewardedAd) r2;
            this.rewardedAd = lineRewardedAd;
            if (lineRewardedAd != null) {
                lineRewardedAd.loadRtbAd();
            } else {
                C8255OooO0o0.Ooooo00("rewardedAd");
                throw null;
            }
        }
    }

    private final VersionInfo getVersionInfo(String str) {
        Collection collection;
        List<String> split = new Regex("\\.").split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        collection = OooOO0.o0000o(split, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        collection = EmptyList.INSTANCE;
        String[] strArr = (String[]) collection.toArray(new String[0]);
        if (strArr.length >= 4) {
            return new VersionInfo(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]), Integer.parseInt(strArr[3]) + (Integer.parseInt(strArr[2]) * 100));
        }
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", Arrays.copyOf(new Object[]{str}, 1)));
        return new VersionInfo(0, 0, 0);
    }
}
