package com.google.ads.mediation.ironsource;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.applovin.mediation.AppLovinExtras;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdLoader;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import com.unity3d.ironsourceads.banner.BannerAdViewListener;

public class IronSourceRtbBannerAd implements MediationBannerAd, BannerAdLoaderListener, BannerAdViewListener {
    private MediationBannerAdCallback adLifecycleCallback;
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> adLoadCallback;
    private final AdSize adSize;
    private final String bidToken;
    private final Context context;
    private final String instanceID;
    private FrameLayout ironSourceAdView;
    private final String watermark;

    public IronSourceRtbBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        this.instanceID = mediationBannerAdConfiguration.getServerParameters().getString("instanceId", "");
        this.context = mediationBannerAdConfiguration.getContext();
        this.adSize = mediationBannerAdConfiguration.getAdSize();
        this.adLoadCallback = mediationAdLoadCallback;
        this.watermark = mediationBannerAdConfiguration.getWatermark();
        this.bidToken = mediationBannerAdConfiguration.getBidResponse();
    }

    @NonNull
    public View getView() {
        return this.ironSourceAdView;
    }

    public void loadRtbAd() {
        if (TextUtils.isEmpty(this.instanceID)) {
            this.adLoadCallback.onFailure(IronSourceAdapterUtils.buildAdErrorAdapterDomain(101, "Missing or invalid instance ID."));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(AppLovinExtras.Keys.KEY_WATERMARK, this.watermark);
        Context context2 = this.context;
        BannerAdRequest build = new BannerAdRequest.Builder(context2, this.instanceID, this.bidToken, IronSourceAdapterUtils.getAdSizeFromGoogleAdSize(context2, this.adSize)).withExtraParams(bundle).build();
        this.ironSourceAdView = new FrameLayout(this.context);
        BannerAdLoader.loadAd(build, this);
    }

    public void onBannerAdClicked(@NonNull BannerAdView bannerAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.adLifecycleCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
            this.adLifecycleCallback.reportAdClicked();
        }
    }

    public void onBannerAdLoadFailed(@NonNull IronSourceError ironSourceError) {
        if (this.adLoadCallback != null) {
            this.adLoadCallback.onFailure(new AdError(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), IronSourceMediationAdapter.IRONSOURCE_SDK_ERROR_DOMAIN));
        }
    }

    public void onBannerAdLoaded(@NonNull BannerAdView bannerAdView) {
        if (this.ironSourceAdView != null && this.adLoadCallback != null) {
            bannerAdView.setListener(this);
            this.ironSourceAdView.addView(bannerAdView);
            this.adLifecycleCallback = this.adLoadCallback.onSuccess(this);
        }
    }

    public void onBannerAdShown(@NonNull BannerAdView bannerAdView) {
        MediationBannerAdCallback mediationBannerAdCallback = this.adLifecycleCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdImpression();
        }
    }
}
