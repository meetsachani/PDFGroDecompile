package com.google.ads.mediation.vungle.rtb;

import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.renderers.VungleAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class VungleRtbAppOpenAd extends VungleAppOpenAd {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleRtbAppOpenAd(@NotNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NotNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, @NotNull VungleFactory vungleFactory) {
        super(mediationAppOpenAdConfiguration, mediationAdLoadCallback, vungleFactory);
        C8255OooO0o0.OooOOO0(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
        C8255OooO0o0.OooOOO0(vungleFactory, "vungleFactory");
    }

    @NotNull
    public String getAdMarkup(@NotNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        C8255OooO0o0.OooOOO0(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        String bidResponse = mediationAppOpenAdConfiguration.getBidResponse();
        C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
        return bidResponse;
    }

    public void maybeAddWatermarkToVungleAdConfig(@NotNull eyd3OXAZgV eyd3oxazgv, @NotNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
        C8255OooO0o0.OooOOO0(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        String watermark = mediationAppOpenAdConfiguration.getWatermark();
        C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
        if (watermark.length() > 0) {
            eyd3oxazgv.setWatermark(watermark);
        }
    }
}
