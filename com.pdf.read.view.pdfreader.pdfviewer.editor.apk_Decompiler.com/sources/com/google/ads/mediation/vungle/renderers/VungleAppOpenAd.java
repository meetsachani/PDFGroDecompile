package com.google.ads.mediation.vungle.renderers;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import oOOO0O0O.oO0OOOo0.C7820OooOOOo;
import oOOO0O0O.oO0OOOo0.C7822OooOOo0;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class VungleAppOpenAd implements MediationAppOpenAd, C7822OooOOo0 {
    /* access modifiers changed from: private */
    public C7820OooOOOo appOpenAd;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback;
    @Nullable
    private MediationAppOpenAdCallback mediationAppOpenAdCallback;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration;
    /* access modifiers changed from: private */
    @NotNull
    public final VungleFactory vungleFactory;

    public VungleAppOpenAd(@NotNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration2, @NotNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback2, @NotNull VungleFactory vungleFactory2) {
        C8255OooO0o0.OooOOO0(mediationAppOpenAdConfiguration2, "mediationAppOpenAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback2, "mediationAdLoadCallback");
        C8255OooO0o0.OooOOO0(vungleFactory2, "vungleFactory");
        this.mediationAppOpenAdConfiguration = mediationAppOpenAdConfiguration2;
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.vungleFactory = vungleFactory2;
    }

    @Nullable
    public abstract String getAdMarkup(@NotNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration2);

    public abstract void maybeAddWatermarkToVungleAdConfig(@NotNull eyd3OXAZgV eyd3oxazgv, @NotNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration2);

    public void onAdClicked(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.mediationAppOpenAdCallback;
        if (mediationAppOpenAdCallback2 != null && mediationAppOpenAdCallback2 != null) {
            mediationAppOpenAdCallback2.reportAdClicked();
        }
    }

    public void onAdEnd(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.mediationAppOpenAdCallback;
        if (mediationAppOpenAdCallback2 != null && mediationAppOpenAdCallback2 != null) {
            mediationAppOpenAdCallback2.onAdClosed();
        }
    }

    public void onAdFailedToLoad(@NotNull BaseAd baseAd, @NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        C8255OooO0o0.OooOOO0(vungleError, "adError");
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        C8255OooO0o0.OooOO0o(adError, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.mediationAdLoadCallback.onFailure(adError);
    }

    public void onAdFailedToPlay(@NotNull BaseAd baseAd, @NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        C8255OooO0o0.OooOOO0(vungleError, "adError");
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        C8255OooO0o0.OooOO0o(adError, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.mediationAppOpenAdCallback;
        if (mediationAppOpenAdCallback2 != null && mediationAppOpenAdCallback2 != null) {
            mediationAppOpenAdCallback2.onAdFailedToShow(adError);
        }
    }

    public void onAdImpression(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.mediationAppOpenAdCallback;
        if (mediationAppOpenAdCallback2 != null && mediationAppOpenAdCallback2 != null) {
            mediationAppOpenAdCallback2.reportAdImpression();
        }
    }

    public void onAdLeftApplication(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
    }

    public void onAdLoaded(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        this.mediationAppOpenAdCallback = this.mediationAdLoadCallback.onSuccess(this);
    }

    public void onAdStart(@NotNull BaseAd baseAd) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.mediationAppOpenAdCallback;
        if (mediationAppOpenAdCallback2 != null && mediationAppOpenAdCallback2 != null) {
            mediationAppOpenAdCallback2.onAdOpened();
        }
    }

    public final void render() {
        Bundle mediationExtras = this.mediationAppOpenAdConfiguration.getMediationExtras();
        C8255OooO0o0.OooOO0o(mediationExtras, "getMediationExtras(...)");
        Bundle serverParameters = this.mediationAppOpenAdConfiguration.getServerParameters();
        C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
        String string = serverParameters.getString("appid");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.mediationAdLoadCallback.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (string2 == null || string2.length() == 0) {
            AdError adError2 = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.mediationAdLoadCallback.onFailure(adError2);
            return;
        }
        Context context = this.mediationAppOpenAdConfiguration.getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        VungleInitializer instance = VungleInitializer.getInstance();
        C8255OooO0o0.OooOO0(string);
        instance.initialize(string, context, new VungleAppOpenAd$render$1(this, mediationExtras, context, string2));
    }

    public void showAd(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        C7820OooOOOo oooOOOo = this.appOpenAd;
        if (oooOOOo == null) {
            C8255OooO0o0.Ooooo00("appOpenAd");
            throw null;
        } else if (oooOOOo.canPlayAd().booleanValue()) {
            C7820OooOOOo oooOOOo2 = this.appOpenAd;
            if (oooOOOo2 != null) {
                oooOOOo2.play(context);
            } else {
                C8255OooO0o0.Ooooo00("appOpenAd");
                throw null;
            }
        } else {
            AdError adError = new AdError(107, "Failed to show app open ad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            MediationAppOpenAdCallback mediationAppOpenAdCallback2 = this.mediationAppOpenAdCallback;
            if (mediationAppOpenAdCallback2 != null) {
                mediationAppOpenAdCallback2.onAdFailedToShow(adError);
            }
        }
    }
}
