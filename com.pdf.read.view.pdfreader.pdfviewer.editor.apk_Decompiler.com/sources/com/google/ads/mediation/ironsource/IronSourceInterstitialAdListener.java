package com.google.ads.mediation.ironsource;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

public class IronSourceInterstitialAdListener implements ISDemandOnlyInterstitialListener {
    public void onInterstitialAdClicked(@NonNull String str) {
        MediationInterstitialAdCallback interstitialAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource interstitial ad clicked for instance ID: " + str);
        IronSourceInterstitialAd fromAvailableInstances = IronSourceInterstitialAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (interstitialAdCallback = fromAvailableInstances.getInterstitialAdCallback()) != null) {
            interstitialAdCallback.reportAdClicked();
        }
    }

    public void onInterstitialAdClosed(@NonNull String str) {
        MediationInterstitialAdCallback interstitialAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource interstitial ad closed for instance ID: " + str);
        IronSourceInterstitialAd fromAvailableInstances = IronSourceInterstitialAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || (interstitialAdCallback = fromAvailableInstances.getInterstitialAdCallback()) == null)) {
            interstitialAdCallback.onAdClosed();
        }
        IronSourceInterstitialAd.removeFromAvailableInstances(str);
    }

    public void onInterstitialAdLoadFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN);
        Log.w(IronSourceConstants.TAG, adError.toString());
        IronSourceInterstitialAd fromAvailableInstances = IronSourceInterstitialAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || fromAvailableInstances.getMediationAdLoadCallback() == null)) {
            fromAvailableInstances.getMediationAdLoadCallback().onFailure(adError);
        }
        IronSourceInterstitialAd.removeFromAvailableInstances(str);
    }

    public void onInterstitialAdOpened(@NonNull String str) {
        MediationInterstitialAdCallback interstitialAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource interstitial ad opened for instance ID: " + str);
        IronSourceInterstitialAd fromAvailableInstances = IronSourceInterstitialAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (interstitialAdCallback = fromAvailableInstances.getInterstitialAdCallback()) != null) {
            interstitialAdCallback.onAdOpened();
            interstitialAdCallback.reportAdImpression();
        }
    }

    public void onInterstitialAdReady(@NonNull String str) {
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource interstitial ad is ready for instance ID: " + str);
        IronSourceInterstitialAd fromAvailableInstances = IronSourceInterstitialAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && fromAvailableInstances.getMediationAdLoadCallback() != null) {
            fromAvailableInstances.setInterstitialAdCallback(fromAvailableInstances.getMediationAdLoadCallback().onSuccess(fromAvailableInstances));
        }
    }

    public void onInterstitialAdShowFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        MediationInterstitialAdCallback interstitialAdCallback;
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN);
        Log.w(IronSourceConstants.TAG, adError.toString());
        IronSourceInterstitialAd fromAvailableInstances = IronSourceInterstitialAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || (interstitialAdCallback = fromAvailableInstances.getInterstitialAdCallback()) == null)) {
            interstitialAdCallback.onAdFailedToShow(adError);
        }
        IronSourceInterstitialAd.removeFromAvailableInstances(str);
    }
}
