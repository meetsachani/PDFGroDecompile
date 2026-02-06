package com.google.ads.mediation.vungle.renderers;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleConstants;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import oOOO0O0O.oO0OOOo0.C7820OooOOOo;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class VungleAppOpenAd$render$1 implements VungleInitializer.VungleInitializationListener {
    final /* synthetic */ Context $context;
    final /* synthetic */ Bundle $mediationExtras;
    final /* synthetic */ String $placement;
    final /* synthetic */ VungleAppOpenAd this$0;

    public VungleAppOpenAd$render$1(VungleAppOpenAd vungleAppOpenAd, Bundle bundle, Context context, String str) {
        this.this$0 = vungleAppOpenAd;
        this.$mediationExtras = bundle;
        this.$context = context;
        this.$placement = str;
    }

    public void onInitializeError(AdError adError) {
        C8255OooO0o0.OooOOO0(adError, "error");
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        this.this$0.mediationAdLoadCallback.onFailure(adError);
    }

    public void onInitializeSuccess() {
        eyd3OXAZgV createAdConfig = this.this$0.vungleFactory.createAdConfig();
        if (this.$mediationExtras.containsKey(VungleConstants.KEY_ORIENTATION)) {
            createAdConfig.setAdOrientation(this.$mediationExtras.getInt(VungleConstants.KEY_ORIENTATION, 2));
        }
        VungleAppOpenAd vungleAppOpenAd = this.this$0;
        vungleAppOpenAd.maybeAddWatermarkToVungleAdConfig(createAdConfig, vungleAppOpenAd.mediationAppOpenAdConfiguration);
        VungleAppOpenAd vungleAppOpenAd2 = this.this$0;
        VungleFactory access$getVungleFactory$p = vungleAppOpenAd2.vungleFactory;
        Context context = this.$context;
        String str = this.$placement;
        C8255OooO0o0.OooOO0(str);
        vungleAppOpenAd2.appOpenAd = access$getVungleFactory$p.createInterstitialAd(context, str, createAdConfig);
        C7820OooOOOo access$getAppOpenAd$p = this.this$0.appOpenAd;
        if (access$getAppOpenAd$p != null) {
            access$getAppOpenAd$p.setAdListener(this.this$0);
            C7820OooOOOo access$getAppOpenAd$p2 = this.this$0.appOpenAd;
            if (access$getAppOpenAd$p2 != null) {
                VungleAppOpenAd vungleAppOpenAd3 = this.this$0;
                access$getAppOpenAd$p2.load(vungleAppOpenAd3.getAdMarkup(vungleAppOpenAd3.mediationAppOpenAdConfiguration));
                return;
            }
            C8255OooO0o0.Ooooo00("appOpenAd");
            throw null;
        }
        C8255OooO0o0.Ooooo00("appOpenAd");
        throw null;
    }
}
