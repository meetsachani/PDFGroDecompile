package com.google.ads.mediation.moloco;

import android.content.Context;
import android.util.Log;
import com.facebook.login.BsUTWEAMAI;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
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
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import oOOO0O0O.o0OOOo0o.C4057Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoMediationAdapter extends RtbAdapter {
    @NotNull
    public static final String ADAPTER_ERROR_DOMAIN = "com.google.ads.mediation.moloco";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final int ERROR_CODE_AD_IS_NULL = 103;
    public static final int ERROR_CODE_MISSING_AD_UNIT = 102;
    public static final int ERROR_CODE_MISSING_APP_KEY = 101;
    @NotNull
    public static final String ERROR_MSG_AD_IS_NULL = "Moloco ad object returned was null.";
    @NotNull
    public static final String ERROR_MSG_MISSING_AD_UNIT = "Missing or invalid Ad Unit configured for this ad source instance in the AdMob or Ad Manager UI.";
    @NotNull
    public static final String ERROR_MSG_MISSING_APP_KEY = "Missing or invalid App Key configured for this ad source instance in the AdMob or Ad Manager UI.";
    @NotNull
    public static final String KEY_AD_UNIT_ID = "ad_unit_id";
    @NotNull
    public static final String KEY_APP_KEY = "app_key";
    @NotNull
    public static final String MEDIATION_PLATFORM_NAME = "AdMob";
    @NotNull
    public static final String SDK_ERROR_DOMAIN = "com.moloco.sdk";
    @Nullable
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(MolocoMediationAdapter.class).getSimpleName();
    private MolocoBannerAd bannerAd;
    private MolocoInterstitialAd interstitialAd;
    private MolocoNativeAd nativeAd;
    private MolocoRewardedAd rewardedAd;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static final void collectSignals$lambda$3(SignalCallbacks signalCallbacks, String str, MolocoAdError.ErrorType errorType) {
        C8255OooO0o0.OooOOO0(str, "bidToken");
        if (errorType != null) {
            signalCallbacks.onFailure(new AdError(errorType.getErrorCode(), errorType.getDescription(), "com.moloco.sdk"));
        } else {
            signalCallbacks.onSuccess(str);
        }
    }

    private final void configurePrivacy() {
        boolean z = true;
        if (!(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment() == 1 || MobileAds.getRequestConfiguration().getTagForUnderAgeOfConsent() == 1)) {
            z = false;
        }
        MolocoAdapterUtils.setMolocoIsAgeRestricted(z);
    }

    /* access modifiers changed from: private */
    public static final void initialize$lambda$2(MolocoMediationAdapter molocoMediationAdapter, InitializationCompleteCallback initializationCompleteCallback, MolocoInitStatus molocoInitStatus) {
        C8255OooO0o0.OooOOO0(molocoInitStatus, "status");
        if (molocoInitStatus.getInitialization() == Initialization.SUCCESS) {
            molocoMediationAdapter.configurePrivacy();
            initializationCompleteCallback.onInitializationSucceeded();
            return;
        }
        String description = molocoInitStatus.getDescription();
        initializationCompleteCallback.onInitializationFailed("Moloco SDK failed to initialize: " + description + ".");
    }

    public void collectSignals(@NotNull RtbSignalData rtbSignalData, @NotNull SignalCallbacks signalCallbacks) {
        C8255OooO0o0.OooOOO0(rtbSignalData, "signalData");
        C8255OooO0o0.OooOOO0(signalCallbacks, "callback");
        Context context = rtbSignalData.getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        Moloco.getBidToken(context, new C4057Wja3o2vx62(signalCallbacks));
    }

    @NotNull
    public VersionInfo getSDKVersionInfo() {
        return new VersionInfo(3, 12, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0071  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.ads.VersionInfo getVersionInfo() {
        /*
            r6 = this;
            java.lang.String r0 = com.google.ads.mediation.moloco.MolocoAdapterUtils.getAdapterVersion()
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r2 = "\\."
            r1.<init>((java.lang.String) r2)
            r2 = 0
            java.util.List r1 = r1.split(r0, r2)
            boolean r3 = r1.isEmpty()
            r4 = 1
            if (r3 != 0) goto L_0x003e
            int r3 = r1.size()
            java.util.ListIterator r3 = r1.listIterator(r3)
        L_0x001f:
            boolean r5 = r3.hasPrevious()
            if (r5 == 0) goto L_0x003e
            java.lang.Object r5 = r3.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0032
            goto L_0x001f
        L_0x0032:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            int r3 = r3.nextIndex()
            int r3 = r3 + r4
            java.util.List r1 = oOOO0O0O.oO0oO0.OooOO0.o0000o(r1, r3)
            goto L_0x0040
        L_0x003e:
            kotlin.collections.EmptyList r1 = kotlin.collections.EmptyList.INSTANCE
        L_0x0040:
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r1 = r1.toArray(r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            int r3 = r1.length
            r5 = 4
            if (r3 < r5) goto L_0x0071
            r0 = r1[r2]
            int r0 = java.lang.Integer.parseInt(r0)
            r2 = r1[r4]
            int r2 = java.lang.Integer.parseInt(r2)
            r3 = 2
            r3 = r1[r3]
            int r3 = java.lang.Integer.parseInt(r3)
            int r3 = r3 * 100
            r4 = 3
            r1 = r1[r4]
            int r1 = java.lang.Integer.parseInt(r1)
            int r1 = r1 + r3
            com.google.android.gms.ads.VersionInfo r3 = new com.google.android.gms.ads.VersionInfo
            r3.<init>(r0, r2, r1)
            return r3
        L_0x0071:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r1 = "Unexpected adapter version format: %s. Returning 0.0.0 for adapter version."
            java.lang.String r0 = java.lang.String.format(r1, r0)
            java.lang.String r1 = TAG
            android.util.Log.w(r1, r0)
            com.google.android.gms.ads.VersionInfo r0 = new com.google.android.gms.ads.VersionInfo
            r0.<init>(r2, r2, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.mediation.moloco.MolocoMediationAdapter.getVersionInfo():com.google.android.gms.ads.VersionInfo");
    }

    public void initialize(@NotNull Context context, @NotNull InitializationCompleteCallback initializationCompleteCallback, @NotNull List<? extends MediationConfiguration> list) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(initializationCompleteCallback, "initializationCompleteCallback");
        C8255OooO0o0.OooOOO0(list, "mediationConfigurations");
        ArrayList arrayList = new ArrayList();
        for (MediationConfiguration serverParameters : list) {
            String string = serverParameters.getServerParameters().getString("app_key");
            if (string == null || string.length() == 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            initializationCompleteCallback.onInitializationFailed(ERROR_MSG_MISSING_APP_KEY);
            return;
        }
        String str = (String) arrayList.get(0);
        if (arrayList.size() > 1) {
            Log.w(TAG, "Multiple app_key entries found: " + arrayList + ". Using '" + str + "' to initialize the Moloco SDK");
        }
        Moloco.initialize(new MolocoInitParams(context, str, new MediationInfo(MEDIATION_PLATFORM_NAME)), new BsUTWEAMAI(19, this, initializationCompleteCallback));
    }

    public void loadRtbBannerAd(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationBannerAdConfiguration, "mediationBannerAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = MolocoBannerAd.Companion.m244newInstancegIAlus(mediationBannerAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            MolocoBannerAd molocoBannerAd = (MolocoBannerAd) r2;
            this.bannerAd = molocoBannerAd;
            if (molocoBannerAd != null) {
                molocoBannerAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("bannerAd");
                throw null;
            }
        }
    }

    public void loadRtbInterstitialAd(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationInterstitialAdConfiguration, "mediationInterstitialAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = MolocoInterstitialAd.Companion.m245newInstancegIAlus(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            MolocoInterstitialAd molocoInterstitialAd = (MolocoInterstitialAd) r2;
            this.interstitialAd = molocoInterstitialAd;
            if (molocoInterstitialAd != null) {
                molocoInterstitialAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("interstitialAd");
                throw null;
            }
        }
    }

    public void loadRtbNativeAdMapper(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationNativeAdConfiguration, "mediationNativeAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = MolocoNativeAd.Companion.m246newInstancegIAlus(mediationNativeAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            MolocoNativeAd molocoNativeAd = (MolocoNativeAd) r2;
            this.nativeAd = molocoNativeAd;
            if (molocoNativeAd != null) {
                molocoNativeAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("nativeAd");
                throw null;
            }
        }
    }

    public void loadRtbRewardedAd(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        C8255OooO0o0.OooOOO0(mediationRewardedAdConfiguration, "mediationRewardedAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "callback");
        Object r2 = MolocoRewardedAd.Companion.m247newInstancegIAlus(mediationRewardedAdConfiguration, mediationAdLoadCallback);
        if (Result.m4398isSuccessimpl(r2)) {
            MolocoRewardedAd molocoRewardedAd = (MolocoRewardedAd) r2;
            this.rewardedAd = molocoRewardedAd;
            if (molocoRewardedAd != null) {
                molocoRewardedAd.loadAd();
            } else {
                C8255OooO0o0.Ooooo00("rewardedAd");
                throw null;
            }
        }
    }
}
