package com.google.ads.mediation.pangle.renderer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleFactory;
import com.google.ads.mediation.pangle.PangleInitializer;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.PangleRequestHelper;
import com.google.ads.mediation.pangle.PangleSdkWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

public class PangleRewardedAd implements MediationRewardedAd {
    /* access modifiers changed from: private */
    public final MediationRewardedAdConfiguration adConfiguration;
    /* access modifiers changed from: private */
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> adLoadCallback;
    /* access modifiers changed from: private */
    public PAGRewardedAd pagRewardedAd;
    /* access modifiers changed from: private */
    public final PangleFactory pangleFactory;
    private final PangleInitializer pangleInitializer;
    /* access modifiers changed from: private */
    public final PangleSdkWrapper pangleSdkWrapper;
    /* access modifiers changed from: private */
    public MediationRewardedAdCallback rewardedAdCallback;

    public PangleRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback, @NonNull PangleInitializer pangleInitializer2, PangleSdkWrapper pangleSdkWrapper2, PangleFactory pangleFactory2) {
        this.adConfiguration = mediationRewardedAdConfiguration;
        this.adLoadCallback = mediationAdLoadCallback;
        this.pangleInitializer = pangleInitializer2;
        this.pangleSdkWrapper = pangleSdkWrapper2;
        this.pangleFactory = pangleFactory2;
    }

    public void render() {
        Bundle serverParameters = this.adConfiguration.getServerParameters();
        final String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError createAdapterError = PangleConstants.createAdapterError(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, createAdapterError.toString());
            this.adLoadCallback.onFailure(createAdapterError);
            return;
        }
        final String bidResponse = this.adConfiguration.getBidResponse();
        this.pangleInitializer.initialize(this.adConfiguration.getContext(), serverParameters.getString("appid"), new PangleInitializer.Listener() {
            public void onInitializeError(@NonNull AdError adError) {
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                PangleRewardedAd.this.adLoadCallback.onFailure(adError);
            }

            public void onInitializeSuccess() {
                PAGRewardedRequest createPagRewardedRequest = PangleRewardedAd.this.pangleFactory.createPagRewardedRequest();
                createPagRewardedRequest.setAdString(bidResponse);
                PangleRequestHelper.setWatermarkString(createPagRewardedRequest, bidResponse, PangleRewardedAd.this.adConfiguration);
                PangleRewardedAd.this.pangleSdkWrapper.loadRewardedAd(string, createPagRewardedRequest, new PAGRewardedAdLoadListener() {
                    public void onError(int i, String str) {
                        AdError createSdkError = PangleConstants.createSdkError(i, str);
                        Log.w(PangleMediationAdapter.TAG, createSdkError.toString());
                        PangleRewardedAd.this.adLoadCallback.onFailure(createSdkError);
                    }

                    public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
                        PangleRewardedAd pangleRewardedAd = PangleRewardedAd.this;
                        pangleRewardedAd.rewardedAdCallback = (MediationRewardedAdCallback) pangleRewardedAd.adLoadCallback.onSuccess(PangleRewardedAd.this);
                        PangleRewardedAd.this.pagRewardedAd = pAGRewardedAd;
                    }
                });
            }
        });
    }

    public void showAd(@NonNull Context context) {
        this.pagRewardedAd.setAdInteractionListener(new PAGRewardedAdInteractionListener() {
            public void onAdClicked() {
                if (PangleRewardedAd.this.rewardedAdCallback != null) {
                    PangleRewardedAd.this.rewardedAdCallback.reportAdClicked();
                }
            }

            public void onAdDismissed() {
                if (PangleRewardedAd.this.rewardedAdCallback != null) {
                    PangleRewardedAd.this.rewardedAdCallback.onAdClosed();
                }
            }

            public void onAdShowed() {
                if (PangleRewardedAd.this.rewardedAdCallback != null) {
                    PangleRewardedAd.this.rewardedAdCallback.onAdOpened();
                    PangleRewardedAd.this.rewardedAdCallback.reportAdImpression();
                }
            }

            public void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
                if (PangleRewardedAd.this.rewardedAdCallback != null) {
                    PangleRewardedAd.this.rewardedAdCallback.onUserEarnedReward();
                }
            }

            public void onUserEarnedRewardFail(int i, String str) {
                Log.d(PangleMediationAdapter.TAG, PangleConstants.createSdkError(i, "Failed to reward user: " + str).toString());
            }
        });
        if (context instanceof Activity) {
            this.pagRewardedAd.show((Activity) context);
        } else {
            this.pagRewardedAd.show((Activity) null);
        }
    }
}
