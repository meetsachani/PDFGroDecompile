package com.google.ads.mediation.moloco;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoRewardedAd implements MediationRewardedAd, AdLoad.Listener, RewardedInterstitialAdShowListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final String adUnitId;
    @NotNull
    private final String bidResponse;
    @NotNull
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback;
    private RewardedInterstitialAd molocoAd;
    @Nullable
    private MediationRewardedAdCallback rewardedAdCallback;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        /* renamed from: newInstance-gIAlu-s  reason: not valid java name */
        public final Object m247newInstancegIAlus(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationRewardedAdConfiguration, "mediationRewardedAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
            Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            String string = serverParameters.getString("ad_unit_id");
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(102, MolocoMediationAdapter.ERROR_MSG_MISSING_AD_UNIT, "com.google.ads.mediation.moloco");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String bidResponse = mediationRewardedAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationRewardedAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            return Result.m4391constructorimpl(new MolocoRewardedAd(mediationAdLoadCallback, string, bidResponse, watermark, (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ MolocoRewardedAd(MediationAdLoadCallback mediationAdLoadCallback2, String str, String str2, String str3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(mediationAdLoadCallback2, str, str2, str3);
    }

    /* access modifiers changed from: private */
    public static final Unit loadAd$lambda$0(MolocoRewardedAd molocoRewardedAd, RewardedInterstitialAd rewardedInterstitialAd, MolocoAdError.AdCreateError adCreateError) {
        if (adCreateError != null) {
            molocoRewardedAd.mediationAdLoadCallback.onFailure(new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk"));
            return Unit.INSTANCE;
        } else if (rewardedInterstitialAd == null) {
            molocoRewardedAd.mediationAdLoadCallback.onFailure(new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, "com.google.ads.mediation.moloco"));
            return Unit.INSTANCE;
        } else {
            molocoRewardedAd.molocoAd = rewardedInterstitialAd;
            rewardedInterstitialAd.load(molocoRewardedAd.bidResponse, molocoRewardedAd);
            return Unit.INSTANCE;
        }
    }

    public final void loadAd() {
        Moloco.createRewardedInterstitial(this.adUnitId, this.watermark, new C4056HISPj7KHQ7(this, 2));
    }

    public void onAdClicked(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.reportAdClicked();
        }
    }

    public void onAdHidden(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdClosed();
        }
    }

    public void onAdLoadFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.mediationAdLoadCallback.onFailure(new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk"));
    }

    public void onAdLoadSuccess(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        this.rewardedAdCallback = this.mediationAdLoadCallback.onSuccess(this);
    }

    public void onAdShowFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        AdError adError = new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }

    public void onAdShowSuccess(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdOpened();
            mediationRewardedAdCallback.reportAdImpression();
        }
    }

    public void onRewardedVideoCompleted(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onVideoComplete();
        }
    }

    public void onRewardedVideoStarted(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onVideoStart();
        }
    }

    public void onUserRewarded(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationRewardedAdCallback mediationRewardedAdCallback = this.rewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onUserEarnedReward();
        }
    }

    public void showAd(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        RewardedInterstitialAd rewardedInterstitialAd = this.molocoAd;
        if (rewardedInterstitialAd != null) {
            rewardedInterstitialAd.show(this);
        } else {
            C8255OooO0o0.Ooooo00("molocoAd");
            throw null;
        }
    }

    private MolocoRewardedAd(MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback2, String str, String str2, String str3) {
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.adUnitId = str;
        this.bidResponse = str2;
        this.watermark = str3;
    }
}
