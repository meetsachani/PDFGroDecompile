package com.google.ads.mediation.moloco;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoInterstitialAd implements MediationInterstitialAd, AdLoad.Listener, InterstitialAdShowListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final String adUnitId;
    @NotNull
    private final String bidResponse;
    @Nullable
    private MediationInterstitialAdCallback interstitialAdCallback;
    @NotNull
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback;
    private InterstitialAd molocoAd;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        /* renamed from: newInstance-gIAlu-s  reason: not valid java name */
        public final Object m245newInstancegIAlus(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationInterstitialAdConfiguration, "mediationInterstitialAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
            Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            String string = serverParameters.getString("ad_unit_id");
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(102, MolocoMediationAdapter.ERROR_MSG_MISSING_AD_UNIT, "com.google.ads.mediation.moloco");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String bidResponse = mediationInterstitialAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationInterstitialAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            return Result.m4391constructorimpl(new MolocoInterstitialAd(mediationAdLoadCallback, string, bidResponse, watermark, (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ MolocoInterstitialAd(MediationAdLoadCallback mediationAdLoadCallback2, String str, String str2, String str3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(mediationAdLoadCallback2, str, str2, str3);
    }

    /* access modifiers changed from: private */
    public static final Unit loadAd$lambda$0(MolocoInterstitialAd molocoInterstitialAd, InterstitialAd interstitialAd, MolocoAdError.AdCreateError adCreateError) {
        if (adCreateError != null) {
            molocoInterstitialAd.mediationAdLoadCallback.onFailure(new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk"));
            return Unit.INSTANCE;
        } else if (interstitialAd == null) {
            molocoInterstitialAd.mediationAdLoadCallback.onFailure(new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, "com.google.ads.mediation.moloco"));
            return Unit.INSTANCE;
        } else {
            molocoInterstitialAd.molocoAd = interstitialAd;
            interstitialAd.load(molocoInterstitialAd.bidResponse, molocoInterstitialAd);
            return Unit.INSTANCE;
        }
    }

    public final void loadAd() {
        Moloco.createInterstitial(this.adUnitId, this.watermark, new C4056HISPj7KHQ7(this, 0));
    }

    public void onAdClicked(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.interstitialAdCallback;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.reportAdClicked();
        }
    }

    public void onAdHidden(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.interstitialAdCallback;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdClosed();
        }
    }

    public void onAdLoadFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        this.mediationAdLoadCallback.onFailure(new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk"));
    }

    public void onAdLoadSuccess(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        this.interstitialAdCallback = this.mediationAdLoadCallback.onSuccess(this);
    }

    public void onAdShowFailed(@NotNull MolocoAdError molocoAdError) {
        C8255OooO0o0.OooOOO0(molocoAdError, "molocoAdError");
        AdError adError = new AdError(molocoAdError.getErrorType().getErrorCode(), molocoAdError.getErrorType().getDescription(), "com.moloco.sdk");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.interstitialAdCallback;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
    }

    public void onAdShowSuccess(@NotNull MolocoAd molocoAd2) {
        C8255OooO0o0.OooOOO0(molocoAd2, "molocoAd");
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.interstitialAdCallback;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdOpened();
            mediationInterstitialAdCallback.reportAdImpression();
        }
    }

    public void showAd(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        InterstitialAd interstitialAd = this.molocoAd;
        if (interstitialAd != null) {
            interstitialAd.show(this);
        } else {
            C8255OooO0o0.Ooooo00("molocoAd");
            throw null;
        }
    }

    private MolocoInterstitialAd(MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback2, String str, String str2, String str3) {
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.adUnitId = str;
        this.bidResponse = str2;
        this.watermark = str3;
    }
}
