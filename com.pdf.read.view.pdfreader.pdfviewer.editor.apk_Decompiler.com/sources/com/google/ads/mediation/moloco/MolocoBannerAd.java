package com.google.ads.mediation.moloco;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoBannerAd implements MediationBannerAd, AdLoad.Listener, BannerAdShowListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final AdSize adSize;
    @NotNull
    private final String adUnitId;
    @Nullable
    private MediationBannerAdCallback bannerAdCallback;
    /* access modifiers changed from: private */
    @NotNull
    public final String bidResponse;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback;
    /* access modifiers changed from: private */
    public Banner molocoAd;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        /* renamed from: newInstance-gIAlu-s  reason: not valid java name */
        public final Object m244newInstancegIAlus(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationBannerAdConfiguration, "mediationBannerAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
            Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            AdSize adSize = mediationBannerAdConfiguration.getAdSize();
            C8255OooO0o0.OooOO0o(adSize, "getAdSize(...)");
            String string = serverParameters.getString("ad_unit_id");
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(102, MolocoMediationAdapter.ERROR_MSG_MISSING_AD_UNIT, "com.google.ads.mediation.moloco");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String bidResponse = mediationBannerAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationBannerAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            return Result.m4391constructorimpl(new MolocoBannerAd(mediationAdLoadCallback, adSize, string, bidResponse, watermark, (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ MolocoBannerAd(MediationAdLoadCallback mediationAdLoadCallback2, AdSize adSize2, String str, String str2, String str3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(mediationAdLoadCallback2, adSize2, str, str2, str3);
    }

    @NotNull
    public View getView() {
        Banner banner = this.molocoAd;
        if (banner != null) {
            return banner;
        }
        C8255OooO0o0.Ooooo00("molocoAd");
        throw null;
    }

    public final void loadAd() {
        MolocoBannerAd$loadAd$createBannerCallback$1 molocoBannerAd$loadAd$createBannerCallback$1 = new MolocoBannerAd$loadAd$createBannerCallback$1(this);
        AdSize adSize2 = this.adSize;
        if (C8255OooO0o0.OooO0o(adSize2, AdSize.LEADERBOARD)) {
            Moloco.createBannerTablet(this.adUnitId, this.watermark, molocoBannerAd$loadAd$createBannerCallback$1);
        } else if (C8255OooO0o0.OooO0o(adSize2, AdSize.MEDIUM_RECTANGLE)) {
            Moloco.createMREC(this.adUnitId, this.watermark, molocoBannerAd$loadAd$createBannerCallback$1);
        } else {
            Moloco.createBanner(this.adUnitId, this.watermark, molocoBannerAd$loadAd$createBannerCallback$1);
        }
    }

    public void onAdClicked(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    public void onAdHidden(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    public void onAdLoadFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.mediationAdLoadCallback.onFailure(new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk"));
    }

    public void onAdLoadSuccess(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        this.bannerAdCallback = this.mediationAdLoadCallback.onSuccess(this);
    }

    public void onAdShowFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.mediationAdLoadCallback.onFailure(new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk"));
    }

    public void onAdShowSuccess(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
            mediationBannerAdCallback.reportAdImpression();
        }
    }

    private MolocoBannerAd(MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback2, AdSize adSize2, String str, String str2, String str3) {
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.adSize = adSize2;
        this.adUnitId = str;
        this.bidResponse = str2;
        this.watermark = str3;
    }
}
