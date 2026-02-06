package com.vungle.mediation;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.vungle.VungleConstants;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.vungle.ads.VungleBannerView;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOOo0.C7820OooOOOo;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.ooOOOOoO.C9948HISPj7KHQ7;
import oOOO0O0O.ooOOOOoO.C9949Wja3o2vx62;

@Keep
public class VungleInterstitialAdapter extends VungleMediationAdapter implements MediationInterstitialAdapter, MediationBannerAdapter {
    /* access modifiers changed from: private */
    public VungleBannerView bannerAdView;
    /* access modifiers changed from: private */
    public RelativeLayout bannerLayout;
    /* access modifiers changed from: private */
    public C7820OooOOOo interstitialAd;
    /* access modifiers changed from: private */
    public MediationBannerListener mediationBannerListener;
    /* access modifiers changed from: private */
    public MediationInterstitialListener mediationInterstitialListener;

    @NonNull
    public static C7848OoooOOO getVungleBannerAdSizeFromGoogleAdSize(AdSize adSize, String str) {
        C7848OoooOOO validAdSizeFromSize = C7848OoooOOO.getValidAdSizeFromSize(adSize.getWidth(), adSize.getHeight(), str);
        String str2 = VungleMediationAdapter.TAG;
        Log.d(str2, "The requested ad size: " + adSize + "; placementId=" + str + "; vngAdSize=" + validAdSizeFromSize);
        return validAdSizeFromSize;
    }

    @NonNull
    public View getBannerView() {
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "getBannerView # instance: " + hashCode());
        return this.bannerLayout;
    }

    public void onDestroy() {
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "onDestroy: " + hashCode());
        if (this.bannerAdView != null) {
            this.bannerLayout.removeAllViews();
            this.bannerAdView.finishAd();
            this.bannerAdView = null;
        }
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void requestBannerAd(@NonNull Context context, @NonNull MediationBannerListener mediationBannerListener2, @NonNull Bundle bundle, @NonNull AdSize adSize, @NonNull MediationAdRequest mediationAdRequest, @Nullable Bundle bundle2) {
        this.mediationBannerListener = mediationBannerListener2;
        String string = bundle.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load waterfall banner ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            mediationBannerListener2.onAdFailedToLoad((MediationBannerAdapter) this, adError);
            return;
        }
        VungleInitializer.getInstance().updateCoppaStatus(mediationAdRequest.taggedForChildDirectedTreatment());
        String string2 = bundle.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load waterfall banner ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            mediationBannerListener2.onAdFailedToLoad((MediationBannerAdapter) this, adError2);
            return;
        }
        C7848OoooOOO vungleBannerAdSizeFromGoogleAdSize = getVungleBannerAdSizeFromGoogleAdSize(adSize, string2);
        String str = VungleMediationAdapter.TAG;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("requestBannerAd for Placement: ", string2, " ### Adapter instance: ");
        OooOOO0.append(hashCode());
        Log.d(str, OooOOO0.toString());
        VungleInitializer.getInstance().initialize(string, context, new C9949Wja3o2vx62(this, context, adSize, vungleBannerAdSizeFromGoogleAdSize, string2));
    }

    public void requestInterstitialAd(@NonNull Context context, @NonNull MediationInterstitialListener mediationInterstitialListener2, @NonNull Bundle bundle, @NonNull MediationAdRequest mediationAdRequest, @Nullable Bundle bundle2) {
        this.mediationInterstitialListener = mediationInterstitialListener2;
        String string = bundle.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load waterfall interstitial ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            mediationInterstitialListener2.onAdFailedToLoad((MediationInterstitialAdapter) this, adError);
            return;
        }
        String string2 = bundle.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load waterfall interstitial ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            mediationInterstitialListener2.onAdFailedToLoad((MediationInterstitialAdapter) this, adError2);
            return;
        }
        VungleInitializer.getInstance().updateCoppaStatus(mediationAdRequest.taggedForChildDirectedTreatment());
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV();
        if (bundle2 != null && bundle2.containsKey(VungleConstants.KEY_ORIENTATION)) {
            eyd3oxazgv.setAdOrientation(bundle2.getInt(VungleConstants.KEY_ORIENTATION, 2));
        }
        VungleInitializer.getInstance().initialize(string, context, new C9948HISPj7KHQ7(this, context, string2, eyd3oxazgv, mediationInterstitialListener2));
    }

    public void showInterstitial() {
        C7820OooOOOo oooOOOo = this.interstitialAd;
        if (oooOOOo != null) {
            oooOOOo.play((Context) null);
        }
    }
}
