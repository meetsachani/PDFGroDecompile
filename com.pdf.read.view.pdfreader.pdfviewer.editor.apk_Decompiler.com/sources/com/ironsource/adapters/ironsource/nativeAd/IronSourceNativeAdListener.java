package com.ironsource.adapters.ironsource.nativeAd;

import com.ironsource.bi;
import com.ironsource.m5;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.zh;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class IronSourceNativeAdListener implements bi.a {
    @NotNull
    private final IronSourceNativeAdViewBinder binder;
    @NotNull
    private final NativeAdSmashListener smashListener;

    public IronSourceNativeAdListener(@NotNull IronSourceNativeAdViewBinder ironSourceNativeAdViewBinder, @NotNull NativeAdSmashListener nativeAdSmashListener) {
        C8255OooO0o0.OooOOO0(ironSourceNativeAdViewBinder, "binder");
        C8255OooO0o0.OooOOO0(nativeAdSmashListener, "smashListener");
        this.binder = ironSourceNativeAdViewBinder;
        this.smashListener = nativeAdSmashListener;
    }

    public void onNativeAdClicked() {
        this.smashListener.onNativeAdClicked();
    }

    public void onNativeAdLoadFailed(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "reason");
        this.smashListener.onNativeAdLoadFailed(new IronSourceError(510, "Load failed - ".concat(str)));
    }

    public void onNativeAdLoadSuccess(@NotNull zh zhVar) {
        C8255OooO0o0.OooOOO0(zhVar, m5.q);
        this.smashListener.onNativeAdLoaded(new IronSourceNativeAdData(zhVar), this.binder);
    }

    public void onNativeAdShown() {
        this.smashListener.onNativeAdShown();
    }
}
