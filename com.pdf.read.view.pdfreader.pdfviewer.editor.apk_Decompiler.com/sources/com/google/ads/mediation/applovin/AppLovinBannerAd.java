package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class AppLovinBannerAd implements MediationBannerAd, AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {
    /* access modifiers changed from: private */
    public static final String TAG = "AppLovinBannerAd";
    /* access modifiers changed from: private */
    public final AppLovinAdFactory appLovinAdFactory;
    /* access modifiers changed from: private */
    public AppLovinAdViewWrapper appLovinAdViewWrapper;
    /* access modifiers changed from: private */
    public final AppLovinInitializer appLovinInitializer;
    private MediationBannerAdCallback bannerAdCallback;
    /* access modifiers changed from: private */
    public Context context;
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback;
    private final MediationBannerAdConfiguration mediationBannerAdConfiguration;
    /* access modifiers changed from: private */
    public AppLovinSdk sdk;
    /* access modifiers changed from: private */
    public String zoneId;

    private AppLovinBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration2, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback2, @NonNull AppLovinInitializer appLovinInitializer2, @NonNull AppLovinAdFactory appLovinAdFactory2) {
        this.mediationBannerAdConfiguration = mediationBannerAdConfiguration2;
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.appLovinInitializer = appLovinInitializer2;
        this.appLovinAdFactory = appLovinAdFactory2;
    }

    public static AppLovinBannerAd newInstance(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration2, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback2, @NonNull AppLovinInitializer appLovinInitializer2, @NonNull AppLovinAdFactory appLovinAdFactory2) {
        return new AppLovinBannerAd(mediationBannerAdConfiguration2, mediationAdLoadCallback2, appLovinInitializer2, appLovinAdFactory2);
    }

    public void adClicked(AppLovinAd appLovinAd) {
        Log.d(TAG, "Banner clicked.");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.reportAdClicked();
        }
    }

    public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(TAG, "Banner closed fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdClosed();
        }
    }

    public void adDisplayed(AppLovinAd appLovinAd) {
        Log.d(TAG, "Banner displayed.");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        String str = TAG;
        Log.w(str, "Banner failed to display: " + appLovinAdViewDisplayErrorCode);
    }

    public void adHidden(AppLovinAd appLovinAd) {
        Log.d(TAG, "Banner dismissed.");
    }

    public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(TAG, "Banner left application.");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdLeftApplication();
        }
    }

    public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        Log.d(TAG, "Banner opened fullscreen.");
        MediationBannerAdCallback mediationBannerAdCallback = this.bannerAdCallback;
        if (mediationBannerAdCallback != null) {
            mediationBannerAdCallback.onAdOpened();
        }
    }

    public void adReceived(AppLovinAd appLovinAd) {
        String str = TAG;
        Log.d(str, "Banner did load ad for zone: " + this.zoneId);
        this.appLovinAdViewWrapper.renderAd(appLovinAd);
        this.bannerAdCallback = this.mediationAdLoadCallback.onSuccess(this);
    }

    public void failedToReceiveAd(int i) {
        AdError adError = AppLovinUtils.getAdError(i);
        C2371HISPj7KHQ7.OooOOo0(i, "Failed to load banner ad with error: ", TAG);
        this.mediationAdLoadCallback.onFailure(adError);
    }

    @NonNull
    public View getView() {
        return this.appLovinAdViewWrapper.getAppLovinAdView();
    }

    public void loadAd() {
        this.context = this.mediationBannerAdConfiguration.getContext();
        final Bundle serverParameters = this.mediationBannerAdConfiguration.getServerParameters();
        final AdSize adSize = this.mediationBannerAdConfiguration.getAdSize();
        String string = serverParameters.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            Log.e(TAG, adError.getMessage());
            this.mediationAdLoadCallback.onFailure(adError);
            return;
        }
        final AppLovinAdSize appLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(this.context, adSize);
        if (appLovinAdSizeFromAdMobAdSize == null) {
            AdError adError2 = new AdError(101, "Failed to request banner with unsupported size.", AppLovinMediationAdapter.ERROR_DOMAIN);
            Log.e(TAG, adError2.getMessage());
            this.mediationAdLoadCallback.onFailure(adError2);
            return;
        }
        this.appLovinInitializer.initialize(this.context, string, new AppLovinInitializer.OnInitializeSuccessListener() {
            public void onInitializeSuccess() {
                AppLovinBannerAd appLovinBannerAd = AppLovinBannerAd.this;
                AppLovinSdk unused = appLovinBannerAd.sdk = appLovinBannerAd.appLovinInitializer.retrieveSdk(AppLovinBannerAd.this.context);
                String unused2 = AppLovinBannerAd.this.zoneId = AppLovinUtils.retrieveZoneId(serverParameters);
                String access$400 = AppLovinBannerAd.TAG;
                Log.d(access$400, "Requesting banner of size " + appLovinAdSizeFromAdMobAdSize + " for zone: " + AppLovinBannerAd.this.zoneId);
                AppLovinBannerAd appLovinBannerAd2 = AppLovinBannerAd.this;
                AppLovinAdViewWrapper unused3 = appLovinBannerAd2.appLovinAdViewWrapper = appLovinBannerAd2.appLovinAdFactory.createAdView(AppLovinBannerAd.this.sdk, appLovinAdSizeFromAdMobAdSize, adSize, AppLovinBannerAd.this.context);
                AppLovinBannerAd.this.appLovinAdViewWrapper.setAdDisplayListener(AppLovinBannerAd.this);
                AppLovinBannerAd.this.appLovinAdViewWrapper.setAdClickListener(AppLovinBannerAd.this);
                AppLovinBannerAd.this.appLovinAdViewWrapper.setAdViewEventListener(AppLovinBannerAd.this);
                if (!TextUtils.isEmpty(AppLovinBannerAd.this.zoneId)) {
                    AppLovinBannerAd.this.sdk.getAdService().loadNextAdForZoneId(AppLovinBannerAd.this.zoneId, AppLovinBannerAd.this);
                } else {
                    AppLovinBannerAd.this.sdk.getAdService().loadNextAd(appLovinAdSizeFromAdMobAdSize, AppLovinBannerAd.this);
                }
            }
        });
    }
}
