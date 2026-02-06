package com.google.ads.mediation.ironsource;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

public class IronSourceRewardedAdListener implements ISDemandOnlyRewardedVideoListener {
    public void onRewardedVideoAdClicked(@NonNull String str) {
        MediationRewardedAdCallback rewardedAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource rewarded ad clicked for instance ID: " + str);
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (rewardedAdCallback = fromAvailableInstances.getRewardedAdCallback()) != null) {
            rewardedAdCallback.reportAdClicked();
        }
    }

    public void onRewardedVideoAdClosed(@NonNull String str) {
        MediationRewardedAdCallback rewardedAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource rewarded ad closed for instance ID: " + str);
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || (rewardedAdCallback = fromAvailableInstances.getRewardedAdCallback()) == null)) {
            rewardedAdCallback.onAdClosed();
        }
        IronSourceRewardedAd.removeFromAvailableInstances(str);
    }

    public void onRewardedVideoAdLoadFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN);
        Log.e(IronSourceConstants.TAG, adError.toString());
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || fromAvailableInstances.getMediationAdLoadCallback() == null)) {
            fromAvailableInstances.getMediationAdLoadCallback().onFailure(adError);
        }
        IronSourceRewardedAd.removeFromAvailableInstances(str);
    }

    public void onRewardedVideoAdLoadSuccess(@NonNull String str) {
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource rewarded ad loaded for instance ID: " + str);
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && fromAvailableInstances.getMediationAdLoadCallback() != null) {
            fromAvailableInstances.setRewardedAdCallback(fromAvailableInstances.getMediationAdLoadCallback().onSuccess(fromAvailableInstances));
        }
    }

    public void onRewardedVideoAdOpened(@NonNull String str) {
        MediationRewardedAdCallback rewardedAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource rewarded ad opened for instance ID: " + str);
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (rewardedAdCallback = fromAvailableInstances.getRewardedAdCallback()) != null) {
            rewardedAdCallback.onAdOpened();
            rewardedAdCallback.onVideoStart();
            rewardedAdCallback.reportAdImpression();
        }
    }

    public void onRewardedVideoAdRewarded(@NonNull String str) {
        MediationRewardedAdCallback rewardedAdCallback;
        String str2 = IronSourceConstants.TAG;
        Log.d(str2, "IronSource rewarded ad received reward for instance ID: " + str);
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (fromAvailableInstances != null && (rewardedAdCallback = fromAvailableInstances.getRewardedAdCallback()) != null) {
            rewardedAdCallback.onVideoComplete();
            rewardedAdCallback.onUserEarnedReward();
        }
    }

    public void onRewardedVideoAdShowFailed(@NonNull String str, @NonNull IronSourceError ironSourceError) {
        MediationRewardedAdCallback rewardedAdCallback;
        AdError adError = new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN);
        Log.e(IronSourceConstants.TAG, adError.toString());
        IronSourceRewardedAd fromAvailableInstances = IronSourceRewardedAd.getFromAvailableInstances(str);
        if (!(fromAvailableInstances == null || (rewardedAdCallback = fromAvailableInstances.getRewardedAdCallback()) == null)) {
            rewardedAdCallback.onAdFailedToShow(adError);
        }
        IronSourceRewardedAd.removeFromAvailableInstances(str);
    }
}
