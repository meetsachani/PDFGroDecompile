package com.unity3d.ironsourceads.banner;

import org.jetbrains.annotations.NotNull;

public interface BannerAdViewListener {
    void onBannerAdClicked(@NotNull BannerAdView bannerAdView);

    void onBannerAdShown(@NotNull BannerAdView bannerAdView);
}
