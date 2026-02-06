package com.google.ads.mediation.ironsource;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

public class IronSourceBannerAd implements MediationBannerAd {
    static final ConcurrentHashMap<String, WeakReference<IronSourceBannerAd>> availableBannerInstances = new ConcurrentHashMap<>();
    private static final IronSourceBannerAdListener ironSourceBannerListener = new IronSourceBannerAdListener();
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> adLoadCallback;
    private final AdSize adSize;
    private MediationBannerAdCallback bannerAdCallback;
    private ISBannerSize bannerSizeIronSource;
    private final Context context;
    private final String instanceID;
    private FrameLayout ironSourceAdView;
    private ISDemandOnlyBannerLayout ironSourceBannerLayout;

    public IronSourceBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        this.instanceID = mediationBannerAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.context = mediationBannerAdConfiguration.getContext();
        this.adSize = mediationBannerAdConfiguration.getAdSize();
        this.adLoadCallback = mediationAdLoadCallback;
    }

    public static void clearAllAvailableInstancesExceptOne(@NonNull String str) {
        for (String next : availableBannerInstances.keySet()) {
            if (!next.equals(str)) {
                Log.d(IronSourceConstants.TAG, "IronSource Banner Destroy ad with instance ID: ".concat(next));
                IronSource.destroyISDemandOnlyBanner(next);
                removeFromAvailableInstances(next);
            }
        }
    }

    public static IronSourceBannerAd getFromAvailableInstances(@NonNull String str) {
        ConcurrentHashMap<String, WeakReference<IronSourceBannerAd>> concurrentHashMap = availableBannerInstances;
        if (concurrentHashMap.containsKey(str)) {
            return (IronSourceBannerAd) concurrentHashMap.get(str).get();
        }
        return null;
    }

    private boolean isParamsValid() {
        AdError validateIronSourceAdLoadParams = IronSourceAdapterUtils.validateIronSourceAdLoadParams(this.context, this.instanceID);
        if (validateIronSourceAdLoadParams != null) {
            onAdFailedToLoad(validateIronSourceAdLoadParams);
            return false;
        } else if (!IronSourceAdapterUtils.canLoadIronSourceAdInstance(this.instanceID, availableBannerInstances)) {
            onAdFailedToLoad(new AdError(103, "An IronSource banner is already loaded for instance ID: " + this.instanceID, "com.google.ads.mediation.ironsource"));
            return false;
        } else {
            ISBannerSize iSBannerSizeFromGoogleAdSize = IronSourceAdapterUtils.getISBannerSizeFromGoogleAdSize(this.context, this.adSize);
            this.bannerSizeIronSource = iSBannerSizeFromGoogleAdSize;
            if (iSBannerSizeFromGoogleAdSize != null) {
                return true;
            }
            onAdFailedToLoad(new AdError(105, "There is no matching IronSource banner ad size for Google ad size: " + this.adSize, "com.google.ads.mediation.ironsource"));
            return false;
        }
    }

    private void onAdFailedToLoad(@NonNull AdError adError) {
        Log.w(IronSourceConstants.TAG, adError.toString());
        MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback = this.adLoadCallback;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adError);
        }
    }

    public static void removeFromAvailableInstances(@NonNull String str) {
        availableBannerInstances.remove(str);
    }

    public MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> getAdLoadCallback() {
        return this.adLoadCallback;
    }

    public MediationBannerAdCallback getBannerAdCallback() {
        return this.bannerAdCallback;
    }

    public FrameLayout getIronSourceAdView() {
        return this.ironSourceAdView;
    }

    public ISDemandOnlyBannerLayout getIronSourceBannerLayout() {
        return this.ironSourceBannerLayout;
    }

    @NonNull
    public View getView() {
        return this.ironSourceAdView;
    }

    public void loadAd() {
        if (isParamsValid()) {
            Activity activity = (Activity) this.context;
            availableBannerInstances.put(this.instanceID, new WeakReference(this));
            this.ironSourceAdView = new FrameLayout(this.context);
            ISDemandOnlyBannerLayout createBannerForDemandOnly = IronSource.createBannerForDemandOnly(activity, this.bannerSizeIronSource);
            this.ironSourceBannerLayout = createBannerForDemandOnly;
            createBannerForDemandOnly.setBannerDemandOnlyListener(ironSourceBannerListener);
            String str = IronSourceConstants.TAG;
            String str2 = this.instanceID;
            Log.d(str, "Loading IronSource banner ad with instance ID: " + str2);
            IronSource.loadISDemandOnlyBanner(activity, this.ironSourceBannerLayout, this.instanceID);
        }
    }

    public void setBannerAdCallback(MediationBannerAdCallback mediationBannerAdCallback) {
        this.bannerAdCallback = mediationBannerAdCallback;
    }
}
