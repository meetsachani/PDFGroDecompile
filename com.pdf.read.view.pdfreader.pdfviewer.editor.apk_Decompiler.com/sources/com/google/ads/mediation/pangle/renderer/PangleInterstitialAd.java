package com.google.ads.mediation.pangle.renderer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleFactory;
import com.google.ads.mediation.pangle.PangleInitializer;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.ads.mediation.pangle.PangleRequestHelper;
import com.google.ads.mediation.pangle.PangleSdkWrapper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

public class PangleInterstitialAd implements MediationInterstitialAd {
    /* access modifiers changed from: private */
    public final MediationInterstitialAdConfiguration adConfiguration;
    /* access modifiers changed from: private */
    public final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> adLoadCallback;
    /* access modifiers changed from: private */
    public MediationInterstitialAdCallback interstitialAdCallback;
    /* access modifiers changed from: private */
    public PAGInterstitialAd pagInterstitialAd;
    /* access modifiers changed from: private */
    public final PangleFactory pangleFactory;
    private final PangleInitializer pangleInitializer;
    /* access modifiers changed from: private */
    public final PangleSdkWrapper pangleSdkWrapper;

    public PangleInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback, @NonNull PangleInitializer pangleInitializer2, PangleSdkWrapper pangleSdkWrapper2, PangleFactory pangleFactory2) {
        this.adConfiguration = mediationInterstitialAdConfiguration;
        this.adLoadCallback = mediationAdLoadCallback;
        this.pangleInitializer = pangleInitializer2;
        this.pangleSdkWrapper = pangleSdkWrapper2;
        this.pangleFactory = pangleFactory2;
    }

    public void render() {
        Bundle serverParameters = this.adConfiguration.getServerParameters();
        final String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError createAdapterError = PangleConstants.createAdapterError(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, createAdapterError.toString());
            this.adLoadCallback.onFailure(createAdapterError);
            return;
        }
        final String bidResponse = this.adConfiguration.getBidResponse();
        this.pangleInitializer.initialize(this.adConfiguration.getContext(), serverParameters.getString("appid"), new PangleInitializer.Listener() {
            public void onInitializeError(@NonNull AdError adError) {
                Log.w(PangleMediationAdapter.TAG, adError.toString());
                PangleInterstitialAd.this.adLoadCallback.onFailure(adError);
            }

            public void onInitializeSuccess() {
                PAGInterstitialRequest createPagInterstitialRequest = PangleInterstitialAd.this.pangleFactory.createPagInterstitialRequest();
                createPagInterstitialRequest.setAdString(bidResponse);
                PangleRequestHelper.setWatermarkString(createPagInterstitialRequest, bidResponse, PangleInterstitialAd.this.adConfiguration);
                PangleInterstitialAd.this.pangleSdkWrapper.loadInterstitialAd(string, createPagInterstitialRequest, new PAGInterstitialAdLoadListener() {
                    public void onError(int i, String str) {
                        AdError createSdkError = PangleConstants.createSdkError(i, str);
                        Log.w(PangleMediationAdapter.TAG, createSdkError.toString());
                        PangleInterstitialAd.this.adLoadCallback.onFailure(createSdkError);
                    }

                    public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
                        PangleInterstitialAd pangleInterstitialAd = PangleInterstitialAd.this;
                        pangleInterstitialAd.interstitialAdCallback = (MediationInterstitialAdCallback) pangleInterstitialAd.adLoadCallback.onSuccess(PangleInterstitialAd.this);
                        PangleInterstitialAd.this.pagInterstitialAd = pAGInterstitialAd;
                    }
                });
            }
        });
    }

    public void showAd(@NonNull Context context) {
        this.pagInterstitialAd.setAdInteractionListener(new PAGInterstitialAdInteractionListener() {
            public void onAdClicked() {
                if (PangleInterstitialAd.this.interstitialAdCallback != null) {
                    PangleInterstitialAd.this.interstitialAdCallback.reportAdClicked();
                }
            }

            public void onAdDismissed() {
                if (PangleInterstitialAd.this.interstitialAdCallback != null) {
                    PangleInterstitialAd.this.interstitialAdCallback.onAdClosed();
                }
            }

            public void onAdShowed() {
                if (PangleInterstitialAd.this.interstitialAdCallback != null) {
                    PangleInterstitialAd.this.interstitialAdCallback.onAdOpened();
                    PangleInterstitialAd.this.interstitialAdCallback.reportAdImpression();
                }
            }
        });
        if (context instanceof Activity) {
            this.pagInterstitialAd.show((Activity) context);
        } else {
            this.pagInterstitialAd.show((Activity) null);
        }
    }
}
