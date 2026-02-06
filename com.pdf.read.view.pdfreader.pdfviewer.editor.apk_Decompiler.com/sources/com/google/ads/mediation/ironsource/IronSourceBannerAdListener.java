package com.google.ads.mediation.ironsource;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

public class IronSourceBannerAdListener implements ISDemandOnlyBannerListener {
    public void onBannerAdClicked(@NonNull String str) {
        MediationBannerAdCallback bannerAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource banner ad clicked for instance ID: " + str);
        IronSourceBannerAd fromAvailableInstances = IronSourceBannerAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (bannerAdCallback = fromAvailableInstances.getBannerAdCallback()) != null) {
            bannerAdCallback.onAdOpened();
            bannerAdCallback.reportAdClicked();
        }
    }

    public void onBannerAdLeftApplication(@NonNull String str) {
        MediationBannerAdCallback bannerAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource banner ad has caused user to leave the application for instance ID: " + str);
        IronSourceBannerAd fromAvailableInstances = IronSourceBannerAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (bannerAdCallback = fromAvailableInstances.getBannerAdCallback()) != null) {
            bannerAdCallback.onAdLeftApplication();
        }
    }

    public void onBannerAdLoadFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN);
        Log.w(IronSourceConstants.TAG, adError.toString());
        IronSourceBannerAd fromAvailableInstances = IronSourceBannerAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null) {
            MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> adLoadCallback = fromAvailableInstances.getAdLoadCallback();
            if (adLoadCallback != null) {
                adLoadCallback.onFailure(adError);
            }
            if (ironSourceError.getErrorCode() != 1050 && ironSourceError.getErrorCode() != 619) {
                IronSourceBannerAd.removeFromAvailableInstances(str);
            }
        }
    }

    public void onBannerAdLoaded(@NonNull String str) {
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource banner ad loaded for instance ID: " + str);
        IronSourceBannerAd fromAvailableInstances = IronSourceBannerAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && fromAvailableInstances.getIronSourceAdView() != null) {
            fromAvailableInstances.getIronSourceAdView().addView(fromAvailableInstances.getIronSourceBannerLayout());
            if (fromAvailableInstances.getAdLoadCallback() != null) {
                fromAvailableInstances.setBannerAdCallback(fromAvailableInstances.getAdLoadCallback().onSuccess(fromAvailableInstances));
            }
        }
    }

    public void onBannerAdShown(@NonNull String str) {
        MediationBannerAdCallback bannerAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource banner ad shown for instance ID: " + str);
        IronSourceBannerAd fromAvailableInstances = IronSourceBannerAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || (bannerAdCallback = fromAvailableInstances.getBannerAdCallback()) == null)) {
            bannerAdCallback.reportAdImpression();
        }
        IronSourceBannerAd.clearAllAvailableInstancesExceptOne(str);
    }
}
