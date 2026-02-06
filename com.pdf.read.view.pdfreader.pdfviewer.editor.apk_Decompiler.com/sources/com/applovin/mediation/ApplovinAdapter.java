package com.applovin.mediation;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;

public class ApplovinAdapter extends AppLovinMediationAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, OnContextChangedListener {
    private static final boolean LOGGING_ENABLED = true;
    /* access modifiers changed from: private */
    public static final HashMap<String, WeakReference<ApplovinAdapter>> appLovinInterstitialAds = new HashMap<>();
    /* access modifiers changed from: private */
    public AppLovinAdView adView;
    /* access modifiers changed from: private */
    public FrameLayout adViewWrapper;
    /* access modifiers changed from: private */
    public AppLovinAd appLovinInterstitialAd;
    /* access modifiers changed from: private */
    public Context context;
    /* access modifiers changed from: private */
    public boolean enableMultipleAdLoading = false;
    /* access modifiers changed from: private */
    public MediationInterstitialListener mediationInterstitialListener;
    /* access modifiers changed from: private */
    public Bundle networkExtras;
    /* access modifiers changed from: private */
    public AppLovinSdk sdk;
    /* access modifiers changed from: private */
    public String zoneId;

    public static void log(int i, String str) {
        Log.println(i, "AppLovinAdapter", str);
    }

    public View getBannerView() {
        return this.adViewWrapper;
    }

    public void onContextChanged(Context context2) {
        log(3, "Context changed: " + context2);
        this.context = context2;
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void requestBannerAd(Context context2, MediationBannerListener mediationBannerListener, Bundle bundle, AdSize adSize, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        if (AppLovinUtils.isChildUser()) {
            mediationBannerListener.onAdFailedToLoad((MediationBannerAdapter) this, AppLovinUtils.getChildUserError());
            return;
        }
        String string = bundle.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            log(6, adError.getMessage());
            mediationBannerListener.onAdFailedToLoad((MediationBannerAdapter) this, adError);
            return;
        }
        final AppLovinAdSize appLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(context2, adSize);
        if (appLovinAdSizeFromAdMobAdSize == null) {
            AdError adError2 = new AdError(101, "Failed to request banner with unsupported size.", AppLovinMediationAdapter.ERROR_DOMAIN);
            log(6, adError2.getMessage());
            mediationBannerListener.onAdFailedToLoad((MediationBannerAdapter) this, adError2);
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(adSize.getWidthInPixels(context2), adSize.getHeightInPixels(context2));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.adViewWrapper = frameLayout;
        frameLayout.setLayoutParams(layoutParams);
        final Context context3 = context2;
        final Bundle bundle3 = bundle;
        final MediationBannerListener mediationBannerListener2 = mediationBannerListener;
        AppLovinInitializer.getInstance().initialize(context2, string, new AppLovinInitializer.OnInitializeSuccessListener() {
            public void onInitializeSuccess() {
                AppLovinSdk unused = ApplovinAdapter.this.sdk = AppLovinInitializer.getInstance().retrieveSdk(context3);
                String unused2 = ApplovinAdapter.this.zoneId = AppLovinUtils.retrieveZoneId(bundle3);
                ApplovinAdapter.log(3, "Requesting banner of size " + appLovinAdSizeFromAdMobAdSize + " for zone: " + ApplovinAdapter.this.zoneId);
                AppLovinAdView unused3 = ApplovinAdapter.this.adView = new AppLovinAdView(ApplovinAdapter.this.sdk, appLovinAdSizeFromAdMobAdSize, context3);
                AppLovinBannerAdListener appLovinBannerAdListener = new AppLovinBannerAdListener(ApplovinAdapter.this.zoneId, ApplovinAdapter.this.adView, ApplovinAdapter.this, mediationBannerListener2);
                ApplovinAdapter.this.adView.setAdDisplayListener(appLovinBannerAdListener);
                ApplovinAdapter.this.adView.setAdClickListener(appLovinBannerAdListener);
                ApplovinAdapter.this.adView.setAdViewEventListener(appLovinBannerAdListener);
                ApplovinAdapter.this.adViewWrapper.addView(ApplovinAdapter.this.adView);
                if (!TextUtils.isEmpty(ApplovinAdapter.this.zoneId)) {
                    ApplovinAdapter.this.sdk.getAdService().loadNextAdForZoneId(ApplovinAdapter.this.zoneId, appLovinBannerAdListener);
                } else {
                    ApplovinAdapter.this.sdk.getAdService().loadNextAd(appLovinAdSizeFromAdMobAdSize, appLovinBannerAdListener);
                }
            }
        });
    }

    public void requestInterstitialAd(Context context2, MediationInterstitialListener mediationInterstitialListener2, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        if (AppLovinUtils.isChildUser()) {
            mediationInterstitialListener2.onAdFailedToLoad((MediationInterstitialAdapter) this, AppLovinUtils.getChildUserError());
            return;
        }
        String string = bundle.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            log(6, adError.getMessage());
            mediationInterstitialListener2.onAdFailedToLoad((MediationInterstitialAdapter) this, adError);
            return;
        }
        if (AppLovinUtils.isMultiAdsEnabled()) {
            this.enableMultipleAdLoading = true;
        }
        final Bundle bundle3 = bundle;
        final MediationInterstitialListener mediationInterstitialListener3 = mediationInterstitialListener2;
        final Context context3 = context2;
        final Bundle bundle4 = bundle2;
        AppLovinInitializer.getInstance().initialize(context2, string, new AppLovinInitializer.OnInitializeSuccessListener() {
            public void onInitializeSuccess() {
                String unused = ApplovinAdapter.this.zoneId = AppLovinUtils.retrieveZoneId(bundle3);
                if (!ApplovinAdapter.appLovinInterstitialAds.containsKey(ApplovinAdapter.this.zoneId) || ((WeakReference) ApplovinAdapter.appLovinInterstitialAds.get(ApplovinAdapter.this.zoneId)).get() == null) {
                    ApplovinAdapter.appLovinInterstitialAds.put(ApplovinAdapter.this.zoneId, new WeakReference(ApplovinAdapter.this));
                    AppLovinSdk unused2 = ApplovinAdapter.this.sdk = AppLovinInitializer.getInstance().retrieveSdk(context3);
                    Context unused3 = ApplovinAdapter.this.context = context3;
                    Bundle unused4 = ApplovinAdapter.this.networkExtras = bundle4;
                    MediationInterstitialListener unused5 = ApplovinAdapter.this.mediationInterstitialListener = mediationInterstitialListener3;
                    ApplovinAdapter.log(3, "Requesting interstitial for zone: " + ApplovinAdapter.this.zoneId);
                    AnonymousClass1 r0 = new AppLovinAdLoadListener() {
                        public void adReceived(AppLovinAd appLovinAd) {
                            ApplovinAdapter.log(3, "Interstitial did load ad: for zone: " + ApplovinAdapter.this.zoneId);
                            AppLovinAd unused = ApplovinAdapter.this.appLovinInterstitialAd = appLovinAd;
                            if (ApplovinAdapter.this.enableMultipleAdLoading) {
                                ApplovinAdapter.this.unregister();
                            }
                            AppLovinSdkUtils.runOnUiThread(new Runnable() {
                                public void run() {
                                    ApplovinAdapter.this.mediationInterstitialListener.onAdLoaded(ApplovinAdapter.this);
                                }
                            });
                        }

                        public void failedToReceiveAd(int i) {
                            final AdError adError = AppLovinUtils.getAdError(i);
                            ApplovinAdapter.log(5, adError.getMessage());
                            ApplovinAdapter.this.unregister();
                            AppLovinSdkUtils.runOnUiThread(new Runnable() {
                                public void run() {
                                    ApplovinAdapter.this.mediationInterstitialListener.onAdFailedToLoad((MediationInterstitialAdapter) ApplovinAdapter.this, adError);
                                }
                            });
                        }
                    };
                    if (!TextUtils.isEmpty(ApplovinAdapter.this.zoneId)) {
                        ApplovinAdapter.this.sdk.getAdService().loadNextAdForZoneId(ApplovinAdapter.this.zoneId, r0);
                    } else {
                        ApplovinAdapter.this.sdk.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, r0);
                    }
                } else {
                    AdError adError = new AdError(105, " Cannot load multiple interstitial ads with the same Zone ID. Display one ad before attempting to load another. ", AppLovinMediationAdapter.ERROR_DOMAIN);
                    ApplovinAdapter.log(6, adError.getMessage());
                    mediationInterstitialListener3.onAdFailedToLoad((MediationInterstitialAdapter) ApplovinAdapter.this, adError);
                }
            }
        });
    }

    public void showInterstitial() {
        this.sdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.networkExtras));
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.sdk, this.context);
        AppLovinInterstitialAdListener appLovinInterstitialAdListener = new AppLovinInterstitialAdListener(this, this.mediationInterstitialListener);
        create.setAdDisplayListener(appLovinInterstitialAdListener);
        create.setAdClickListener(appLovinInterstitialAdListener);
        create.setAdVideoPlaybackListener(appLovinInterstitialAdListener);
        if (this.appLovinInterstitialAd == null) {
            log(3, "Attempting to show interstitial before one was loaded.");
            if (TextUtils.isEmpty(this.zoneId)) {
                log(3, "Showing interstitial preloaded by SDK.");
                create.show();
                return;
            }
            this.mediationInterstitialListener.onAdOpened(this);
            this.mediationInterstitialListener.onAdClosed(this);
            return;
        }
        log(3, "Showing interstitial for zone: " + this.zoneId);
        create.showAndRender(this.appLovinInterstitialAd);
    }

    public void unregister() {
        if (!TextUtils.isEmpty(this.zoneId)) {
            HashMap<String, WeakReference<ApplovinAdapter>> hashMap = appLovinInterstitialAds;
            if (hashMap.containsKey(this.zoneId) && equals(hashMap.get(this.zoneId).get())) {
                hashMap.remove(this.zoneId);
            }
        }
    }
}
