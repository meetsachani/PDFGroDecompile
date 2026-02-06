package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class bo extends j2 {
    @NotNull
    private final InternalNativeAdListener a;

    public bo(@NotNull InternalNativeAdListener internalNativeAdListener) {
        C8255OooO0o0.OooOOO0(internalNativeAdListener, "mNativeAdListener");
        this.a = internalNativeAdListener;
    }

    public void a(@NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder adapterNativeAdViewBinder, @Nullable AdInfo adInfo) {
        C8255OooO0o0.OooOOO0(adapterNativeAdData, "adapterNativeAdData");
        C8255OooO0o0.OooOOO0(adapterNativeAdViewBinder, "nativeAdViewBinder");
        this.a.onNativeAdLoaded(adInfo, adapterNativeAdData, adapterNativeAdViewBinder);
    }

    public void d(@Nullable AdInfo adInfo) {
        this.a.onNativeAdImpression(adInfo);
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.onNativeAdLoadFailed(ironSourceError);
    }

    public void a(@NotNull Placement placement, @Nullable AdInfo adInfo) {
        C8255OooO0o0.OooOOO0(placement, "placement");
        this.a.onNativeAdClicked(adInfo);
    }
}
